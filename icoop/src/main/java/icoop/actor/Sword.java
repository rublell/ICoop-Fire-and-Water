package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

import java.util.Collections;
import java.util.List;

public class Sword extends AreaEntity implements Interactor {

    private final SwordInteractionHandler handler;

    /**
     * permet de créer une épée
     */
    public Sword(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
        this.handler = new SwordInteractionHandler();
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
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
        return false;
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return getCurrentMainCellCoordinates().getNeighbours();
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
     * gère les interactions de l'épée
     */
    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    @Override
    public void update(float deltaTime) {
        super.update(deltaTime);
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    /**
     * classe imbriquée qui gère les interactions de l'épée avec d'autres acteurs
     */
    private class SwordInteractionHandler implements ICoopInteractionVisitor {

        /**
         * interaction qui fait que lorsqu'on frappe une bombe avec l'épée elle s'active
         */
        @Override
        public void interactWith(Explosif explosif, boolean isCellInteraction) {
            if (!isCellInteraction) {
                explosif.setSignal(Logic.TRUE);
            }
        }

        /**
         * permet à l'épée d'infliger des dégâts aux têtes de mort
         */
        @Override
        public void interactWith(Foe foe, boolean isCellInteraction){
            if (foe instanceof HellSkull hellSkul) {
                hellSkul.damage(1, ElementalEntity.Element.FIRE, DamageType.damageType.PHYSIQUE);
            }
        }

        /**
         * permet à l'épée d'infliger des dégâts à BombFoe
         */
        @Override
        public void interactWith(BombFoe bomb, boolean isCellInteraction) {
            if (bomb instanceof BombFoe bombFoe) {
                bombFoe.damage(1, ElementalEntity.Element.FIRE, DamageType.damageType.PHYSIQUE);
            }
        }
    }
}
