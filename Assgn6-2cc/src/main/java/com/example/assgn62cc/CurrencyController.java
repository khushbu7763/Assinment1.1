package com.example.assgn62cc;

import java.util.List;

public class CurrencyController {

    private CurrencyModel model;

    public CurrencyController(CurrencyModel model) {
        this.model = model;

        model.addCurrency(new Currency("USD", "US Dollar", 1.0));
        model.addCurrency(new Currency("EUR", "Euro", 0.92));
        model.addCurrency(new Currency("GBP", "British Pound", 0.79));
        model.addCurrency(new Currency("JPY", "Japanese Yen", 150.0));
        model.addCurrency(new Currency("INR", "Indian Rupee", 83.0));
    }

    public List<Currency> getCurrencies() {
        return model.getCurrencies();
    }

    public double convert(String input, Currency from, Currency to) {

        if (from == null || to == null) {
            throw new IllegalArgumentException(
                    "Please select both currencies.");
        }

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Please enter an amount.");
        }

        double amount;

        try {
            amount = Double.parseDouble(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Please enter a valid number.");
        }

        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException(
                    "Please enter a valid non-negative amount.");
        }

        double result = amount / from.getRate() * to.getRate();

        if (!Double.isFinite(result)) {
            throw new IllegalArgumentException("Amount is too large.");
        }

        return result;
    }
}