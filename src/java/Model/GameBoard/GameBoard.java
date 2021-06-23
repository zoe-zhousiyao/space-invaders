package Model.GameBoard;

import Controller.Collision.Collision;
import Controller.GameController.Player;
import Framework.Game;
import GraphicsObject.GraphicsObject;
import Model.GameObject.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameBoard {

    private final int ALIEN_SPACING = 50;
    private final int startX = (GraphicsObject.WIDTH - 10 * ALIEN_SPACING) / 2, startY = 40;

    private float group_x = GraphicsObject.WIDTH / 2, group_y = startY + 6 * ALIEN_SPACING;
    private float HORIZONTAL_SPEED = 0.6f;
    private final float VERTICAL_SPEED = 20;

    private final Random random = new Random();
    private int alienCountdown = random.nextInt(30 * 5);

    //TODO: Make gameObjects private once finished
    public List<GameObject> gameObjects;
    public Player player;

    public GameBoard() {

        gameObjects = new ArrayList<GameObject>();

        //Create Aliens
        for(int i = 0; i < 5; i++){
            for (int j = 0; j < 10; j++) {

                gameObjects.add(new Alien(startX + j * ALIEN_SPACING, startY + i * ALIEN_SPACING));

            }
        }

        Cannon c = new Cannon(GraphicsObject.WIDTH / 2 - 30,GraphicsObject.GROUND_HEIGHT - 40, 50, 40);
        gameObjects.add(c);
        player = new Player(c, this);

        for(int i = 0; i < 4; i++){

            gameObjects.add(new Defense( (GraphicsObject.WIDTH / 8 - 30) + GraphicsObject.WIDTH / 4 * i, GraphicsObject.GROUND_HEIGHT - 170, 60, 85));

        }


    }

    public void startGame() { }
    public void stopGame() { }

    public void looseGame() {
        Game.gameOver();
    }
    public void winGame() { }

    public void playMusic() { }
    public void stopMusic() { }

    public void shoot(){

        player.shoot();

    }

    public void update() {

        alienCountdown--;

        //check if aliens reached ground
//        if(group_y >= GraphicsObject.GROUND_HEIGHT - 170) looseGame();

        float vertical_speed = 0;

        //Move aliens
        if(group_x + ((10 * ALIEN_SPACING) / 2) >= GraphicsObject.WIDTH ||
           group_x - ((10 * ALIEN_SPACING) / 2) <= 0){

            vertical_speed = VERTICAL_SPEED;
            HORIZONTAL_SPEED *= -1.1;


        }

        //set alienGroup position
        group_x += HORIZONTAL_SPEED;
        group_y += vertical_speed;

        //list of objects to remove
        List<GameObject> removedObjects = new ArrayList<>();
        List<GameObject> addedObjects = new ArrayList<>();

        int i = 0;

        //game logic
        for(GameObject gameObject : gameObjects){

            if(!gameObject.isVisible()) {
                removedObjects.add(gameObject);
                continue;
            }

            //move aliens
            if(gameObject instanceof Alien) {

                gameObject.move(HORIZONTAL_SPEED, vertical_speed);

                //Alien shoot
                if(alienCountdown == 0 && i + random.nextInt(70) > 70){
                        addedObjects.add(new AlienBullet((int) gameObject.getPosition().x,(int) gameObject.getPosition().y, 10, 40));
                        alienCountdown = 30 * 4 + random.nextInt(30 * 5);
                }else{
                    i++;
                }

                if(gameObject.getPosition().y >= GraphicsObject.GROUND_HEIGHT - 220) looseGame();

            }

            //move player bullets
            if(gameObject instanceof CannonBullet) {

                for(GameObject collider : gameObjects){

                    if(collider == gameObject || !(collider instanceof Alien) ) continue;
                    Collision collision = new Collision(collider, gameObject);
                    if(collision.detectCollision()){
                        collision.evaluate().hit();
                        removedObjects.add(collider);
                        gameObject.disappear();
                        removedObjects.add(gameObject);
                        break;
                    }

                }

                gameObject.move(0, - ((CannonBullet) gameObject).getSpeed());
                if(gameObject.getPosition().y < 0) {
                    gameObject.disappear();
                }
            }

            //move alien bullets
            if(gameObject instanceof AlienBullet) {

                for(GameObject collider : gameObjects){

                    if(collider == gameObject || (collider instanceof Alien || collider instanceof AlienBullet) ) continue;
                    Collision collision = new Collision(collider, gameObject);
                    if(collision.detectCollision()){
                        collision.evaluate().hit();
                        if(!collider.isVisible()) removedObjects.add(collider);
                        gameObject.disappear();
                        removedObjects.add(gameObject);
                        break;
                    }

                }

                gameObject.move(0, + ((AlienBullet) gameObject).getSpeed());
                if(gameObject.getPosition().y + gameObject.getPosition().height >= GraphicsObject.GROUND_HEIGHT) {
                    gameObject.disappear();
                }
            }
        }

        gameObjects.removeAll(removedObjects);
        gameObjects.addAll(addedObjects);

    }
}
