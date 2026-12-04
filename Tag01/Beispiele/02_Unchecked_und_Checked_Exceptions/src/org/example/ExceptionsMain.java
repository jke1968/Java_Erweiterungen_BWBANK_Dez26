package org.example;

public class ExceptionsMain {

    // teile wirft u.U. eine Exception
    // NennerNullException ist eine sog. "checked exception", d.h.
    // sie muss mit Hilfe von try..catch behandelt werden
    static int teile(int zaehler, int nenner) throws NennerNullException {
        int ergebnis = 0;
        if(nenner != 0) {
            ergebnis = zaehler / nenner;
            return  ergebnis;
        } else {
            // werfe eine NennerNullException
            throw new NennerNullException("Kann nicht durch 0 teilen");
        }
    }
    static void demoCheckedExceptions() {
        int ergebnis = 0;
        // Behandle die Exception in dieser Methode
        // -> verwende das try..catch Konstrukt
        try {
            // wenn teile eine Exception wirft,
            // dann wird in den catch-Block verzweigt
            ergebnis = teile(4,0);
            // andernfalls geht es hier weiter:
            System.out.println("Ergebnis = "+ergebnis);
        } catch(NennerNullException ex) {
            System.out.println("Fehler beim Teilen: "+ex.getMessage());
        }
    }

    static void demoUncheckedExceptions() {
        // Definiere ein 3-stelliges Array
        int[] numbers = new int[3];
        // unchecked exception #1 : ArrayIndexOutOfBoundsException
        // System.out.println("Position 3 im Array: "+numbers[3]);

        // unchecked exception #2 : ClassCastException
        int i = 0;
        Object o = new Object();
        i = (int)o;
    }

    static void main() {
        System.out.println("Enter main");
        // demoUncheckedExceptions();
        demoCheckedExceptions();
        Person p1 = new Person(100,"Gosling");
        Person p2 = new Person(101,"Hejlsberg");
        System.out.println("Exit main");
    }
}
