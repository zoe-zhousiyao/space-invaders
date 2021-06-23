package Model;

import Model.GameObject.Dimension;
import Model.GameObject.GameObject;

public class ExactPosition implements Position{


    @Override
    public Dimension getPosition(GameObject g) {

        return g.getPosition();

    }

}
