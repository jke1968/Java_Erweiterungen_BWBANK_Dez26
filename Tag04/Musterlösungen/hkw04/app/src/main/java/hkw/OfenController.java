package hkw;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

import hkw.brennelemente.Dose;
import hkw.brennelemente.Holz;
import hkw.brennelemente.Papier;
import hkw.ofen.Ofen;
import hkw.persistence.Database;
import hkw.util.ObjectFactory;

public class OfenController {

	private Ofen ofen;
	private ObjectFactory objectFactory;
	private String filename;
	private Database db;

	public OfenController() {
		ofen = new Ofen();
		objectFactory = new ObjectFactory();
		filename = "brennelemente.txt";
		db = new  Database();
	}

	/**
	 * Versucht, aus Parameter typeInfo ein Objekt zu erzeugen
	 * und den Ofen damit zu beladen
	 * @param typeInfo ein String der Form "<classname>;<type>"
	 */
	public  void beladeOfen(String typeInfo) {
		String[] columns = typeInfo.split(";");
		String classname = columns[0];
		String type = columns[1];
		Object object = objectFactory.create(classname,type, 10);
		if (object == null) {
			System.out.println("Objekt vom Typ " + classname + " konnte nicht erzeugt werden");
		} else {
			if (ofen.beladen(object)) {
				// verwendet den Namen des Windows-Users für die Log-Tabelle in der Datenbank
				db.logAction(System.getProperty("user.name"),object.getClass().getSimpleName());
			}
		}
	}
	/**
	 * belädt den Ofen mit verschiedenen Materialien, die
	 * zur Compilezeit festgelegt worden sind.
	 */
	public void verbrennen() {
		System.out.println("-> Starte HKW Simulation <-");
		for (int i = 0; i < 2; i++) {
			ofen.beladen(new Dose("Blech", 5));
			ofen.beladen(new Holz("Birke", 20));
			ofen.beladen(new Holz("Kirsche", 45));
			ofen.beladen(new Holz("Eiche", 35));
			ofen.beladen(new Papier("Pappe", 5));
			System.gc();
		}
		System.out.println("-> Beende HKW Simulation <-");
	}

	/**
	 * belädt den Ofen mit Materialien, die vom Benutzer eingegeben werden
	 */
	public void verbrenneInteraktiv() {
		Scanner scanner = new Scanner(System.in);
		String classname = "";
		String type = "";
		int brennwert = 0;
		System.out.println("-> Starte HKW Simulation <-");
		while (true) {
			System.out.println("Enter classname (EXIT to terminate program) ");
			classname = scanner.nextLine();
			if (classname.equals("EXIT")) {
				break;
			}
			System.out.println("Enter type: ");
			type = scanner.nextLine();
			System.out.println("Enter brennwert: ");
			brennwert = 0;
			try {
				brennwert = Integer.parseInt(scanner.nextLine());
				Object material = objectFactory.create(classname, type, brennwert);
				// Die ObjectFactory gibt null zurueck,
				// wenn kein Objekt erzeugt werden konnte
				if (material != null) {
					ofen.beladen(material);
				} else {
					System.out.println("Kein Brennvorgang gestartet");
				}
			} catch (NumberFormatException ex) {
				System.out.println(ex.getMessage());
			}
		}
		scanner.close();
		System.out.println("-> Beende HKW Simulation <-");
	}

	/**
	 * Liest Materialdaten aus einer CSV-Datei, versucht Objekte daraus zu erzeugen
	 * und mit diesen den Ofen zu beladen
	 */
	public void verbrenneVonDatei() {
		System.out.println("Try to read from " + filename);
		try (BufferedReader reader = new BufferedReader(new FileReader(filename, Charset.forName("UTF-8")))) {
			String zeile = "";
			while ((zeile = reader.readLine()) != null) {
				System.out.println("Gelesen: " + zeile);
				beladeOfen(zeile);
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * liest Materialdaten aus einer DB-Tabelle und
	 * speichert sie in einer HashMap. Versucht dann,
	 * den Ofen mit diesem Materialien zu beladen.
	 */
	public void verbrenneVonDB() {
		HashMap<String,String> elements = db.loadElements();
		for(String key : elements.keySet()) {
			String typeinfo = elements.get(key);
			beladeOfen(typeinfo);
		}
	}
	/**
	 * liest logische Namen vom Benutzer, lädt die passenden Strings aus
	 * der Datenbank und versucht dann, den Ofen mit den Materialien zu beladen
	 */
	public void verbrenneInteraktivVonDB() {
		String input = "";
		Scanner scanner = new Scanner(System.in);
		while(true) {
			System.out.println("Enter logical name: ");
			input = scanner.next();
			if(input.equalsIgnoreCase("EXIT")) {
				break;
			}
			String typeInfo = db.getTypeinfo(input);
			if(typeInfo==null) {
				System.out.println("Logischer Name "+input+" existiert nicht");
			} else {
				beladeOfen(typeInfo);
			}
		}
		scanner.close();
	}


	public void startWebService() {

	}


}
