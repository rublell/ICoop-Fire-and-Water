package icoop;

import static ch.epfl.cs107.play.window.Keyboard.*;

/**
 * Configuration du clavier.
 * Touches de déplacement des deux joueurs et actions globales du jeu.
 */
public final class KeyBindings {

    /**
     * Touches utilisées pour le joueur rouge.
     */
    public static final PlayerKeyBindings RED_PLAYER_KEY_BINDINGS = new PlayerKeyBindings(Z, Q, S, D, E, A);

    /**
     * Touches utilisées pour le joueur bleu.
     */
    public static final PlayerKeyBindings BLUE_PLAYER_KEY_BINDINGS = new PlayerKeyBindings(I, J, K, L, U, O);
    /**
     * Touche pour passer au dialogue suivant.
     */
    public static final int NEXT_DIALOG = SPACE;
    /**
     * Touche pour relancer le jeu.
     */
    public static final int RESET_GAME = R;
    /**
     * Touche pour relancer l'aire.
     */
    public static final int RESET_AREA = T;

    private KeyBindings() {

    }

    /**
     * Touches utilisées par un joueur.
     *
     * @param up         Pour le déplacement vers le haut
     * @param left       Pour le déplacement vers la gauche
     * @param down       Pour le déplacement vers le bas
     * @param right      Pour le déplacement vers la droite
     * @param switchItem Pour changer d'objet en main
     * @param useItem    Pour utiliser l'objet en main
     */
    public record PlayerKeyBindings(int up, int left, int down, int right, int switchItem, int useItem) {
    }
}

