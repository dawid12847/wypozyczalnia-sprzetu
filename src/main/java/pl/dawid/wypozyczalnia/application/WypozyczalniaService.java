package pl.dawid.wypozyczalnia.application;

import pl.dawid.wypozyczalnia.domain.IdSprzetu;
import pl.dawid.wypozyczalnia.domain.KategoriaSprzetu;
import pl.dawid.wypozyczalnia.domain.Klient;
import pl.dawid.wypozyczalnia.domain.Kwota;
import pl.dawid.wypozyczalnia.domain.SprzetRepository;
import pl.dawid.wypozyczalnia.domain.SprzetSportowy;
import pl.dawid.wypozyczalnia.domain.Wypozyczenie;
import pl.dawid.wypozyczalnia.domain.WypozyczenieRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

public class WypozyczalniaService {

    private final SprzetRepository sprzetRepository;
    private final WypozyczenieRepository wypozyczenieRepository;

    public WypozyczalniaService(SprzetRepository sprzetRepository, WypozyczenieRepository wypozyczenieRepository) {
        this.sprzetRepository = Objects.requireNonNull(sprzetRepository, "Repozytorium sprzętu nie może być puste");
        this.wypozyczenieRepository = Objects.requireNonNull(wypozyczenieRepository, "Repozytorium wypożyczeń nie może być puste");
    }

    public void dodajSprzet(IdSprzetu id, String nazwa, KategoriaSprzetu kategoria, Kwota cenaZaDzien) {
        SprzetSportowy sprzet = new SprzetSportowy(id, nazwa, kategoria, cenaZaDzien);
        sprzetRepository.zapisz(sprzet);
    }

    public Wypozyczenie wypozycz(String idWypozyczenia, IdSprzetu idSprzetu, Klient klient, LocalDate dataOd, LocalDate dataDo) {
        SprzetSportowy sprzet = sprzetRepository.znajdzPoId(idSprzetu)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono sprzętu: " + idSprzetu.wartosc()));

        Wypozyczenie wypozyczenie = new Wypozyczenie(idWypozyczenia, sprzet, klient, dataOd, dataDo);
        wypozyczenieRepository.zapisz(wypozyczenie);
        return wypozyczenie;
    }

    public Kwota zwrocSprzet(String idWypozyczenia) {
        Wypozyczenie wypozyczenie = wypozyczenieRepository.znajdzPoId(idWypozyczenia)
                .orElseThrow(() -> new IllegalArgumentException("Nie znaleziono wypożyczenia: " + idWypozyczenia));

        wypozyczenie.zakoncz();
        return wypozyczenie.obliczKoszt();
    }

    public List<SprzetSportowy> listaDostepnegoSprzetu() {
        return sprzetRepository.znajdzDostepne();
    }

    public List<Wypozyczenie> listaAktywnychWypozyczen() {
        return wypozyczenieRepository.znajdzAktywne();
    }
}
