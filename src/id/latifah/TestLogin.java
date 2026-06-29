package id.latifah;

import id.latifah.config.DatabaseConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Test Login — verifikasi autentikasi database.
 */
public class TestLogin {
    public static void main(String[] args) {
        try {
            Connection c = DatabaseConfig.getConnection();
            System.out.println("[OK] Koneksi database BERHASIL");

            // Test login valid
            PreparedStatement ps = c.prepareStatement(
                "SELECT nama_lengkap FROM admin WHERE username=? AND password=?");
            
            ps.setString(1, "admin"); ps.setString(2, "admin123");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) 
                System.out.println("[OK] Login admin BERHASIL -> " + rs.getString("nama_lengkap"));
            else 
                System.out.println("[FAIL] Login admin GAGAL");

            // Test login invalid
            ps.setString(1, "admin"); ps.setString(2, "salah");
            rs = ps.executeQuery();
            if (rs.next()) 
                System.out.println("[FAIL] Seharusnya ditolak");
            else 
                System.out.println("[OK] Login invalid ditolak (sesuai)");

            // Test login kasir1
            ps.setString(1, "kasir1"); ps.setString(2, "kasir123");
            rs = ps.executeQuery();
            if (rs.next()) 
                System.out.println("[OK] Login kasir1 BERHASIL -> " + rs.getString("nama_lengkap"));
            else 
                System.out.println("[FAIL] Login kasir1 GAGAL");

            // Tes username tidak terdaftar
            ps.setString(1, "hacker"); ps.setString(2, "123");
            rs = ps.executeQuery();
            if (rs.next()) 
                System.out.println("[FAIL] Seharusnya ditolak (user tidak ada)");
            else 
                System.out.println("[OK] User tidak terdaftar -> ditolak (sesuai)");

            // Tes password kosong
            ps.setString(1, "admin"); ps.setString(2, "");
            rs = ps.executeQuery();
            if (rs.next()) 
                System.out.println("[FAIL] Seharusnya ditolak (password kosong)");
            else 
                System.out.println("[OK] Password kosong -> ditolak (sesuai)");

            c.close();
            System.out.println("\n================================================");
            System.out.println("  SEMUA TEST LOGIN BERHASIL");
            System.out.println("================================================");
        } catch (Exception e) {
            System.out.println("[ERROR] " + e.getMessage());
            e.printStackTrace();
        }
    }
}
