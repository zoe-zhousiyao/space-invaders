package Model.GameObject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Defense extends GameObject{

    public Defense(int posX, int posY, int width, int height) {
        super(posX, posY, width, height);
        lives = 5;
    }

    @Override
    public void draw(GraphicsContext ctx) {

        ctx.setFill(Color.LIME);
        ctx.fillRect(position.x, position.y, position.width, position.height);

    }

    @Override
    public void hit() {

        lives--;
        if(lives == 0) disappear();

    }
}
