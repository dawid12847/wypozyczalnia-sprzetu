package pl.dawid.wypozyczalnia.domain;

import java.util.Objects;

public class StandardowaWycena implements StrategiaWyceny {
    @Override
    public Kwota obliczKoszt(Kwota stawkaDzienna, long liczbaDni) {
        Objects.requireNonNull(stawkaDzienna, "stawkaDzienna nie może być null");
        long dni = Math.max(1L, liczbaDni);
        int dniInt = Math.toIntExact(dni);
        return stawkaDzienna.pomnozPrzez(dniInt);
    }
}
