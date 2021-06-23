package Model.GameObject;

public abstract class Bullet extends GameObject{

    public float getSpeed() {
        return speed;
    }

    protected float speed;

    public Bullet(int posX, int posY, int width, int height) {
        super(posX, posY, width, height);
    }
}
