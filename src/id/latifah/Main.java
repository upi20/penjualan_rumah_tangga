package id.latifah;

import id.latifah.config.DatabaseConfig;
import id.latifah.view.LoginForm;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Program: Penjualan Alat Rumah Tangga
 * Nama   : Ai Latipah
 * NPM    : 2113251034
 * Matkul : Praktikum Pemrograman Berorientasi Objek
 *
 * @author Ai Latipah
 */
public class Main {

    public static void main(String[] args) {
        // Modern Look & Feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignored) {
        }

        SwingUtilities.invokeLater(() -> {
            new LoginForm();
        });

        // Graceful shutdown — tutup koneksi DB
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            DatabaseConfig.closeConnection();
        }));
    }
}
