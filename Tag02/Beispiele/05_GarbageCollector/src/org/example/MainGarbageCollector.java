package org.example;

public class MainGarbageCollector {

    static void createPersonObjects() {
        Person p = new Person(100,"Gosling");
        // ab hier ist p nicht meht gültig,
        // also hat das Person-Objekt keine Referenz mehr
    }
    static void main() {
        System.out.println("enter main on thread "+Thread.currentThread().getName());
        createPersonObjects();
        System.gc();
        System.out.println("exit main on thread "+Thread.currentThread().getName());
    }
}
