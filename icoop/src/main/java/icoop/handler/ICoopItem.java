package icoop.handler;

import ch.epfl.cs107.play.areagame.handler.InventoryItem;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;

public enum ICoopItem implements InventoryItem {
    /**
     * type énuméré des items de l'inventaire
     */
    SWORD("icoop/sword.icon"),
    FIRE_KEY("icoop/key_red"),
    WATER_KEY("icoop/key_blue"),
    FIRE_STAFF("icoop/staff_fire.icon"),
    WATER_STAFF("icoop/staff_water.icon"),
    EXPLOSIVE("icoop/explosive"),
    BOW("icoop/bow.icon");

    private final Sprite sprite;
    private final int pocketId = 0;
    private String name;

    /**
     * Définit l'ordre des items
     */
    public static final ICoopItem[] ITEM_ORDER = {
            EXPLOSIVE, SWORD, FIRE_KEY, WATER_KEY, FIRE_STAFF, WATER_STAFF,BOW
    };

    /**
     * constructeur qui permet de créer un item et de le dessiner, grâce à son nom, dans le rond en haut à droite et à gauche
     */
    ICoopItem(String spriteName) {
        this.name = spriteName;
        this.sprite = new RPGSprite(spriteName, 1, 1, this.getSprite());
    }

    /**
     * @return le nom de l'item sous forme de chaîne de caractères.
     */
    public Sprite getSprite() {
        return sprite;
    }

    @Override
    public int getPocketId() {
        return pocketId;
    }
    @Override
    public String getName(){
        return name;
    }
}
