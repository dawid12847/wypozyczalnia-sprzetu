package pl.dawid.wypozyczalnia.domain;

import java.util.Objects;

public record Klient(String id, String imie, String nazwisko, String email) {

    public Klient {
        Objects.requireNonNull(id, "ID klienta nie może być puste");
        Objects.requireNonNull(imie, "Imię nie może być puste");
        Objects.requireNonNull(nazwisko, "Nazwisko nie może być puste");
        Objects.requireNonNull(email, "Email nie może być pusty");

        id = id.trim();
        imie = imie.trim();
        nazwisko = nazwisko.trim();
        email = email.trim();

        if (id.isBlank() || imie.isBlank() || nazwisko.isBlank()) {
            throw new IllegalArgumentException("ID, imię i nazwisko klienta nie mogą być puste");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Niepoprawny adres email: " + email);
        }
    }

    public String pelneImie() {
        return imie + " " + nazwisko;
    }
}
