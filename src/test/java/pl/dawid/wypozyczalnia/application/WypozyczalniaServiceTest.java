package pl.dawid.wypozyczalnia.application;

import org.junit.jupiter.api.Test;
import pl.dawid.wypozyczalnia.domain.IdSprzetu;
import pl.dawid.wypozyczalnia.domain.KategoriaSprzetu;
import pl.dawid.wypozyczalnia.domain.Klient;
import pl.dawid.wypozyczalnia.domain.Kwota;
import pl.dawid.wypozyczalnia.domain.SprzetSportowy;
import pl.dawid.wypozyczalnia.domain.StatusSprzetu;
import pl.dawid.wypozyczalnia.domain.Wypozyczenie;
import pl.dawid.wypozyczalnia.infrastructure.InMemorySprzetRepository;
import pl.dawid.wypozyczalnia.infrastructure.InMemoryWypozyczenieRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WypozyczalniaServiceTest {

    @Test
    void powinienWypozyczycIZwrocicSprzetLiczącKoszt() {
        InMemorySprzetRepository sprzetRepo = new InMemorySprzetRepository();
        InMemoryWypozyczenieRepository wypRepo = new InMemoryWypozyczenieRepository();
        WypozyczalniaService service = new WypozyczalniaService(sprzetRepo, wypRepo);

        IdSprzetu idSprzetu = new IdSprzetu("R-01");
        service.dodajSprzet(idSprzetu, "Rower MTB", KategoriaSprzetu.ROWER, Kwota.zZl(60));

        Klient klient = new Klient("K-1", "Jan", "Kowalski", "jan@example.com");
        LocalDate od = LocalDate.of(2026, 12, 10);
        LocalDate doDnia = LocalDate.of(2026, 12, 13);

        Wypozyczenie wyp = service.wypozycz("W-1", idSprzetu, klient, od, doDnia);
        assertEquals(1, service.listaAktywnychWypozyczen().size());
        assertEquals(StatusSprzetu.WYPOZYCZONY, sprzetRepo.znajdzPoId(idSprzetu).orElseThrow().getStatus());

        Kwota koszt = service.zwrocSprzet(wyp.getId());
        assertEquals(new BigDecimal("180.00"), koszt.wartosc());
        assertEquals(0, service.listaAktywnychWypozyczen().size());
        assertEquals(StatusSprzetu.DOSTEPNY, sprzetRepo.znajdzPoId(idSprzetu).orElseThrow().getStatus());
    }

    @Test
    void powinienRzucicWyjatekDlaNieistniejacegoSprzetu() {
        WypozyczalniaService service = new WypozyczalniaService(
                new InMemorySprzetRepository(),
                new InMemoryWypozyczenieRepository()
        );
        Klient klient = new Klient("K-1", "Anna", "Nowak", "anna@example.com");
        LocalDate od = LocalDate.of(2026, 12, 10);

        assertThrows(IllegalArgumentException.class,
                () -> service.wypozycz("W-1", new IdSprzetu("BRAK"), klient, od, od.plusDays(2)));
    }
}
