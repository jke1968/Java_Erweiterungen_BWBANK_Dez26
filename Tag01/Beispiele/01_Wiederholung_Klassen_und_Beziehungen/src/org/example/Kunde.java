package org.example;

public class Kunde {
    private final int MAXKONTEN = 5;
    private String name;
    private String adresse;
    // 1-N Beziehung zur Klasse Konto
    // "Ein Kunde hat mehrere Konten"
    // -> Assoziations-Beziehung ("hat ein / hat mehrere")
    private Konto[] konten;
    private int anzahlKonten;
    public Kunde(String name, String adresse) {
        this.name = name;
        this.adresse = adresse;
        // erzeuge ein Array für MAXKONTEN Konto-Objekte
        konten = new Konto[MAXKONTEN];
        anzahlKonten = 0;
    }
    public String getName() {
        return name;
    }
    public String getAdresse() {
        return adresse;
    }
    public void addKonto(Konto konto) {
        if(anzahlKonten<MAXKONTEN) {
            this.konten[anzahlKonten]  = konto;
            anzahlKonten++;
        } else {
            System.out.println("Maximale Kontenanzahl erreicht");
        }
    }
    public void printKontenListe() {
        System.out.println("Alle Konten des Kunden "+name);
        for(int i=0; i<anzahlKonten; i++) {
            Konto k = konten[i];
            System.out.print("Nr: "+k.getNr()+" Saldo: "+k.getSaldo()+" ");
            if (k instanceof Girokonto) {
                // um die Variable k wie ein Girokonto behandeln zu können,
                // "caste" k nach Girokonto
                System.out.print("Girokonto mit Dispo: "+((Girokonto)k).getDispo());
            }
            if (k instanceof Sparkonto) {
                System.out.print("Sparkonto mit VerfRahmen: "+((Sparkonto)k).getVerfRahmen());
            }
            System.out.println();
        }
    }
}













