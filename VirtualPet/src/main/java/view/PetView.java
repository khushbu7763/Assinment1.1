package view;

import controller.Controller;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class PetView extends Application {

    private Canvas canvas;
    private GraphicsContext gc;
    private Controller controller;
    private Image petImage;

    @Override
    public void start(Stage stage) {

        controller = new Controller();

        canvas = new Canvas(500, 400);
        gc = canvas.getGraphicsContext2D();

        petImage = new Image(
                getClass().getResourceAsStream("/pet.png")
        );

        canvas.setOnMouseMoved(event -> {
            controller.setTarget(
                    event.getX(),
                    event.getY()
            );
        });

        canvas.setOnMouseExited(event -> {
            controller.stopMoving();
        });

        StackPane root = new StackPane(canvas);
        Scene scene = new Scene(root, 500, 400);

        stage.setTitle("Virtual Pet");
        stage.setScene(scene);
        stage.show();

        AnimationTimer timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                controller.updatePosition();
                updateCanvas();
            }
        };

        timer.start();
    }

    public void updateCanvas() {

        gc.clearRect(
                0, 0,
                canvas.getWidth(),
                canvas.getHeight()
        );

        double x = controller.getPet().getX();
        double y = controller.getPet().getY();

        gc.drawImage(petImage, x - 25, y - 25, 50, 50);
    }
}