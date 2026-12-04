package org.example;

public class Konto {
    // Attribute
    private int nr;
    private float saldo;
    // Konstruktor
    public Konto(int nr, float saldo) {
        this.nr = nr;
        this.saldo = saldo;
    }
    // getter/setter
    int getNr() {
        return nr;
    }
    float getSaldo() {
        return  saldo;
    }
    // Methoden
    void einzahlen(float betrag) {
        saldo += betrag;
    }
    void auszahlen(float betrag) {
        saldo -= betrag;
    }
}
