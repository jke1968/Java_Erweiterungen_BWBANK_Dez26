package org.example;

// Die Klasse Depot implementiert das Interface Anlage
// "Ein Depot ist eine Anlage"
public class Depot implements  Anlage {
    private int nr;
    private float wert;

    public Depot(int nr, float wert) {
        this.nr = nr;
        this.wert = wert;
    }

    @Override
    public int getNr() {
        return nr;
    }

    @Override
    public float getWert() {
        return wert;
    }
}
