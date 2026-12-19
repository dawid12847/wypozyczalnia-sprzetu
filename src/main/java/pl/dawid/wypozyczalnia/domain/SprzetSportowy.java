package pl.dawid.wypozyczalnia.domain;

import java.util.Objects;

public class SprzetSportowy {

    private final IdSprzetu id;
    private final String nazwa;
    private final KategoriaSprzetu kategoria;
    private final Kwota cenaZaDzien;
    private StatusSprzetu status;

    public SprzetSportowy(IdSprzetu id, String nazwa, KategoriaSprzetu kategoria, Kwota cenaZaDzien) {
        this.id = Objects.requireNonNull(id, "ID sprzętu nie może być puste");
        this.nazwa = Objects.requireNonNull(nazwa, "Nazwa sprzętu nie może być pusta").trim();
        if (this.nazwa.isBlank()) {
            throw new IllegalArgumentException("Nazwa sprzętu nie może być pusta");
        }
        this.kategoria = Objects.requireNonNull(kategoria, "Kategoria sprzętu nie może być pusta");
        this.cenaZaDzien = Objects.requireNonNull(cenaZaDzien, "Cena za dzień nie może być pusta");
        this.status = StatusSprzetu.DOSTEPNY;
    }

    public void wypozycz() {
        if (status != StatusSprzetu.DOSTEPNY) {
            throw new IllegalStateException("Sprzęt nie jest dostępny do wypożyczenia: " + status);
        }
        this.status = StatusSprzetu.WYPOZYCZONY;
    }

    public void zwroc() {
        if (status != StatusSprzetu.WYPOZYCZONY) {
            throw new IllegalStateException("Można zwrócić tylko wypożyczony sprzęt: " + status);
        }
        this.status = StatusSprzetu.DOSTEPNY;
    }

    public void oddajDoSerwisu() {
        this.status = StatusSprzetu.W_SERWISIE;
    }

    public IdSprzetu getId() {
        return id;
    }

    public String getNazwa() {
        return nazwa;
    }

    public KategoriaSprzetu getKategoria() {
        return kategoria;
    }

    public Kwota getCenaZaDzien() {
        return cenaZaDzien;
    }

    public StatusSprzetu getStatus() {
        return status;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SprzetSportowy other)) return false;
        return id.equals(other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
