package com.aplikacja;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KalkulatorTest {

    private Kalkulator kalkulator;

    @BeforeEach
    void setUp() {
        kalkulator = new Kalkulator();
    }

    @Test
    void testDodawaniePoprawne() {
        int wynik = kalkulator.dodaj(5, 3);
        assertEquals(8, wynik, "Wynik dodawania powinien być 8");
    }

    @Test
    void testOdejmowanieUjemne() {
        int wynik = kalkulator.odejmij(10, 15);
        assertEquals(-5, wynik, "Wynik powinien być ujemny");
    }

    @Test
    void testMnozeniePrzezZeroWyrzucaWyjatek() {
        assertThrows(IllegalArgumentException.class, () -> {
            kalkulator.pomnoz(5, 0);
        }, "Powinien zostać rzucony wyjątek, gdy mnożymy przez zero");
    }
}