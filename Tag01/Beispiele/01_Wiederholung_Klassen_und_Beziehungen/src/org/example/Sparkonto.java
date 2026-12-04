package org.example;
// Sparkonto ist Subklasse von Konto / erbt von Konto
// -> Vererbungsbeziehung
public class Sparkonto extends Konto {
    private int verfRahmen;
    public Sparkonto(int nr, float saldo, int verfRahmen) {
        // ruft einen Konstruktor der Basisklasse
        super(nr,saldo);
        this.verfRahmen = verfRahmen;
    }

    public int getVerfRahmen() {
        return verfRahmen;
    }
}
