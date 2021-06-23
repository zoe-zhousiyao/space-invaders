package Model.GameObject;

import Framework.Game;
import GraphicsObject.GraphicsObject;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Cannon extends GameObject {

    public Cannon(int posX, int posY, int width, int height) {
        super(posX, posY, width, height);
        lives = 3;
    }

    @Override
    public void draw(GraphicsContext ctx) {

        ctx.setFill(Color.LIME);
        ctx.fillRect(position.x, position.y, position.width, position.height);

    }

    public void shoot() {



    }

    @Override
    public void hit() {

        lives--;
        if(lives == 0) Game.gameOver();

    }
}
