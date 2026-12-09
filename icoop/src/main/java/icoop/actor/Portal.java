package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.AreaEntity;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Portal extends AreaEntity implements Interactable, Logic {

    private Sprite sprites;
    private boolean activate = false;
    private Key keyFire;
    private Key keyWater;
    private Logic signal;

    /**
     * permet de dessiner le portail
     * prend en entrée les clés (Logic) pour décider ensuite si le portail doit se dessiner ou non
     */
    public Portal(Area area, Orientation orientation, DiscreteCoordinates position, Key keyFire, Key keyWater) {
        super(area, orientation, position);

        this.keyFire = keyFire;
        this.keyWater = keyWater;
        this.sprites = new RPGSprite("shadow", 1, 1, this, new RegionOfInterest(0, 0, 32, 32));
    }

    public Portal(Area area, Orientation orientation, DiscreteCoordinates position, Logic signal) {
        super(area, orientation, position);

        this.signal = signal;
        this.sprites = new RPGSprite("shadow", 1, 1, this, new RegionOfInterest(0, 0, 32, 32));
    }

    /**
     * @param canvas target, not null
     * dessine le portail s'il est actif
     */
    @Override
    public void draw(Canvas canvas) {
        if(activate){
            sprites.draw(canvas);
        }
    }

    /**
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     * définit si le portail est actif selon que les deux clés ont été ramassées ou non
     */
    @Override
    public void update(float deltaTime){
        activate = keyFire.isCollected() && keyWater.isCollected();
        super.update(deltaTime);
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
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction) {
        if (activate) {
            ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
        }
    }

    @Override
    public boolean isOn() {
        return activate;
    }

    @Override
    public boolean isOff() {
        return !activate;
    }
}