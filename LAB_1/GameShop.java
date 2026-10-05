import game.inventory.Item;
import game.inventory.Inventory;

public class GameShop {
    public static void main(String[] args) {

        Inventory shop = new Inventory();

        // 3 adet Item nesnesi oluşturup referanslarını saklayalım ki satıs yapabilelim
        Item game1 = new Item("Galaxy Racer",  "Racing",  12, "GR-4421");
        Item game2 = new Item("Shadow Realm",  "RPG",      5, "SR-8873");
        Item game3 = new Item("Pixel Legends", "Strategy", 3, "PL-0091");

        // Envantere ekleyelim
        shop.addItem(game1);
        shop.addItem(game2);
        shop.addItem(game3);

        // Tüm listeyi göster
        shop.displayAll();

        System.out.println();

        // Satış işlemleri
        game1.sell(4); // 12 - 4 = 8 kalacak
        game2.sell(6); // 5 stok var, 6 isteniyor -> Uyarı verecek!

        System.out.println();

        // Güncel stoğu tekrar listele
        shop.displayAll();

        System.out.println();

        // Seri kodlarını denetle (Audit)
        shop.auditSerialCodes();

        // -----------------------------------------------------------------
        // Neden derleme hatası (compile error) alınır? Açıklaması:
        // getSerialCode() metodu paket-içidir (package-private). GameShop sınıfı
        // root dizindedir ve 'game.inventory' paketinin dışındadır.
        // Bu yüzden Java bu metoda dışarıdan erişime izin vermez.
        // -----------------------------------------------------------------
        // System.out.println(game1.getSerialCode()); // ERİŞİM HATASI (Compile Error)
    }
}