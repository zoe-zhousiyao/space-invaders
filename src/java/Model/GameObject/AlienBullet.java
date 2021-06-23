package Model.GameObject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class AlienBullet extends Bullet{

    public AlienBullet(int posX, int posY, int width, int height) {

        super(posX, posY, 8, height);
        speed = 5f;

    }

    @Override
    public void draw(GraphicsContext ctx) {

        ctx.setFill(Color.RED);
        ctx.fillRect(position.x, position.y, position.width, position.height);

    }
}
