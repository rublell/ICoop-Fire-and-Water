package icoop.area;

import icoop.area.maps.Arena;
import icoop.handler.DialogHandler;
import ch.epfl.cs107.play.areagame.area.Area;
import ch.epfl.cs107.play.engine.actor.Dialog;
import ch.epfl.cs107.play.io.FileSystem;
import ch.epfl.cs107.play.math.DiscreteCoordinates;
import ch.epfl.cs107.play.math.Vector;
import ch.epfl.cs107.play.window.Window;

import java.util.List;

public abstract class ICoopArea extends Area {
    public final static float DEFAULT_SCALE_FACTOR = 13.f;
    private float cameraScaleFactor = DEFAULT_SCALE_FACTOR;
    private final DialogHandler dialogHandler;

    /**
     * la construction d'une Area prend en entrée un DialogHandler qui va s'occuper de l'affichage des dialogues propres à chaque aire
     */
    public ICoopArea(DialogHandler dialog){
        this.dialogHandler = dialog;
    }

    protected abstract void createArea() ;

    public abstract List<DiscreteCoordinates> getPlayerSpawnPosition();

    @Override
    public boolean begin(Window window, FileSystem fileSystem) {
        if (super.begin(window, fileSystem)) {
            if (this instanceof Arena){
                setBehavior(new icoop.area.ArenaBehavior(window, getTitle()));
                createArea();
                return true;
            }
            setBehavior(new ICoopBehavior(window, getTitle()));
            createArea();
            return true;
        }
        return false;
    }

    @Override
    public boolean isViewCentered (){
        return true;
    }

    /**
     * Dans l'aire, on définit le cameraScaleFactor en fonction de la position des deux joueurs et donc de la distance qui les sépare
     */
    public float setCameraScaleFactor(Vector position1, Vector position2){
        cameraScaleFactor = max(DEFAULT_SCALE_FACTOR, DEFAULT_SCALE_FACTOR * 0.75f + distance(position1, position2) / 2);
        return cameraScaleFactor;
    }

    public float max (double a, double b){
        return (float) Math.max(a, b);
    }

    /**
     * permet de retourner la distance entre deux joueurs pour régler le scaleFactor
     */

    public float distance(Vector position1, Vector position2){
        return position1.sub(position2).getLength();
    }

    @Override
    public final float getCameraScaleFactor() {
        return cameraScaleFactor;

    }

    public final void setCameraScaleFactor(float cameraScaleFactor){
        this.cameraScaleFactor=cameraScaleFactor;
    }

    /**
     * permet d'afficher le dialogue lorsque l'orbe est collecté
     */

    public void publishOrb(Dialog dialog){
        dialogHandler.publish(dialog);
    }

    /**
     * permet d'afficher le dialogue lorsque l'on entre dans la porte du manoir
     */
    public void publishWin(Dialog dialog){
        dialogHandler.publish(dialog);
    }

    public void publishManoir(Dialog dialog){
        dialogHandler.publish(dialog);
    }
}

