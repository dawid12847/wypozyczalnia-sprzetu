package pl.dawid.wypozyczalnia.domain;

import java.util.List;
import java.util.Optional;

public interface SprzetRepository {

    void zapisz(SprzetSportowy sprzet);

    Optional<SprzetSportowy> znajdzPoId(IdSprzetu id);

    List<SprzetSportowy> znajdzWszystkie();

    List<SprzetSportowy> znajdzDostepne();
}
