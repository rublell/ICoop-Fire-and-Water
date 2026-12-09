package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.RegionOfInterest;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Staff extends ElementalItem implements ElementalEntity, Interactable {

    private int ANIMATION_DURATION = 32;
    private int ANIMATION_FRAME = 8;

    private Sprite[] sprites;
    private Element element;
    private Animation animation;

    /**
     * permet de créer les bâtons en fonction de leur élément
     * initialise leurs animations
     */
    public Staff(Area area, Orientation orientation, DiscreteCoordinates position, Element element) {
        super(area, orientation, position);
        this.element = element;

        sprites = new Sprite[ANIMATION_FRAME];
        animation = new Animation(ANIMATION_DURATION / ANIMATION_FRAME, sprites);
        if (this.element.equals(Element.FIRE)) {
            for (int i = 0; i < ANIMATION_FRAME; i++) {
                this.sprites[i] = new RPGSprite("icoop/staff_fire", 2, 2, this, new RegionOfInterest(i * 32, 0, 32, 32), new Vector(-0.5f, 0));
            }
        } else if (this.element.equals(Element.WATER)) {
            for (int i = 0; i < ANIMATION_FRAME; i++) {
                this.sprites[i] = new RPGSprite("icoop/staff_water", 2, 2, this, new RegionOfInterest(i * 32, 0, 32, 32), new Vector(-0.5f, 0));
            }
        }
        area.registerActor(this);
    }

    /**
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     * met à jour l'animation en fonction du temps
     */
    @Override
    public void update(float deltaTime) {
        animation.update(deltaTime);
        super.update(deltaTime);

    }

    /**
     * @param canvas target, not null
     * dessine les bâtons
     */
    @Override
    public void draw(Canvas canvas) {
        animation.draw(canvas);
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

        /**
     * permet aux bâtons d'être collectés et retirés de la map
     */
    @Override
    public void collect() {
        super.collect();
        getOwnerArea().unregisterActor(this);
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
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public Element getElement() {
        return element;
    }
}
