package org.example;
// Sparkonto ist Subklasse von Konto
// Sparkonto implmentiert das Interfac Anlage
// "Ein Sparkonto ist ein Konto und ist eine Anlage"
public class Sparkonto extends Konto implements Anlage {
    private int verfRahmen;
    public Sparkonto(int nr, float saldo, int verfRahmen) {
        super(nr,saldo);
        this.verfRahmen = verfRahmen;
    }

    public int getVerfRahmen() {
        return verfRahmen;
    }

    // getNr wird von der Basisklasse Konto geerbt

    @Override
    public float getWert() {
        return getSaldo();
    }
}
