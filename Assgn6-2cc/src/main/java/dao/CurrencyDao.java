package dao;

import datasource.MariaDbJpaConnection;
import entity.Currency;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation) {

        EntityManager em = MariaDbJpaConnection.getInstance();

        Currency currency = em.find(Currency.class, abbreviation);

        if (currency == null) {
            throw new IllegalArgumentException(
                    "Currency not found: " + abbreviation
            );
        }

        return currency.getRate();
    }

    public List<Currency> getAllCurrencies() {

        EntityManager em = MariaDbJpaConnection.getInstance();

        return em.createQuery(
                "SELECT c FROM Currency c",
                Currency.class
        ).getResultList();
    }

    public void persist(Currency currency) {

        EntityManager em = MariaDbJpaConnection.getInstance();

        try {
            em.getTransaction().begin();

            em.persist(currency);

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            em.clear();

            throw e;
        }
    }
}