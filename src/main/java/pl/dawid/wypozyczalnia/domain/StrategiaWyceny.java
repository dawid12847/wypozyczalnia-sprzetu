package pl.dawid.wypozyczalnia.domain;

public interface StrategiaWyceny {
    Kwota obliczKoszt(Kwota stawkaDzienna, long liczbaDni);
}
