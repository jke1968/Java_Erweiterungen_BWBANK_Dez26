package org.example;

public class Person extends  Object {

    // Da die Klasse Adresse eine private inner class der Klasse Person ist
    // können Objekte der Klasse Adresse nur innerhalb der Person erzeugt werden
    private class Adresse {
        private String strasse;
        private String hausnummer;
        private String PLZ;
        private String ort;

        public Adresse(String strasse, String hausnummer, String PLZ, String ort) {
            this.strasse = strasse;
            this.hausnummer = hausnummer;
            this.PLZ = PLZ;
            this.ort = ort;
        }

        public String getStrasse() {
            return strasse;
        }

        public String getHausnummer() {
            return hausnummer;
        }

        public String getPLZ() {
            return PLZ;
        }

        public String getOrt() {
            return ort;
        }

        @Override
        public String toString() {
            return "Adresse{" +
                    "strasse='" + strasse + '\'' +
                    ", hausnummer='" + hausnummer + '\'' +
                    ", PLZ='" + PLZ + '\'' +
                    ", ort='" + ort + '\'' +
                    '}';
        }
    }

    private int nr;
    private String name;
    // 1 zu 1 Assoziation zur Klasse Adresse
    // da Adresse einer Inner Class ist,
    // ist diese Assoziation jetzt eine sog. Komposition
    private Adresse adresse;

    public Person(int nr, String name, String strasse, String hausnummer, String plz, String ort) {
        this.nr = nr;
        this.name = name;
        this.adresse = new Adresse(strasse,hausnummer,plz,ort);
    }

    public int getNr() {
        return nr;
    }

    public String getName() {
        return name;
    }
    public Adresse getAdresse() {
        return adresse;
    }

    // überschriebene Methode toString() aus der Klasse java.lang.Object
    @Override // -> @Override ist eine sog. Annotation
              // -> sie erzwingt, dass die folgende Methode eine Methode
              // der Basisklasse überschreibt
    public String toString() {
        return "Person{" +
                "nr=" + nr +
                ", name='" + name + '\'' +
                ", adresse=" + adresse +
                '}';
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Finalize called for object of class Person");
    }
}
