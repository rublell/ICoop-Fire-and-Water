package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Key extends ElementalItem implements Logic, Interactable {

    private Element element;
    private boolean collected = false;
    private boolean active = false;
    private Sprite sprite;

    /**
     * permet de créer une clé
     * initialise le sprite des clés
     */
    public Key(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position);

        this.element = element;

        if (element.equals(Element.FIRE)){
            this.sprite = new Sprite("icoop/key_red", 0.6f, 0.6f, this);
        } else if (element.equals(Element.WATER)){
            this.sprite = new Sprite("icoop/key_blue", 0.6f, 0.6f, this);
        }
    }

    /**
     * @param canvas target, not null
     * permet de dessiner les clés si elles n'ont pas été collectées
     */
    @Override
    public void draw (Canvas canvas){
        if (!collected) {
            sprite.draw(canvas);
        }
    }

    /**
     * permet de collecter les clés et les désenregistrer
     */
    @Override
    public void collect(Element element) {
        if (element.equals(this.element)) {
            super.collect();
            getOwnerArea().unregisterActor(this);
            collected = true;
            active = true;
        }
    }

    /**
     * permet de savoir si une clé a été collectée
     */
    @Override
    public boolean isCollected(){
        return collected;
    }

    @Override
    public boolean isViewInteractable(){
        return false;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public boolean isOn() {
        return active;
    }

    @Override
    public boolean isOff() {
        return !active;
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
    public Element getElement() {
        return element;
    }
}
