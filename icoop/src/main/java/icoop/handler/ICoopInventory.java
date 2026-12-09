package icoop.handler;

import ch.epfl.cs107.play.areagame.handler.Inventory;
import ch.epfl.cs107.play.areagame.handler.InventoryItem;

public class ICoopInventory extends Inventory {

    private ICoopItem item;

    /**
     * Le constructeur prend en paramètre le string du nom de l'unique inventaire où l'on stocke les items courants
     */
    public ICoopInventory(String pocketName) {
        super(pocketName);
    }

    /**
     * Ajoute à l'inventaire la quantité donnée de l'item donné.
     */
    public boolean addItem(InventoryItem item, int quantity) {
        return addPocketItem(item, quantity);
    }

    /**
     * Retire de l'inventaire la quantité donnée de l'item donné.
     */
    public boolean removeItem(InventoryItem item, int quantity) {
        return removePocketItem(item, quantity);
    }

    /**
     * permet l'accès à l'ordre des items du joueur pour que l'inventaire défile bien
     */
    public ICoopItem[] getItems(){
        return item.ITEM_ORDER;
    }
}
