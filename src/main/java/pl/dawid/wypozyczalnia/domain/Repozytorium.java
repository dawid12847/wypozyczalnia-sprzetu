package pl.dawid.wypozyczalnia.domain;

import java.util.List;
import java.util.Optional;

public interface Repozytorium<T, ID> {
    void zapisz(T element);
    Optional<T> znajdzPoId(ID id);
    List<T> wszystkie();
}
