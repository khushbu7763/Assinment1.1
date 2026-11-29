
package datasource;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MariaDbConnection {

    private static Connection conn = null;

    public static Connection getConnection() throws SQLException {

        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(
                    "jdbc:mariadb://localhost:3306/currency_converter",
                    "appuser",
                    "CurrencyApp2026!"
            );
        }

        return conn;
    }

    public static void terminate() throws SQLException {
        if (conn != null) {
            conn.close();
            conn = null;
        }
    }
}
