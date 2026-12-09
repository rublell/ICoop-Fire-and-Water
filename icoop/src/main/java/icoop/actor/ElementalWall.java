package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.RPGSprite;
import ch.epfl.cs107.play.engine.actor.Sprite;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.signal.logic.Logic;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class ElementalWall extends Obstacle implements Interactable, Interactor, ElementalEntity, ICoopInteractionVisitor {

    private Logic active;
    private Element element;
    private DiscreteCoordinates position;
    private ElementalWallInteractionHandler handler = new ElementalWallInteractionHandler();
    private Sprite[] sprites;

    /**
     * permet de créer un mur élémentaire
     * initialise les sprites des murs en fonction de leur élément
     */
    public ElementalWall(Area area, Orientation orientation, DiscreteCoordinates position, String name, Logic active, Element element) {
        super(area, orientation, position, name);

        this.active = active;
        this.element = element;
        this.position = position;

        switch (element){
            case Element.FIRE ->
                    this.sprites = RPGSprite.extractSprites("fire_wall", 4, 1, 1, this, Vector.ZERO, 256, 256);
            case Element.WATER ->
                    this.sprites = RPGSprite.extractSprites("water_wall", 4, 1, 1, this, Vector.ZERO, 256, 256);
        }
    }

    @Override
    public Element getElement() {
        return element;
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return List.of(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(position);
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return false;
    }

    @Override
    public boolean takeCellSpace(){
        return true;
    }

    @Override
    public boolean isCellInteractable(){
        return true;
    }

    @Override
    public boolean isViewInteractable(){
        return true;
    }

    @Override
    public void acceptInteraction(AreaInteractionVisitor v, boolean isCellInteraction){
        ((ICoopInteractionVisitor) v).interactWith(this, isCellInteraction);
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        other.acceptInteraction(handler, isCellInteraction);
    }

    /**
     * @param canvas target, not null
     * dessine les sprites des murs s'ils sont actifs
     */
    @Override
    public void draw (Canvas canvas){
        if(active.isOn()){
            Sprite sprite = sprites[getOrientation().ordinal()];
            sprite.draw(canvas);
        }
    }

    /**
     * donne accès à la Logic des murs dans le behavior
     */
    public Logic getActiveLogic() {
        return active;
    }

    /**
     * classe imbriquée permettant de gérer les interactions des murs
     */
    private class ElementalWallInteractionHandler implements ICoopInteractionVisitor{

        /**
         * permet de gérer les interactions entre acteurs
         * permet si un joueur marche sur un mur actif de lui infliger des dégâts
         */
        @Override
        public void interactWith(ICoopPlayer iCoopPlayer, boolean isCellInteraction) {
            if (active.isOn()) {
                if (iCoopPlayer.getElement() == Element.WATER) {
                    iCoopPlayer.recieveDamage(DamageType.damageType.FIRE);
                } else if (iCoopPlayer.getElement() == Element.FIRE) {
                    iCoopPlayer.recieveDamage(DamageType.damageType.WATER);
                }
            }
        }
    }
}
