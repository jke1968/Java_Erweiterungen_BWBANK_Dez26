package org.example;

public class Lieferant implements Person {

    private int nr;
    private String name;

    public Lieferant(int nr, String name) {
        this.nr = nr;
        this.name = name;
    }

    @Override
    public int getNr() {
        return nr;
    }

    @Override
    public String getName() {
        return name;
    }
}
