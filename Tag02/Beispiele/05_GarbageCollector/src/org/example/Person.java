package org.example;

public class Person {
    private int nr;
    private String name;

    public Person(int nr, String name) {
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
}
