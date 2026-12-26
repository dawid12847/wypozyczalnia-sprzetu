# Wypożyczalnia sprzętu sportowego

Projekt zaliczeniowy z przedmiotu **Zaawansowane techniki obiektowe** (Java 21 + Maven, aplikacja konsolowa z architekturą warstwową).

## Architektura warstwowa (pl.dawid.wypozyczalnia)

- domain - obiekty wartości (Kwota, IdSprzetu), typy wyliczeniowe (KategoriaSprzetu, StatusSprzetu), encje (SprzetSportowy, Klient, Wypozyczenie) oraz kontrakty repozytoriów (SprzetRepository, WypozyczenieRepository).
- application - przypadki użycia i logika koordynująca (WypozyczalniaService).
- infrastructure - implementacje repozytoriów w pamięci (InMemorySprzetRepository, InMemoryWypozyczenieRepository).
- ui - interfejs konsolowy (Main) oraz dane startowe (DaneStartowe).

## Zastosowane techniki obiektowe

- Hermetyzacja i walidacja niezmienników w konstruktorach oraz metodach domenowych (m.in. zmiana statusu sprzętu i blokada ponownego zakończenia wypożyczenia).
- Niezmienne obiekty wartości (w tym record dla IdSprzetu oraz BigDecimal z zaokrąglaniem w Kwota).
- Odwrócenie zależności (serwis aplikacyjny zależy od interfejsów z warstwy domain, a nie od konkretnych implementacji w pamięci).

## Uruchomienie i testy

Testy jednostkowe (JUnit 5):
mvn test

Uruchomienie aplikacji konsolowej:
mvn compile exec:java -Dexec.mainClass="pl.dawid.wypozyczalnia.ui.Main"
