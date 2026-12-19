package pl.dawid.wypozyczalnia.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Objects;

public class Wypozyczenie {

    private final String id;
    private final SprzetSportowy sprzet;
    private final Klient klient;
    private final LocalDate dataOd;
    private final LocalDate dataDo;
    private boolean zakonczone;

    public Wypozyczenie(String id, SprzetSportowy sprzet, Klient klient, LocalDate dataOd, LocalDate dataDo) {
        this.id = Objects.requireNonNull(id, "ID wypożyczenia nie może być puste").trim();
        if (this.id.isBlank()) {
            throw new IllegalArgumentException("ID wypożyczenia nie może być puste");
        }
        this.sprzet = Objects.requireNonNull(sprzet, "Sprzęt nie może być pusty");
        this.klient = Objects.requireNonNull(klient, "Klient nie może być pusty");
        this.dataOd = Objects.requireNonNull(dataOd, "Data rozpoczęcia nie może być pusta");
        this.dataDo = Objects.requireNonNull(dataDo, "Data zakończenia nie może być pusta");

        if (dataDo.isBefore(dataOd)) {
            throw new IllegalArgumentException("Data zakończenia nie może być wcześniejsza niż data rozpoczęcia");
        }

        this.sprzet.wypozycz();
        this.zakonczone = false;
    }

    public int liczbaDni() {
        long dni = ChronoUnit.DAYS.between(dataOd, dataDo);
        return (int) Math.max(1, dni);
    }

    public Kwota obliczKoszt() {
        return sprzet.getCenaZaDzien().pomnozPrzez(liczbaDni());
    }

    public void zakoncz() {
        if (zakonczone) {
            throw new IllegalStateException("Wypożyczenie jest już zakończone: " + id);
        }
        this.sprzet.zwroc();
        this.zakonczone = true;
    }

    public String getId() {
        return id;
    }

    public SprzetSportowy getSprzet() {
        return sprzet;
    }

    public Klient getKlient() {
        return klient;
    }

    public LocalDate getDataOd() {
        return dataOd;
    }

    public LocalDate getDataDo() {
        return dataDo;
    }

    public boolean isZakonczone() {
        return zakonczone;
    }
}
