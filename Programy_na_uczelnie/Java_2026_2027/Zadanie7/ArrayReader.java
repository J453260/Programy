/**
 * Interfejs do odczytu danych z tablicy dwuwymiarowej.
 */
public interface ArrayReader {
    /**
     * Wyjątek zgłaszany, gdy w tablicy nie ma danych dla podanych indeksów.
     */
    public class NoDataException extends Exception {
        private static final long serialVersionUID = -2651715317550499174L;
    }

    /**
     * Odczytuje wartość z tablicy dla podanych indeksów kolumny i wiersza.
     *
     * @param col kolumna
     * @param row wiersz
     * @return wartość zapisana w tablicy pod wskazanymi indeksami
     * @throws NoDataException brak danych
     */
    int get(int col, int row) throws NoDataException;
}