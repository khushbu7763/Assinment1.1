package view;

import controller.CurrencyController;
import datasource.MariaDbJpaConnection;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {

        try {
            CurrencyModel model = new CurrencyModel();

            CurrencyController controller =
                    new CurrencyController(model);

            CurrencyView view = new CurrencyView(controller);

            Scene scene = new Scene(view.createView(), 500, 500);

            scene.getStylesheets().add(
                    getClass().getResource("/style.css").toExternalForm()
            );

            stage.setTitle("Currency Converter");
            stage.setScene(scene);
            stage.setMinWidth(480);
            stage.setMinHeight(500);
            stage.show();

        } catch (Exception e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);

            alert.setTitle("Application Error");
            alert.setHeaderText("Unable to start Currency Converter");
            alert.setContentText(
                    "Please check your database connection.\n"
                            + e.getMessage()
            );

            alert.showAndWait();

            e.printStackTrace();
        }
    }

    @Override
    public void stop() {
        MariaDbJpaConnection.terminate();
    }

    public static void main(String[] args) {
        launch(args);
    }
}