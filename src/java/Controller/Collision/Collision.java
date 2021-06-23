package Controller.Collision;

import Model.GameObject.Alien;
import Model.GameObject.AlienBullet;
import Model.GameObject.GameObject;

public class Collision {

    private GameObject gm1, gm2;

    public Collision(GameObject gm1, GameObject gm2) {
        this.gm1 = gm1;
        this.gm2 = gm2;
    }

    public boolean detectCollision() {

        return  gm1.getPosition().x < gm2.getPosition().x + gm2.getPosition().width &&
                gm1.getPosition().x + gm1.getPosition().width > gm2.getPosition().x &&
                gm1.getPosition().y < gm2.getPosition().y + gm2.getPosition().height &&
                gm1.getPosition().y + gm1.getPosition().height > gm2.getPosition().y;

    }


    public GameObject evaluate() {

        if(gm1 instanceof Alien || !(gm1 instanceof AlienBullet)){
            return gm1;
        }else {
            return gm2;
        }



    }

}
