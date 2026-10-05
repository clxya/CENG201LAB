package game.inventory;

/**
 * Represents a single game title available in the shop.
 * Access modifiers are chosen to enforce least privilege.
 */
public class Item {

    // 1. En az yetki prensibi gereği alanlar private
    private String name;
    private String genre;
    private int stockCount;
    private String serialCode;

    // 2. Her şeyi başlatan public constructor
    public Item(String name, String genre, int stockCount, String serialCode) {
        this.name = name;
        this.genre = genre;
        this.stockCount = stockCount;
        this.serialCode = serialCode;
    }

    // 3. İsim, tür ve stok için public getter'lar (SerialCode için yok!)
    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getStockCount() {
        return stockCount;
    }

    /**
     * Paket içi (Package-private): Yalnızca game.game.inventory paketinden erişilebilir.
     * Dış dünyadan gizlidir. Envanter denetimi (audit) için kullanılır.
     */
    String getSerialCode() {
        return serialCode;
    }

    /**
     * Private yardımcı metot: Yalnızca sınıfın kendi içinden çağrılır.
     */
    private boolean isAvailable(int quantity) {
        return stockCount >= quantity;
    }

    /**
     * Stok düşme işlemi. Yeterli stok varsa azaltır, yoksa uyarı verir.
     */
    public void sell(int quantity) {
        if (isAvailable(quantity)) {
            stockCount -= quantity;
            System.out.println("Sold " + quantity + " copy/copies of " + name + ". Remaining stock: " + stockCount);
        } else {
            System.out.println("WARNING: Not enough stock for " + name + ". Requested: " + quantity + ", Available: " + stockCount);
        }
    }
}