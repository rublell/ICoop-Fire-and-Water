package icoop.handler;

import ch.epfl.cs107.play.engine.actor.Dialog;

/**
 * interface permettant l'affichage de dialogues
 */
public interface DialogHandler {
    void publish(Dialog dialog);
}
