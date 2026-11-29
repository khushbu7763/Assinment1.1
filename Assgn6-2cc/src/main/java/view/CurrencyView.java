
package view;

import controller.CurrencyController;
import entity.Currency;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.Locale;

public class CurrencyView {

    private CurrencyController controller;

    private TextField amountField;
    private TextField resultField;

    private ChoiceBox<Currency> fromCurrency;
    private ChoiceBox<Currency> toCurrency;

    private Label errorLabel;

    public CurrencyView(CurrencyController controller) {
        this.controller = controller;
    }

    public Parent createView() {

        Label title = new Label("Currency Converter");
        title.getStyleClass().add("title");

        Label instructions = new Label(
                "Enter an amount, select the currencies "
                        + "and click Convert.");
        instructions.setWrapText(true);

        // Amount input
        Label amountLabel = new Label("Amount to convert");

        amountField = new TextField();
        amountField.setPromptText("Enter amount");

        // Allow only numeric input
        amountField.setTextFormatter(new TextFormatter<String>(
                change -> {
                    if (change.getControlNewText()
                            .matches("\\d*(\\.\\d*)?")) {
                        return change;
                    }
                    return null;
                }
        ));

        // Source currency
        Label fromLabel = new Label("From currency");

        fromCurrency = new ChoiceBox<>();
        fromCurrency.getItems().addAll(controller.getCurrencies());
        fromCurrency.getSelectionModel().selectFirst();
        fromCurrency.setMaxWidth(Double.MAX_VALUE);

        VBox fromBox = new VBox(5, fromLabel, fromCurrency);

        // Target currency
        Label toLabel = new Label("To currency");

        toCurrency = new ChoiceBox<>();
        toCurrency.getItems().addAll(controller.getCurrencies());
        toCurrency.getSelectionModel().select(1);
        toCurrency.setMaxWidth(Double.MAX_VALUE);

        VBox toBox = new VBox(5, toLabel, toCurrency);

        // Horizontal layout for currency selection
        HBox currencyBox = new HBox(15, fromBox, toBox);

        HBox.setHgrow(fromBox, Priority.ALWAYS);
        HBox.setHgrow(toBox, Priority.ALWAYS);

        // Convert button
        Button convertButton = new Button("Convert");
        convertButton.setMaxWidth(Double.MAX_VALUE);

        // Result field
        Label resultLabel = new Label("Converted amount");

        resultField = new TextField();
        resultField.setEditable(false);
        resultField.setPromptText("Result");

        // Error message
        errorLabel = new Label();
        errorLabel.getStyleClass().add("error");
        errorLabel.setWrapText(true);

        // Button event handling
        convertButton.setOnAction(event -> convertCurrency());

        // Main vertical layout
        VBox layout = new VBox(12);

        layout.setPadding(new Insets(25));
        layout.setAlignment(Pos.TOP_LEFT);

        layout.getChildren().addAll(
                title,
                instructions,
                amountLabel,
                amountField,
                currencyBox,
                convertButton,
                resultLabel,
                resultField,
                errorLabel
        );

        return layout;
    }

    private void convertCurrency() {

        try {
            double result = controller.convert(
                    amountField.getText(),
                    fromCurrency.getValue(),
                    toCurrency.getValue()
            );

            resultField.setText(
                    String.format(Locale.US, "%.2f", result)
            );

            errorLabel.setText("");

        } catch (IllegalArgumentException e) {

            resultField.clear();
            errorLabel.setText(e.getMessage());

        } catch (IllegalStateException e) {

            resultField.clear();
            errorLabel.setText(e.getMessage());

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Database Error");
            alert.setHeaderText("Database connection failed");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }
}
