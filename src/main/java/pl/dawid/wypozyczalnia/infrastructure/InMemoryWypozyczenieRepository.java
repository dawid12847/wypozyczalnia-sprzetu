package pl.dawid.wypozyczalnia.infrastructure;

import pl.dawid.wypozyczalnia.domain.Wypozyczenie;
import pl.dawid.wypozyczalnia.domain.WypozyczenieRepository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class InMemoryWypozyczenieRepository implements WypozyczenieRepository {

    private final Map<String, Wypozyczenie> wypozyczenia = new LinkedHashMap<>();

    @Override
    public void zapisz(Wypozyczenie wypozyczenie) {
        Objects.requireNonNull(wypozyczenie, "Wypożyczenie nie może być puste");
        wypozyczenia.put(wypozyczenie.getId(), wypozyczenie);
    }

    @Override
    public Optional<Wypozyczenie> znajdzPoId(String id) {
        Objects.requireNonNull(id, "ID wypożyczenia nie może być puste");
        return Optional.ofNullable(wypozyczenia.get(id));
    }

    @Override
    public List<Wypozyczenie> znajdzWszystkie() {
        return new ArrayList<>(wypozyczenia.values());
    }

    @Override
    public List<Wypozyczenie> znajdzAktywne() {
        return wypozyczenia.values().stream()
                .filter(w -> !w.isZakonczone())
                .toList();
    }
}
