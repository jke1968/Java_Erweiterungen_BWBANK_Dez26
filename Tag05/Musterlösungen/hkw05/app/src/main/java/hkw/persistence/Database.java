package hkw.persistence;

/**
 *
 * Befehle zur Initialisierung der Datenbank:
 *
 * drop table brennmaterialien;
 * create table brennmaterialien(id varchar(3) primary key, typeinfo varchar(100));
 *
 * insert into brennmaterialien values ('HOE','hkw.brennelemente.Holz;Eiche');
 * insert into brennmaterialien values ('HOF','hkw.brennelemente.Holz;Fichte');
 * insert into brennmaterialien values ('SOC','hkw.moebel.Sofa;Cord');
 * insert into brennmaterialien values ('DOB','hkw.brennelemente.Dose;Blech');
 * insert into brennmaterialien values ('DNE','hkw.brennelemente.DoesNotExist;?');
 *
 * select * from brennmaterialien;
 *
 * create table actions(username varchar(100), material varchar(100), timepoint datetime);
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

import com.mysql.cj.jdbc.MysqlDataSource;

public class Database {
    public MysqlDataSource dataSource;
    public Connection conn;

    public Database() {
        dataSource = new MysqlDataSource();
        try {
            dataSource.setUseSSL(false);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        dataSource.setUser("root");
        dataSource.setPassword("root");
        dataSource.setServerName("localhost");
        dataSource.setPort(3306);
        dataSource.setDatabaseName("hkw");
    }

    public ConcurrentHashMap<String, String> loadElements() {
        ConcurrentHashMap<String, String> result = new ConcurrentHashMap<>();
        if (connect()) {
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id,typeinfo FROM brennmaterialien");) {
                while (rs.next()) {
                    result.put(rs.getString(1), rs.getString(2));
                }
            } catch (SQLException e) {
                System.out.println("Fehler beim Datenbankzugriff " + e.getMessage());
            } // hier wird close für das Statement und das ResultSet aufgerufen

            disconnect();
        }
        return result;
    }

    public String getTypeinfo(String id) {
        String typeInfo = null;
        if (connect()) {
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT typeinfo FROM brennmaterialien WHERE id = '" + id + "'");) {
                while (rs.next()) {
                    typeInfo = rs.getString(1);
                }
            } catch (SQLException e) {
                System.out.println("Fehler beim Datenbankzugriff " + e.getMessage());
            }
            disconnect();
        }
        return typeInfo;
    }

    public boolean connect() {
        boolean result = false;
        try {
            conn = dataSource.getConnection();
            result = true;
            System.out.println("connected to db");
        } catch (SQLException e) {
            System.out.println("Cannot connect to database " + e.getMessage());
        }
        return result;
    }

    public boolean disconnect() {
        boolean result = false;
        try {
            conn.close();
            System.out.println("disconnected from db");
            result = true;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }

    /*
        create table actions(username varchar(100), material varchar(100), timepoint datetime);
     */
    public boolean logAction(String user, String brennelementName) {
        boolean result = false;
        if (connect()) {
            String insert = "INSERT INTO  actions values (?,?,?)";
            try (PreparedStatement preparedStatement = conn.prepareStatement(insert);) {
                preparedStatement.setString(1, user);
                preparedStatement.setString(2, brennelementName);
                preparedStatement.setObject(3, new java.sql.Timestamp(new Date().getTime()));
                ;
                preparedStatement.execute();
            } catch (SQLException e) {
                System.out.println("Fehler beim Datenbankzugriff " + e.getMessage());
                e.printStackTrace();
            }
            disconnect();
        }
        return result;
    }
}
