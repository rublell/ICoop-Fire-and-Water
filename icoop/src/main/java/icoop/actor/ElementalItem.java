package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;

public abstract class ElementalItem extends ICoopCollectable implements ElementalEntity, Logic {

    private Element element;
    private boolean collecte = false;

    /**
     * permet de créer un item élémentaire
     */
    public ElementalItem(Area area, Orientation orientation, DiscreteCoordinates position) {
        super(area, orientation, position);
    }

    @Override
    public boolean isOn() {
        return isCollected();
    }

    @Override
    public boolean isOff() {
        return !isCollected();
    }

    /**
     * permet de collecter un objet et de le désenregistrer
     */
    public void collect(Element element) {
        if (element.equals(this.element)) {
            super.collect();
            getOwnerArea().unregisterActor(this);
            collecte = true;
        }
    }

    /**
     * permet de savoir si un objet a été collecté
     */
    @Override
    public boolean isCollected(){
        return collecte;
    }

    @Override
    public boolean isViewInteractable(){
            return true;
        }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
}
