package org.example;

public class Konto {
    private int nr;
    private float saldo;
    public Konto(int nr, float saldo) {
        this.nr = nr;
        this.saldo = saldo;
    }
    public int getNr() {
        return nr;
    }
    public float getSaldo() {
        return  saldo;
    }
    public void einzahlen(float betrag) {
        saldo += betrag;
    }
    public void auszahlen(float betrag) {
        saldo -= betrag;
    }
}
