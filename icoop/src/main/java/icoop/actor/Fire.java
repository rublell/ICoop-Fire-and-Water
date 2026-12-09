package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.List;

import static icoop.actor.DamageType.damageType.PHYSIQUE;

public class Fire extends Projectile {

    private Animation animation;
    private int speed;

    /**
     * permet de créer le projectile des têtes de mort
     * initialise leur animation
     */
    public Fire(Area area, Orientation orientation, DiscreteCoordinates position,int MOVE_DURATION) {
        super(area, orientation, position,12);

        this.animation = new Animation("icoop/fire", 7, 1, 1, this, 16, 16, 4, true);
        this.speed = 9;

    }

    /**
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     * appelle la méthode qui lance les projectiles
     */
    @Override
    public void update(float deltaTime) {

        projectileThrow(animation, speed);

        super.update(deltaTime);

    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        super.interactWith(other, isCellInteraction);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of();
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return true;
    }

    @Override
    public boolean isViewInteractable() {
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {

    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    /**
     * @param canvas target, not null
     * dessine l'animation de la boule de feu
     */
    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    /**
     * classe imbriquée qui gère les interactions des boules de feu
     */
    private class FireInteractionHandler implements ICoopInteractionVisitor {

        /**
         * si le joueur n'est pas immunisé il prend alors un dégât de feu
         * la boule de feu s'arrête lorsqu'elle touche le joueur
         */
        @Override
        public void interactWith(ICoopPlayer player, boolean isCellInteraction) {
            if (!player.isImmiune()) {
                player.recieveDamage(PHYSIQUE);
                stop();
            }

        }

    }
}