package org.example;

public class Person {
    int nr;
    String name;

    // static block: wird genau 1 mal ausgeführt,
    // wenn die Klasse vom sog. class loader geladen wird
    static {
        System.out.println("Klasse Person geladen");
    }

    public Person(int nr, String name) {
        this.nr = nr;
        this.name = name;
    }

    public int getNr() {
        return nr;
    }

    public String getName() {
        return name;
    }

}
