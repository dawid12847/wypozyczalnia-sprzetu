package pl.dawid.wypozyczalnia.ui;

import pl.dawid.wypozyczalnia.application.WypozyczalniaService;
import pl.dawid.wypozyczalnia.domain.IdSprzetu;
import pl.dawid.wypozyczalnia.domain.KategoriaSprzetu;
import pl.dawid.wypozyczalnia.domain.Klient;
import pl.dawid.wypozyczalnia.domain.Kwota;
import pl.dawid.wypozyczalnia.domain.SprzetSportowy;
import pl.dawid.wypozyczalnia.domain.Wypozyczenie;
import pl.dawid.wypozyczalnia.infrastructure.InMemorySprzetRepository;
import pl.dawid.wypozyczalnia.infrastructure.InMemoryWypozyczenieRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        WypozyczalniaService service = new WypozyczalniaService(
                new InMemorySprzetRepository(),
                new InMemoryWypozyczenieRepository()
        );
        DaneStartowe.zaladuj(service);

        Scanner scanner = new Scanner(System.in);
        boolean dziala = true;

        System.out.println("=== Wypozyczalnia Sprzetu Sportowego ===");

        while (dziala) {
            System.out.println("\nWybierz opcje:");
            System.out.println("1. Pokaz dostepny sprzet");
            System.out.println("2. Dodaj nowy sprzet");
            System.out.println("3. Wypozycz sprzet");
            System.out.println("4. Zwroc sprzet");
            System.out.println("5. Pokaz aktywne wypozyczenia");
            System.out.println("0. Wyjscie");
            System.out.print("> ");

            String wybor = scanner.nextLine().trim();

            try {
                switch (wybor) {
                    case "1" -> pokazDostepnySprzet(service);
                    case "2" -> dodajSprzet(scanner, service);
                    case "3" -> wypozyczSprzet(scanner, service);
                    case "4" -> zwrocSprzet(scanner, service);
                    case "5" -> pokazAktywneWypozyczenia(service);
                    case "0" -> dziala = false;
                    default -> System.out.println("Nieznana opcja. Sprobuj ponownie.");
                }
            } catch (RuntimeException e) {
                System.out.println("Blad: " + e.getMessage());
            }
        }

        System.out.println("Zakonczono dzialanie aplikacji.");
    }

    private static void pokazDostepnySprzet(WypozyczalniaService service) {
        List<SprzetSportowy> dostepne = service.listaDostepnegoSprzetu();
        if (dostepne.isEmpty()) {
            System.out.println("Brak dostepnego sprzetu.");
            return;
        }
        dostepne.forEach(s -> System.out.printf("- [%s] %s (%s) - %s zl/dzien%n",
                s.getId().wartosc(), s.getNazwa(), s.getKategoria(), s.getCenaZaDzien().wartosc()));
    }

    private static void dodajSprzet(Scanner scanner, WypozyczalniaService service) {
        System.out.print("ID sprzetu (np. R-01): ");
        String id = scanner.nextLine();
        System.out.print("Nazwa: ");
        String nazwa = scanner.nextLine();
        System.out.print("Kategoria (ROWER, NARTY, DESKA_SUP, KAJAK): ");
        KategoriaSprzetu kategoria = KategoriaSprzetu.valueOf(scanner.nextLine().trim().toUpperCase());
        System.out.print("Cena za dzien (zl): ");
        double cena = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));

        service.dodajSprzet(new IdSprzetu(id), nazwa, kategoria, Kwota.zZl(cena));
        System.out.println("Dodano sprzet: " + nazwa);
    }

    private static void wypozyczSprzet(Scanner scanner, WypozyczalniaService service) {
        System.out.print("ID wypozyczenia (np. W-01): ");
        String idWyp = scanner.nextLine();
        System.out.print("ID sprzetu: ");
        String idSprzetu = scanner.nextLine();
        System.out.print("ID klienta: ");
        String idKlienta = scanner.nextLine();
        System.out.print("Imie klienta: ");
        String imie = scanner.nextLine();
        System.out.print("Nazwisko klienta: ");
        String nazwisko = scanner.nextLine();
        System.out.print("Email klienta: ");
        String email = scanner.nextLine();
        System.out.print("Liczba dni: ");
        int dni = Integer.parseInt(scanner.nextLine().trim());

        Klient klient = new Klient(idKlienta, imie, nazwisko, email);
        LocalDate od = LocalDate.now();
        Wypozyczenie wyp = service.wypozycz(idWyp, new IdSprzetu(idSprzetu), klient, od, od.plusDays(dni));
        System.out.println("Wypozyczono! Szacowany koszt: " + wyp.obliczKoszt().wartosc() + " zl");
    }

    private static void zwrocSprzet(Scanner scanner, WypozyczalniaService service) {
        System.out.print("ID wypozyczenia do zwrotu: ");
        String idWyp = scanner.nextLine();
        Kwota koszt = service.zwrocSprzet(idWyp);
        System.out.println("Sprzet zwrocony. Koszt wypozyczenia: " + koszt.wartosc() + " zl");
    }

    private static void pokazAktywneWypozyczenia(WypozyczalniaService service) {
        List<Wypozyczenie> aktywne = service.listaAktywnychWypozyczen();
        if (aktywne.isEmpty()) {
            System.out.println("Brak aktywnych wypozyczen.");
            return;
        }
        aktywne.forEach(w -> System.out.printf("- [%s] %s -> %s (do %s, koszt: %s zl)%n",
                w.getId(), w.getSprzet().getNazwa(), w.getKlient().pelneImie(),
                w.getDataDo(), w.obliczKoszt().wartosc()));
    }
}
