package icoop.actor;

import icoop.handler.ICoopInteractionVisitor;
import ch.epfl.cs107.play.areagame.actor.Interactable;
import ch.epfl.cs107.play.areagame.actor.Interactor;
import ch.epfl.cs107.play.areagame.actor.MovableAreaEntity;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.areagame.handler.AreaInteractionVisitor;
import ch.epfl.cs107.play.engine.actor.Animation;
import ch.epfl.cs107.play.engine.actor.OrientedAnimation;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Orientation;
import ch.epfl.cs107.play.window.Canvas;

import java.util.Collections;
import java.util.List;

public class Foe extends MovableAreaEntity implements ElementalEntity,Interactable, Interactor {

    private Health healthPoints;
    private Element element;
    private OrientedAnimation animation;
    private Animation animationDead;
    private final int ANIMATION_DURATION=12;
    protected boolean isDead;
    private boolean isImmun;
    private int lifeTime =10;

    /**
     * un Foe est une MovableAreaEntity
     * il a donc une aire, une orientation et une position
     * tout Foe a une animation lorsqu'il meurt
     */

    public Foe(Area area, Orientation orientation, DiscreteCoordinates position ) {
        super(area, orientation, position);
        animationDead = new Animation("icoop/vanish", 7, 1, 1, this, 16, 16, 4, false);

        this.isDead = false;

    }

    /**
     * le update regarde si la vie est nulle
     * lorsque la vie est nulle l'animation de décès se lance
     * lorsqu'il reçoit des dégâts il devient immunisé pendant un certain temps, puis il redevient vulnérable
     * @param deltaTime elapsed time since last update, in seconds, non-negative
     */
    @Override
    public void update(float deltaTime){
        if (healthPoints.isOff()){
            die();
            animationDead.update(ANIMATION_DURATION);
                }
        if (isImmun){
            lifeTime -=1;
            if (lifeTime <=0){
                isImmun =false;
                animation.update(ANIMATION_DURATION);
            }
        }
        super.update(deltaTime);

    }

    /**
     * définit l'acteur comme mort, ce qui lance l'animation de mort
     * lorsque l'animation est finie alors on désenregistre l'acteur
     */
    public void die() {
        if(animationDead.isCompleted()) {
            getOwnerArea().unregisterActor(this);
            this.isDead = true;
        }
    }

    /**
     * permet de changer l'animation courante des ennemis
     * notamment lorsqu'ils passent en mode protection par exemple
     */
    public void setAnimation(OrientedAnimation animation) {
        this.animation = animation;
    }

    /**
     * permet de définir la barre de vie qui est reliée aux ennemis
     */
    public void setBarreDeVie(Health barreDeVie) {
        this.healthPoints = barreDeVie;
    }

    @Override
    public List<DiscreteCoordinates> getCurrentCells() {
        return Collections.singletonList(getCurrentMainCellCoordinates());
    }

    @Override
    public List<DiscreteCoordinates> getFieldOfViewCells() {
        return getCurrentCells();
    }

    @Override
    public boolean wantsCellInteraction() {
        return true;
    }

    @Override
    public boolean wantsViewInteraction() {
        return true;
    }

    @Override
    public void interactWith(Interactable other, boolean isCellInteraction) {
        if (other instanceof ICoopPlayer player) {
            player.recieveDamage(DamageType.damageType.PHYSIQUE);
        }
    }

    @Override
    public boolean takeCellSpace() {
        return !isDead;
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

    @Override
    public void onLeaving(List<DiscreteCoordinates> coordinates) {

    }

    @Override
    public void onEntering(List<DiscreteCoordinates> coordinates) {

    }

    @Override
    public Element getElement() {
        return element;
    }

    /**
     * on fait appel à cette méthode lorsque les ennemis reçoivent des dégâts
     * on vérifie alors si l'ennemi est vulnérable ou non à l'élément
     * puis on enlève de la vie du nombre de dégâts indiqué
     */
    public void damage (int degats, Element element, DamageType.damageType damageType){
        if(this.getElement() != element && !isImmun){
            healthPoints.decrease(degats);
            isImmun =true;
        }
    }

    /**
     * Elle affiche différentes animations et informations en fonction de l'état de l'entité (vivante ou morte).
     * Si l'entité est morte, on affiche l'animation de mort
     * Sinon, si l'entité est vivante et a une animation en cours, on la dessine
     * @param canvas target, not null
     */
    @Override
    public void draw(Canvas canvas) {
        if (isDead){
            animationDead.draw(canvas);
        }else if(animation!=null ){
            animation.draw(canvas);
            healthPoints.draw(canvas);
        }
    }
}
