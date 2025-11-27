package Space.Model.GameObject;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class GameObject {

	protected Dimension position = new Dimension(0, 0, 10, 10);
	protected boolean isVisible = false;

	protected int lives;

	public void hit() {
		System.out.println("HIT");
	}

	public Dimension getPosition() {
		return position;
	}

	public void disappear() {

		isVisible = false;

	}

	public void move(float x, float y) {
		position.x += x;
		position.y += y;
	}

	public GameObject(int posX, int posY, int width, int height) {

		this.position.x = posX;
		this.position.y = posY;
		this.position.width = width;
		this.position.height = height;
		isVisible = true;

	}

	public boolean isVisible() {
		return isVisible;
	}

	public void draw(GraphicsContext ctx) {

		ctx.setFill(Color.RED);
		ctx.fillRect(position.x, position.y, position.width, position.height);

	}


	public int getLives() {
		return lives;
	}

	public void setLives(int lives) {
		this.lives = lives;
	}
}
