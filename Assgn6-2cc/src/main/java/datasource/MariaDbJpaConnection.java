package datasource;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.Map;

public class MariaDbJpaConnection {

    private static EntityManagerFactory emf = null;
    private static EntityManager em = null;

    public static EntityManager getInstance() {

        if (em == null || !em.isOpen()) {

            if (emf == null || !emf.isOpen()) {

                String password = System.getenv("DB_PASSWORD");

                if (password == null || password.isBlank()) {
                    throw new IllegalStateException(
                            "DB_PASSWORD is not configured."
                    );
                }

                emf = Persistence.createEntityManagerFactory(
                        "CurrencyMariaDbUnit",
                        Map.of(
                                "jakarta.persistence.jdbc.password",
                                password
                        )
                );
            }

            em = emf.createEntityManager();
        }

        return em;
    }

    public static void terminate() {

        if (em != null && em.isOpen()) {
            em.close();
        }

        if (emf != null && emf.isOpen()) {
            emf.close();
        }

        em = null;
        emf = null;
    }
}