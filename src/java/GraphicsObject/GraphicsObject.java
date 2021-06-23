package GraphicsObject;

import Model.GameBoard.GameBoard;
import Model.GameObject.GameObject;
import javafx.event.EventHandler;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class GraphicsObject extends Canvas implements EventHandler<KeyEvent> {

    public static final int WIDTH = 800;
    public static final int HEIGHT = 800;
    public static final int GROUND_HEIGHT = HEIGHT - 50;

    private GameBoard gameBoard;

    public GraphicsObject() {

        super(WIDTH, HEIGHT);
        this.gameBoard = new GameBoard();

    }

    public void paint(GraphicsContext ctx) {

        gameBoard.update();

        ctx.setFill(Color.BLACK);
        ctx.clearRect(0, 0, WIDTH, HEIGHT);

        ctx.setLineWidth(4);
        ctx.setStroke(Color.LIME);
        ctx.moveTo(0, GROUND_HEIGHT);
        ctx.lineTo(WIDTH, GROUND_HEIGHT);
        ctx.stroke();


        for(GameObject gameObject : gameBoard.gameObjects){

            gameObject.draw(ctx);

        }

    }

    @Override
    public void handle(KeyEvent keyEvent) {

        if(keyEvent.getCode() == KeyCode.LEFT || keyEvent.getCode() == KeyCode.A) gameBoard.player.moveLeft();
        if(keyEvent.getCode() == KeyCode.RIGHT || keyEvent.getCode() == KeyCode.D) gameBoard.player.moveRight();
        if(keyEvent.getCode() == KeyCode.SPACE ||keyEvent.getCode() == KeyCode.ENTER) gameBoard.shoot();

    }

}
