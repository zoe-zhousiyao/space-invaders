package Framework;

import GraphicsObject.GraphicsObject;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Game extends Application {

    private static Stage STAGE = null;
    private static Timeline tl;

    @Override
    public void start(Stage stage) throws Exception {

        stage.setTitle("Mi17 404 namenotfound");
        stage.setResizable(false);
        stage.setMaximized(false);

        STAGE = stage;

        //create GraphicsObject
        Canvas graphicsObject = new GraphicsObject();
        GraphicsContext gtx = graphicsObject.getGraphicsContext2D();

        //Animation Timer
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(30), actionEvent -> ((GraphicsObject) graphicsObject).paint(gtx))); /*3 ms per frame*/
        tl = timeline;
        timeline.setCycleCount(Timeline.INDEFINITE);

        //Show window
        Scene scene = new Scene(new StackPane(graphicsObject), Color.BLACK);
        scene.setOnKeyPressed((EventHandler<? super KeyEvent>) graphicsObject);
        stage.setScene(scene);
        stage.show();
        timeline.play();

    }

    public static void gameOver(){

        if(STAGE == null) throw new RuntimeException("Stage not implemented");
        if(tl != null) tl.stop();
        Group root = new Group();
        Scene scene = new Scene(root, GraphicsObject.WIDTH, GraphicsObject.HEIGHT, Color.BLACK);
        Text text = new Text("Game Over");
        text.setX(GraphicsObject.WIDTH / 2 - 140);
        text.setY(GraphicsObject.HEIGHT / 2);
        text.setFont(Font.font("Verdana", 50));
        text.setFill(Color.RED);
        root.getChildren().add(text);
        STAGE.setScene(scene);
        STAGE.show();

    }

    public static void main(String[] args) {

        launch(args);

    }

}
