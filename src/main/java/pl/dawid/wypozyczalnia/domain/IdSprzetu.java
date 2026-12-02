package pl.dawid.wypozyczalnia.domain;

import java.util.Objects;

public record IdSprzetu(String wartosc) {

    public IdSprzetu {
        Objects.requireNonNull(wartosc, "ID sprzętu nie może być puste (null)");
        wartosc = wartosc.trim();
        if (wartosc.isBlank()) {
            throw new IllegalArgumentException("ID sprzętu nie może być puste");
        }
    }
}
