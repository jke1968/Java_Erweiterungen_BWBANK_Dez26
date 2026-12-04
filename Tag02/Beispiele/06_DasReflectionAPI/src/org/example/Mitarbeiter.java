package org.example;

public class Mitarbeiter implements Person {
    private int nr;
    private String name;

    private int gehalt;

    // default constructor / no arg constructor
    public Mitarbeiter() {
        this.nr = 0;
        this.name = "N.A.";
    }
    // 2-arg constructor
    public Mitarbeiter(int nr, String name) {
        this.nr = nr;
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "nr=" + nr +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("finalize called for Object of type Person on thread "+Thread.currentThread().getName());
    }

    @Override
    public int getNr() {
        return nr;
    }

    @Override
    public String getName() {
        return name;
    }
    public int getGehalt() {
        return gehalt;
    }


}
