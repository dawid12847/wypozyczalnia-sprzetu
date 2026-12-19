package pl.dawid.wypozyczalnia.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class KwotaTest {

    @Test
    void powinienZaokraglicKwoteDoDwochMiejscPoPrzecinku() {
        Kwota kwota = Kwota.zZl(12.345);
        assertEquals(new BigDecimal("12.35"), kwota.wartosc());
    }

    @Test
    void powinienDodacDwieKwoty() {
        Kwota suma = Kwota.zZl(50).dodaj(Kwota.zZl(25.5));
        assertEquals(new BigDecimal("75.50"), suma.wartosc());
    }

    @Test
    void powinienPomnozycKwotePrzezLiczbeDni() {
        Kwota koszt = Kwota.zZl(40).pomnozPrzez(3);
        assertEquals(new BigDecimal("120.00"), koszt.wartosc());
    }

    @Test
    void powinienOdrzucicUjemnaKwote() {
        assertThrows(IllegalArgumentException.class, () -> Kwota.zZl(-1));
    }

    @Test
    void powinienOdrzucicUjemnaLiczbeDni() {
        assertThrows(IllegalArgumentException.class, () -> Kwota.zZl(50).pomnozPrzez(-2));
    }
}
