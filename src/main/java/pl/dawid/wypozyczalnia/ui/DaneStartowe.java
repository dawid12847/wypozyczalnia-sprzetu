package pl.dawid.wypozyczalnia.ui;

import pl.dawid.wypozyczalnia.application.WypozyczalniaService;
import pl.dawid.wypozyczalnia.domain.IdSprzetu;
import pl.dawid.wypozyczalnia.domain.KategoriaSprzetu;
import pl.dawid.wypozyczalnia.domain.Kwota;

public final class DaneStartowe {

    private DaneStartowe() {
    }

    public static void zaladuj(WypozyczalniaService service) {
        service.dodajSprzet(new IdSprzetu("R-01"), "Rower MTB Trek", KategoriaSprzetu.ROWER, Kwota.zZl(65));
        service.dodajSprzet(new IdSprzetu("N-01"), "Narty Salomon 170", KategoriaSprzetu.NARTY, Kwota.zZl(80));
        service.dodajSprzet(new IdSprzetu("S-01"), "Deska SUP Touring", KategoriaSprzetu.DESKA_SUP, Kwota.zZl(55));
        service.dodajSprzet(new IdSprzetu("K-01"), "Kajak dwuosobowy", KategoriaSprzetu.KAJAK, Kwota.zZl(70));
    }
}
