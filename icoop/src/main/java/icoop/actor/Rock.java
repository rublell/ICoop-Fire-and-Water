package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;

import ch.epfl.cs107.play.window.Canvas;

public class Rock extends Obstacle implements Interactable {
    private String name;
    private boolean destruction;
    private Sprite sprite;

    /**
     * permet la création de rochers
     * initialise leur sprite
     */
    public Rock(Area area, Orientation orientation, DiscreteCoordinates position, String name) {
        super(area, orientation, position, name);
        sprite = new RPGSprite(name, 1.0f, 1.0f, this);
        this.name = name;
    }

    /**
     * @param canvas target, not null
     * permet de faire afficher le dessin des rochers
     */
    @Override
    public void draw(Canvas canvas) {
        if (!destruction) {
            sprite.draw(canvas);
        }
    }

    /**
     * permet l'accès au nom de la pierre
     */
    public String getName(){
        return name;
    }

    /**
     * permet de savoir si un rocher a été détruit
     */
    public void isDestroyed(boolean exp) {
        destruction = exp;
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
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }
}