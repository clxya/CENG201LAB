package game.inventory;

/**
 * Manages a collection of Items in the game shop.
 */
public class Inventory {

    private Item[] items; // Ürünleri tutan dizi
    private int count;    // Eklenen ürün sayısını takip eder

    public Inventory() {
        items = new Item[10];
        count = 0;
    }

    /** Envantere yeni bir ürün ekler. */
    public void addItem(Item item) {
        if (count < items.length) {
            items[count] = item;
            count++;
        }
    }

    /** Tüm ürünlerin adını, türünü ve stok miktarını listeler. */
    public void displayAll() {
        System.out.println("--- Inventory Listing ---");
        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getName() + "    | " + items[i].getGenre() + "   | Stock: " + items[i].getStockCount());
        }
    }

    /**
     * Her ürünün adını ve seri numarasını yazdırır.
     * Bu çalışır çünkü Inventory ve Item AYNI pakettedir (game.game.inventory).
     */
    public void auditSerialCodes() {
        System.out.println("--- Serial Code Audit ---");
        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getName() + "    -> " + items[i].getSerialCode());
        }
    }
}