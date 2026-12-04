package org.example;
// Erst wenn das Interface Comparable<Person> implementiert wird,
// können 2 Objekte vom Typ Person verglichen werden
public class Person implements Comparable<Person> {
    private int nr;
    private String name;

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

    @Override
    public String toString() {
        return "Person{" +
                "nr=" + nr +
                ", name='" + name + '\'' +
                '}';
    }

    // natural ordering für Personen: vergleiche anhand der nr
    @Override
    public int compareTo(Person other) {
        if(this.nr < other.getNr()) {
            return -1;
        } else if (this.nr > other.getNr()) {
            return 1;
        } else {
            return 0;
        }
    }
}
