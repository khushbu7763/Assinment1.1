package view;

import controller.CurrencyController;
import entity.Currency;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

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

        if (toCurrency.getItems().size() > 1) {
            toCurrency.getSelectionModel().select(1);
        } else {
            toCurrency.getSelectionModel().selectFirst();
        }

        toCurrency.setMaxWidth(Double.MAX_VALUE);

        VBox toBox = new VBox(5, toLabel, toCurrency);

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

        // Add Currency button
        Button addCurrencyButton = new Button("Add Currency");
        addCurrencyButton.setMaxWidth(Double.MAX_VALUE);

        // Button event handling
        convertButton.setOnAction(event -> convertCurrency());

        addCurrencyButton.setOnAction(
                event -> openAddCurrencyWindow()
        );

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
                addCurrencyButton,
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

    private void openAddCurrencyWindow() {

        Stage addStage = new Stage();

        addStage.setTitle("Add New Currency");
        addStage.initOwner(amountField.getScene().getWindow());
        addStage.initModality(Modality.WINDOW_MODAL);

        Label title = new Label("Add New Currency");
        title.getStyleClass().add("title");

        Label abbreviationLabel = new Label("Abbreviation");

        TextField abbreviationField = new TextField();
        abbreviationField.setPromptText("e.g. GBP");

        Label nameLabel = new Label("Currency Name");

        TextField nameField = new TextField();
        nameField.setPromptText("e.g. British Pound");

        Label rateLabel = new Label("Exchange Rate");

        TextField rateField = new TextField();
        rateField.setPromptText("e.g. 0.85");

        Label addErrorLabel = new Label();
        addErrorLabel.getStyleClass().add("error");
        addErrorLabel.setWrapText(true);

        Button saveButton = new Button("Save Currency");
        saveButton.setMaxWidth(Double.MAX_VALUE);

        Button cancelButton = new Button("Cancel");
        cancelButton.setMaxWidth(Double.MAX_VALUE);

        saveButton.setOnAction(event -> {

            try {
                double rate = Double.parseDouble(
                        rateField.getText().trim()
                );

                controller.addCurrency(
                        abbreviationField.getText(),
                        nameField.getText(),
                        rate
                );

                addStage.close();

            } catch (NumberFormatException e) {

                addErrorLabel.setText(
                        "Please enter a valid exchange rate."
                );

            } catch (IllegalArgumentException |
                     IllegalStateException e) {

                addErrorLabel.setText(e.getMessage());
            }
        });

        cancelButton.setOnAction(event -> addStage.close());

        VBox addLayout = new VBox(12);

        addLayout.setPadding(new Insets(25));
        addLayout.setAlignment(Pos.TOP_LEFT);

        addLayout.getChildren().addAll(
                title,
                abbreviationLabel,
                abbreviationField,
                nameLabel,
                nameField,
                rateLabel,
                rateField,
                saveButton,
                cancelButton,
                addErrorLabel
        );

        Scene addScene = new Scene(addLayout, 420, 470);

        addScene.getStylesheets().add(
                getClass().getResource("/style.css").toExternalForm()
        );

        addStage.setScene(addScene);
        addStage.setResizable(false);

        // Wait until the add currency window closes
        addStage.showAndWait();

        // Refresh currencies after closing the window
        try {
            controller.loadCurrencies();
            refreshCurrencies();
            errorLabel.setText("");

        } catch (IllegalStateException e) {
            errorLabel.setText(e.getMessage());
        }
    }

    private void refreshCurrencies() {

        Currency previousFrom = fromCurrency.getValue();
        Currency previousTo = toCurrency.getValue();

        fromCurrency.getItems().setAll(controller.getCurrencies());
        toCurrency.getItems().setAll(controller.getCurrencies());

        fromCurrency.getSelectionModel().selectFirst();

        if (toCurrency.getItems().size() > 1) {
            toCurrency.getSelectionModel().select(1);
        } else {
            toCurrency.getSelectionModel().selectFirst();
        }

        if (previousFrom != null) {
            for (Currency currency : fromCurrency.getItems()) {
                if (currency.getAbbreviation().equals(
                        previousFrom.getAbbreviation())) {

                    fromCurrency.setValue(currency);
                    break;
                }
            }
        }

        if (previousTo != null) {
            for (Currency currency : toCurrency.getItems()) {
                if (currency.getAbbreviation().equals(
                        previousTo.getAbbreviation())) {

                    toCurrency.setValue(currency);
                    break;
                }
            }
        }
    }
}