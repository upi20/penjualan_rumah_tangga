package id.latifah.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Konfigurasi koneksi database penjualan_rumah_tangga
 *
 * @author Ai Latipah (2113251034)
 */
public class DatabaseConfig {

    private static final String URL      = "jdbc:mariadb://localhost:3306/penjualan_rumah_tangga";
    private static final String USER     = "upi";
    private static final String PASSWORD = "12345678";

    private static Connection connection;

    /**
     * Membuka koneksi ke database.
     * @return Connection object
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.mariadb.jdbc.Driver");
            } catch (ClassNotFoundException e) {
                throw new SQLException("MariaDB Driver tidak ditemukan.", e);
            }
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        }
        return connection;
    }

    /**
     * Menutup koneksi database.
     */
    public static void closeConnection() {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ignored) {
            }
        }
    }
}
