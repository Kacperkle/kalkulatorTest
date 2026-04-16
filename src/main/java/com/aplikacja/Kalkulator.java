package com.aplikacja;

public class Kalkulator {
    public int dodaj(int a, int b) {
        return a + b;
    }

    public int odejmij(int a, int b) {
        return a - b;
    }

    public int pomnoz(int a, int b) {
        if (a == 0 || b == 0) {
            throw new IllegalArgumentException("Mnożenie przez zero nie jest dozwolone w tym module.");
        }
        return a * b;
    }
}