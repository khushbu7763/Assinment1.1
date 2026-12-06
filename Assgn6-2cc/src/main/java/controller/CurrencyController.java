package controller;

import view.CurrencyModel;
import entity.Currency;
import entity.Transaction;
import dao.CurrencyDao;
import dao.TransactionDao;
import jakarta.persistence.PersistenceException;

import java.util.List;

public class CurrencyController {

    private CurrencyModel model;
    private CurrencyDao currencyDao;
    private TransactionDao transactionDao;

    public CurrencyController(CurrencyModel model) {
        this.model = model;
        this.currencyDao = new CurrencyDao();
        this.transactionDao = new TransactionDao();

        loadCurrencies();
    }

    public void loadCurrencies() {
        try {
            List<Currency> currencies = currencyDao.getAllCurrencies();

            model.getCurrencies().clear();

            for (Currency currency : currencies) {
                model.addCurrency(currency);
            }

        } catch (PersistenceException e) {
            e.printStackTrace();

            throw new IllegalStateException(
                    "Unable to connect to the database.", e);
        }
    }

    public List<Currency> getCurrencies() {
        return model.getCurrencies();
    }

    public void addCurrency(String abbreviation,
                            String name,
                            double rate) {

        if (abbreviation == null || abbreviation.isBlank()
                || name == null || name.isBlank()) {

            throw new IllegalArgumentException(
                    "Please fill in all fields.");
        }

        if (!Double.isFinite(rate) || rate <= 0) {
            throw new IllegalArgumentException(
                    "Exchange rate must be a positive number.");
        }

        Currency currency = new Currency(
                abbreviation.trim().toUpperCase(java.util.Locale.ROOT),
                name.trim(),
                rate
        );

        try {
            currencyDao.persist(currency);

        } catch (PersistenceException e) {

            e.printStackTrace();

            throw new IllegalStateException(
                    "Unable to save currency to the database.", e);
        }

        loadCurrencies();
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

            // Create currency exchange transaction
            Transaction transaction = new Transaction(
                    from,
                    to,
                    amount,
                    result
            );

            // Save transaction to database
            transactionDao.persist(transaction);

            return result;

        } catch (PersistenceException e) {

            e.printStackTrace();

            throw new IllegalStateException(
                    "Unable to complete the conversion. Please check MariaDB.", e);
        }
    }
}