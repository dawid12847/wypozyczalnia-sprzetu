package pl.dawid.wypozyczalnia.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public record Kwota(BigDecimal wartosc) {

public static final Kwota ZERO = new Kwota(BigDecimal.ZERO);

public Kwota {
    Objects.requireNonNull(wartosc, "Kwota nie może być pusta (null)");
    wartosc = wartosc.setScale(2, RoundingMode.HALF_UP);
    if (wartosc.compareTo(BigDecimal.ZERO) < 0) {
        throw new IllegalArgumentException("Kwota nie może być ujemna: " + wartosc);
    }
}

public static Kwota zZl(double kwota) {
    return new Kwota(BigDecimal.valueOf(kwota));
}

public Kwota dodaj(Kwota inna) {
    Objects.requireNonNull(inna, "Dodawana kwota nie może być pusta");
    return new Kwota(this.wartosc.add(inna.wartosc));
}

public Kwota pomnozPrzez(int dni) {
    if (dni < 0) {
        throw new IllegalArgumentException("Liczba dni nie może być ujemna: " + dni);
    }
    return new Kwota(this.wartosc.multiply(BigDecimal.valueOf(dni)));
}
}
