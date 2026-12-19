package pl.dawid.wypozyczalnia.domain;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SprzetSportowyTest {

    @Test
    void nowySprzetPowinienBycDostepny() {
        SprzetSportowy sprzet = new SprzetSportowy(
                new IdSprzetu("R-01"),
                "Rower MTB",
                KategoriaSprzetu.ROWER,
                Kwota.zZl(60)
        );

        assertEquals(StatusSprzetu.DOSTEPNY, sprzet.getStatus());
    }

    @Test
    void powinienZmienicStatusPoWypozyczeniuIZwrocie() {
        SprzetSportowy sprzet = new SprzetSportowy(
                new IdSprzetu("N-01"),
                "Narty",
                KategoriaSprzetu.NARTY,
                Kwota.zZl(80)
        );

        sprzet.wypozycz();
        assertEquals(StatusSprzetu.WYPOZYCZONY, sprzet.getStatus());

        sprzet.zwroc();
        assertEquals(StatusSprzetu.DOSTEPNY, sprzet.getStatus());
    }

    @Test
    void niePozwoliWypozyczycSprzetuWSerwisie() {
        SprzetSportowy sprzet = new SprzetSportowy(
                new IdSprzetu("K-01"),
                "Kajak",
                KategoriaSprzetu.KAJAK,
                Kwota.zZl(70)
        );

        sprzet.oddajDoSerwisu();
        assertThrows(IllegalStateException.class, sprzet::wypozycz);
    }
}
