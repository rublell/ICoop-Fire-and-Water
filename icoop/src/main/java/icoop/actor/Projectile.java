package icoop.actor;
import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import java.util.List;
import static icoop.actor.DamageType.damageType.PHYSIQUE;

public class Projectile extends MovableAreaEntity implements Interactor {

    protected int speed;
    private final int MOVE_DURATION;
    private ProjectilleInteractionHandler handler = new ProjectilleInteractionHandler();

    /**
     * permet de créer et gérer les différents types de projectiles
     */
    public Projectile(Area area, Orientation orientation, DiscreteCoordinates position, int MOVE_DURATION) {
        super(area, orientation, position);
        this.MOVE_DURATION = MOVE_DURATION;
        this.speed = 6;
    }

    /**
     * méthode qui permet à un projectile d'avancer en fonction d'une certaine vitesse et de la durée du mouvement
     */
    public void projectileThrow(Animation animation, int speed) {
        move(MOVE_DURATION / speed);
        animation.update(MOVE_DURATION / speed);
    }

    /**
     * permet à un projectile de se désenregistrer de l'aire lorsqu'il heurte quelque chose
     */
    public void stop() {
        getOwnerArea().unregisterActor(this);
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);

    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    @Override
    public boolean takeCellSpace() {
        return false;
    }

    @Override
    public boolean isCellInteractable() {
        return false;
    }

    @Override
    public boolean isViewInteractable() {
        return false;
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
        return false;
    }

    /**
     * classe imbriquée qui gère les interactions des projectiles
     */
    private class ProjectilleInteractionHandler implements ICoopInteractionVisitor {

        /**
         * permet à un projectile d'infliger des dégâts à un joueur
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

