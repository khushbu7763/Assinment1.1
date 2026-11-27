package view;

import controller.DictionaryController;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.layout.FlowPane;
import javafx.stage.Stage;

public class DictionaryView extends Application {

    private DictionaryController controller =
            new DictionaryController();

    @Override
    public void start(Stage stage) {

        Label title = new Label("Virtual Dictionary");
        title.setStyle("-fx-font-size: 24px;");

        Label instruction = new Label("Enter a word:");

        TextField wordField = new TextField();
        wordField.setPromptText("Enter a word");

        Button searchButton = new Button("Search");

        TextArea resultArea = new TextArea();
        resultArea.setEditable(false);
        resultArea.setWrapText(true);
        resultArea.setPrefWidth(350);
        resultArea.setPrefHeight(100);

        FlowPane pane = new FlowPane();

        pane.setPadding(new Insets(20));
        pane.setHgap(10);
        pane.setVgap(15);
        pane.setAlignment(Pos.CENTER);

        pane.getChildren().addAll(
                title,
                instruction,
                wordField,
                searchButton,
                resultArea
        );

        searchButton.setOnAction(event -> {
            String word = wordField.getText();
            String result = controller.search(word);
            resultArea.setText(result);
        });

        Scene scene = new Scene(pane, 400, 250);

        stage.setTitle("Virtual Dictionary");
        stage.setScene(scene);
        stage.show();
    }
}