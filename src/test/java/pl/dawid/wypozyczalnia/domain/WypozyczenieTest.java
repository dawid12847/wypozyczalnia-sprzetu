package pl.dawid.wypozyczalnia.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WypozyczenieTest {

    private SprzetSportowy przykladowySprzet() {
        return new SprzetSportowy(
                new IdSprzetu("S-01"),
                "Deska SUP Touring",
                KategoriaSprzetu.DESKA_SUP,
                Kwota.zZl(55)
        );
    }

    private Klient przykladowyKlient() {
        return new Klient("K-01", "Piotr", "Zielinski", "piotr@example.com");
    }

    @Test
    void powinienWyznaczycMinimalnieJedenDzienPrzyTejSamejDacie() {
        LocalDate dzien = LocalDate.of(2026, 12, 26);
        Wypozyczenie wyp = new Wypozyczenie("W-01", przykladowySprzet(), przykladowyKlient(), dzien, dzien);

        assertEquals(1, wyp.liczbaDni());
        assertEquals(new BigDecimal("55.00"), wyp.obliczKoszt().wartosc());
    }

    @Test
    void powinienOdrzucicDateZakonczeniaWczesniejszaNizStart() {
        LocalDate start = LocalDate.of(2026, 12, 28);
        LocalDate koniec = LocalDate.of(2026, 12, 26);

        assertThrows(IllegalArgumentException.class,
                () -> new Wypozyczenie("W-02", przykladowySprzet(), przykladowyKlient(), start, koniec));
    }

    @Test
    void powinienZablokowacPonowneZakonczenieWypozyczenia() {
        LocalDate start = LocalDate.of(2026, 12, 26);
        Wypozyczenie wyp = new Wypozyczenie("W-03", przykladowySprzet(), przykladowyKlient(), start, start.plusDays(2));

        wyp.zakoncz();
        assertTrue(wyp.isZakonczone());
        assertThrows(IllegalStateException.class, wyp::zakoncz);
    }
}
