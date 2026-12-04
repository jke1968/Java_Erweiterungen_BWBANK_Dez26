package org.example;

// Ein Java record ist eine Klasse ohne Methoden,
// bei der getter/setter/Konstruktor und toString()
// automatisch generiert werden
public record Message(int id, String text) { }
