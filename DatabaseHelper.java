import java.sql.*; // Mengambil library SQL untuk JDBC

public class DatabaseHelper {
    // Alamat database (URL), user, dan password default MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/db_alam_lestari";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Method untuk memanggil koneksi ke database 
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD); 
    }

    // Method tambahan untuk mengecek apakah koneksi berhasil atau tidak 
    public static void checkConnection() {
        try (Connection conn = getConnection()) { 
            System.out.println("Koneksi ke Database Alam Lestari Berhasil!"); 
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage()); 
        }
    }
}