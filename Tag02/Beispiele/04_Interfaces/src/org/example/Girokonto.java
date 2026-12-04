package org.example;

public class Girokonto extends Konto {
    private int dispo;

    public Girokonto(int nr, float saldo, int dispo) {
        super(nr, saldo);
        this.dispo = dispo;
    }

    public int getDispo() {
        return dispo;
    }
}
