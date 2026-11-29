
package dao;

import datasource.MariaDbConnection;
import entity.Currency;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CurrencyDao {

    public double getExchangeRate(String abbreviation)
            throws SQLException {

        Connection conn = MariaDbConnection.getConnection();

        String sql = "SELECT exchange_rate FROM currency WHERE abbreviation = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, abbreviation);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return rs.getDouble("exchange_rate");
                }
            }
        }

        throw new SQLException("Currency not found: " + abbreviation);
    }

    public List<Currency> getAllCurrencies() throws SQLException {

        List<Currency> currencies = new ArrayList<>();

        Connection conn = MariaDbConnection.getConnection();

        String sql = "SELECT abbreviation, name, exchange_rate FROM currency";

        try (PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Currency currency = new Currency(
                        rs.getString("abbreviation"),
                        rs.getString("name"),
                        rs.getDouble("exchange_rate")
                );

                currencies.add(currency);
            }
        }

        return currencies;
    }
}
