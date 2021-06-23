package Controller.GameController;

import GraphicsObject.GraphicsObject;
import Model.GameBoard.GameBoard;
import Model.GameObject.Cannon;
import Model.GameObject.CannonBullet;

public class Player {

    private final int width = 60, height = 40;
    private final int bulletHeight = 40;
    private final int PLAYER_SPEED = 4;

    private Cannon cannon;

    private GameBoard gb;

    public Player(Cannon c, GameBoard gb) {

        cannon = c;
        this.gb = gb;

    }

    public void moveLeft(){
        if(cannon.getPosition().x > 0){
            cannon.move(-PLAYER_SPEED, 0);
        }
    }

    public void moveRight(){
        if(cannon.getPosition().x + width < GraphicsObject.WIDTH){
            cannon.move(PLAYER_SPEED, 0);
        }
    }

    public void shoot(){

        gb.gameObjects.add(new CannonBullet((int) cannon.getPosition().x + (width / 2), (int) cannon.getPosition().y, 1, bulletHeight));

    }


}
