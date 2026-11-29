
package controller;

import view.CurrencyModel;
import entity.Currency;
import dao.CurrencyDao;

import java.util.List;
import java.sql.SQLException;

public class CurrencyController {

    private CurrencyModel model;
    private CurrencyDao currencyDao;

    public CurrencyController(CurrencyModel model) {
        this.model = model;
        this.currencyDao = new CurrencyDao();

        try {
            for (Currency currency : currencyDao.getAllCurrencies()) {
                model.addCurrency(currency);
            }
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Unable to connect to the database.", e);
        }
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

        try {
            double fromRate = currencyDao.getExchangeRate(
                    from.getAbbreviation());

            double toRate = currencyDao.getExchangeRate(
                    to.getAbbreviation());

            double result = amount / fromRate * toRate;

            if (!Double.isFinite(result)) {
                throw new IllegalArgumentException(
                        "Amount is too large.");
            }

            return result;

        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Database connection failed. Please check MariaDB.", e);
        }
    }
}
