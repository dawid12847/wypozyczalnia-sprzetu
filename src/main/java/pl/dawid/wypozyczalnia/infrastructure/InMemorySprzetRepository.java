package pl.dawid.wypozyczalnia.infrastructure;

import pl.dawid.wypozyczalnia.domain.IdSprzetu;
import pl.dawid.wypozyczalnia.domain.SprzetRepository;
import pl.dawid.wypozyczalnia.domain.SprzetSportowy;
import pl.dawid.wypozyczalnia.domain.StatusSprzetu;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class InMemorySprzetRepository implements SprzetRepository {

    private final Map<IdSprzetu, SprzetSportowy> magazyn = new HashMap<>();

    @Override
    public void zapisz(SprzetSportowy sprzet) {
        Objects.requireNonNull(sprzet, "Sprzęt nie może być pusty");
        magazyn.put(sprzet.getId(), sprzet);
    }

    @Override
    public Optional<SprzetSportowy> znajdzPoId(IdSprzetu id) {
        Objects.requireNonNull(id, "ID sprzętu nie może być puste");
        return Optional.ofNullable(magazyn.get(id));
    }

    @Override
    public List<SprzetSportowy> znajdzWszystkie() {
        return new ArrayList<>(magazyn.values());
    }

    @Override
    public List<SprzetSportowy> znajdzDostepne() {
        return magazyn.values().stream()
                .filter(s -> s.getStatus() == StatusSprzetu.DOSTEPNY)
                .toList();
    }
}
