// package Deklaration
// 1. sorgt für ein Präfix für den Klassennamen
// 2. erzeugt eine Ordnerstruktur unterhalb des Projektordners
package org.example;

// Definition einer Klasse namens "Start"
public class Start { // Beginn des scopes der Klasse "Start"
    // Definition der Methode "main"
    // static bedeutet: diese Methode kann ohne ein Objekt der Klasse "Start" aufgerufen werden
    static void main() { // Beginn des scopes der Methode "main
        // Aufruf der Methode println
        System.out.println("Enter main");
        // 1. erzeuge zunächst eine Variable vom Typ Konto
        Konto konto1 = null;
        // 2. erzeuge dann ein Objekt vom Typ Konto und weise es der Variablen zu:
        konto1 = new Konto(100,5);
        System.out.println("Erzeugt: "+konto1.getNr()+" "+konto1.getSaldo() );
        // das Ganze in einer Zeile:
        Konto konto2 = new Konto(101,0);
        System.out.println("Erzeugt: "+konto2.getNr()+" "+konto2.getSaldo());

        Kunde kunde = new Kunde("Gosling","Los Angeles");
        kunde.addKonto(konto1);
        kunde.addKonto(konto2);
        kunde.printKontenListe();

        System.out.println("Erzeuge spezielle Konten und weise sie dem Kunden zu");
        Sparkonto sk = new Sparkonto(102,0,10000);
        Girokonto gk = new Girokonto(103,0,20000);
        kunde.addKonto(sk);
        kunde.addKonto(gk);
        kunde.printKontenListe();

        konto1.einzahlen(5000);
        konto2.auszahlen(1000);
        sk.einzahlen(2500);
        System.out.println("Nach Ein/Auszahlung");
        kunde.printKontenListe();

        System.out.println("Exit main");
    }
}
