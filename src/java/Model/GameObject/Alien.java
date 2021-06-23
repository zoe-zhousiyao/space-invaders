package Model.GameObject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class Alien extends GameObject {

    private static final int width = 50, height = 50;

    private Image sprite;

    public Alien(int posX, int posY) {
        super(posX, posY, width, height);
        try {
            sprite = new Image(new FileInputStream("res/invader.png"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void shoot() { }

    @Override
    public void hit() {

        disappear();

    }

    @Override
    public void draw(GraphicsContext ctx) {

        ctx.drawImage(sprite, position.x, position.y, width, height);

    }
}
