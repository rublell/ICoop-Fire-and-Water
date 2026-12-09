package icoop.handler;

import icoop.actor.*;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
/**
 * Visiteur d'interactions pour les entités d'ICoop.
 */

public interface ICoopInteractionVisitor extends AreaInteractionVisitor {
    // une méthode d'interaction par Interactable concret

    /**
     * permet de gérer les interactions entre acteurs
     */
    default void interactWith(ICoopPlayer player, boolean isCellInteraction){}
    default void interactWith(Door door, boolean isCellInteraction) {}
    default void interactWith(Explosif explosif, boolean isCellInteraction){}
    default void interactWith(Rock rock, boolean isCellInteraction){}
    default void interactWith(Orb orb, boolean isCellInteraction){}
    default void interactWith(ElementalWall elementalWall, boolean isCellInteraction){}
    default void interactWith(Heart heart, boolean isCellInteraction){}
    default void interactWith(Staff staff, boolean isCellInteraction){}
    default void interactWith(Foe foe, boolean isCellInteraction){}
    default void interactWith(Key key, boolean isCellInteraction){}
    default void interactWith(BombFoe bomb, boolean isCellInteraction) {}
    default void interactWith(DarkLord lord, boolean isCellInteraction) {}
    default void interactWith(Coin piece, boolean isCellInteraction) {}
    default void interactWith(Bow bow, boolean isCellInteraction){}
}
