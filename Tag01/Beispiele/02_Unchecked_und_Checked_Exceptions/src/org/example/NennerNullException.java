package org.example;

// NennerNullException ist eine spezielle Exception
// Subklasse von java.lang.Exception
// java.lang.Exception ist eine "checked exception", d.h.
// sie muss mit try-catch behandelt werden
public class NennerNullException extends Exception {
    public NennerNullException(String message) {
        super(message);
    }
}
