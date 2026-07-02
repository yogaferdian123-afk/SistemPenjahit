package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Koneksi {
    private static Connection mysqlconfig;
    
    public static Connection configDB() throws SQLException {
        try {
            // Memanggil database db_penjahit
            String url = "jdbc:mysql://localhost:3306/db_penjahit"; 
            String user = "root"; // username default XAMPP
            String pass = ""; // password default XAMPP (kosong)
            
            DriverManager.registerDriver(new com.mysql.jdbc.Driver());
            mysqlconfig = DriverManager.getConnection(url, user, pass);
            
        } catch (Exception e) {
            System.err.println("Koneksi gagal: " + e.getMessage());
            JOptionPane.showMessageDialog(null, "Koneksi Database Gagal! Pastikan XAMPP menyala.\nError: " + e.getMessage());
        }
        return mysqlconfig;
    }
}