import java.util.Map;

/**
 * Interfejs reprezentujący magazyn, który może przyjmować dostawy produktów
 * spożywczych oraz realizować zamówienia na te produkty.
 */
public interface Warehouse {
    /**
     * Dostawa produktów spożywczych do magazynu. Klucz to produkt, a wartość to
     * liczba sztuk dostarczonego produktu.
     *
     * @param products mapa produktów i ich ilości
     */
    void delivery(Map<Product, Integer> products);

    /**
     * Zamówienie na produkty spożywcze z magazynu. Klucz to produkt, a wartość to
     * liczba sztuk zamówionego produktu. Zakończenie metody powinno skutkować
     * zmniejszeniem ilości produktów w magazynie o zamówione ilości.
     *
     * @param products mapa produktów i ich ilości
     */
    void order(Map<Product, Integer> products);
}