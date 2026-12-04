package org.example;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Scanner;

public class ReflectionMain {
    static void main() {
        System.out.println("Enter main");
        // Idee: der Benutzer soll einen String eingeben können,
        // dann soll das Programm versuchen, ein Objekt des Datentyps
        // zu erzeugen, den der String bezeichnet
        Scanner scanner = new Scanner(System.in);
        String input;
        while(true) {
            System.out.println("Von welchem speziellen Personentyp möchten Sie ein Objekt erzeugen?");
            input = scanner.next();
            if (input.equals("EXIT")) {
                break;
            }
            // geht nicht -> hinter dem new Operator muss ein Typname stehen
            // Object object = new input();
            try {
                // Schritt 1 : Erzeuge aus dem String 'input' einen (Daten)typnamen
                // d.h. ermittle zunächst das class object
                Class<?> clazz = Class.forName(input);
                // Schritt 2a : ermittle mit dem class object den default constructor
                // Constructor<Object> constructor = clazz.getConstructor();
                // Schritt 2b : ermittle mit dem class object den 2-arg constructor (int,String)
                Constructor<?> constructor = clazz.getConstructor(int.class, String.class);
                // Schritt 3 : erzeuge mit dem constructor object ein Objekt vom gewünschten Typ
                Person person = (Person) constructor.newInstance(100,"Gosling");
                System.out.println("Person-Objekt erzeugt: -"+person.getNr()+" "+person.getName()+"-");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            } catch (NoSuchMethodException e) {
                e.printStackTrace();
            } catch (InvocationTargetException e) {
                e.printStackTrace();
            } catch (InstantiationException e) {
                e.printStackTrace();
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }

        scanner.close();
        System.out.println("Exit main");
    }
}
