import game.inventory.Item;
import game.inventory.Inventory;

public class GameShop {
    public static void main(String[] args) {

        Inventory shop = new Inventory();

        
        Item game1 = new Item("Galaxy Racer",  "Racing",  12, "GR-4421");
        Item game2 = new Item("Shadow Realm",  "RPG",      5, "SR-8873");
        Item game3 = new Item("Pixel Legends", "Strategy", 3, "PL-0091");

        // items
        shop.addItem(game1);
        shop.addItem(game2);
        shop.addItem(game3);

        // show list
        shop.displayAll();

        System.out.println();

        // sell
        game1.sell(4); // 12 - 4 = 8 kalacak
        game2.sell(6); // 5 stok var, 6 isteniyor -> Uyarı verecek!

        System.out.println();

        // display the renewed stock
        shop.displayAll();

        System.out.println();

        // audit
        shop.auditSerialCodes();
    }
}
