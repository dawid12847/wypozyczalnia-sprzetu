package pl.dawid.wypozyczalnia.domain;

import java.util.List;
import java.util.Optional;

public interface WypozyczenieRepository {

    void zapisz(Wypozyczenie wypozyczenie);

    Optional<Wypozyczenie> znajdzPoId(String id);

    List<Wypozyczenie> znajdzWszystkie();

    List<Wypozyczenie> znajdzAktywne();
}
