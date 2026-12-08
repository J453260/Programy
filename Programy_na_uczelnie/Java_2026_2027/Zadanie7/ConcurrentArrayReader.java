import java.util.List;

/**
 * Interfejs współbieżnego poszukiwania danych w tablicy.
 */
public interface ConcurrentArrayReader {

    /**
     * Zakres indeksów. Zakres należy traktować włącznie z obiema granicami.
     *
     * @param min minimalny indeks
     * @param max maksymalny indeks
     */
    public record Range(int min, int max) {
    }

    /**
     * Zakres indeksów w dwóch wymiarach. Zakres należy traktować włącznie z obiema
     * granicami.
     *
     * @param cols zakres kolumn
     * @param rows zakres wierszy
     */
    public record Range2D(Range cols, Range rows) {
    }

    /**
     * Reprezentuje parę indeksów.
     */
    public record Index2D(int col, int row) {
    }

    /**
     * Para rekordów Index2D. Kolejność nie ma znaczenia.
     */
    public record Tuple(Index2D index1, Index2D index2) {
    }

    /**
     * Ustawia obiekt ArrayReader, który będzie używany do odczytu danych z tablicy.
     *
     * @param arrayReader obiekt ArrayReader
     */
    void setArrayReader(ArrayReader arrayReader);

    /**
     * Ustawia zakresy indeksów, które będą przeszukiwane przez poszczególne wątki.
     * Proces odczytu danych ma prowadzić tyle wątków ile obiektów Range2D
     * przekazano. Wątek może odczytywać dane wyłącznie z przydzielonego mu zakresu
     * indeksów.
     *
     * @param threadRanges lista zakresów indeksów dla poszczególnych wątków
     */
    void setThreadRanges(List<Range2D> threadRanges);

    /**
     * Początek przeszukiwania tablicy. Metoda ma uruchomić wątki, które będą
     * odczytywać dane z tablicy i szukać par indeksów, dla których wartości w
     * tablicy są równe. Metoda kończy się z chwilą odczytania wszystkich danych
     * wchodzących w zakres przekazanych zakresów indeksów.
     */
    void find();

    /**
     * Zwraca listę par indeksów, dla których wartości w tablicy są równe. Kolejność
     * par i kolejność indeksów w parach nie ma znaczenia. Przed zakończeniem
     * metody, wątki używane w trakcie poszukiwań mają być zakończone (stan
     * TERMINATED).
     *
     * @return lista par indeksów
     */
    List<Tuple> getPairsPositions();
}