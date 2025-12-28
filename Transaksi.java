import java.sql.*; // Library untuk akses database (JDBC)
import java.util.ArrayList; // Library untuk Collection Framework
import java.util.Scanner; // Library untuk input dari keyboard

public class Transaksi {
    // Implementasi Collection Framework 
    // Digunakan untuk menyimpan sementara nama penyewa di sesi ini
    private static ArrayList<String> daftarPenyewaSesiIni = new ArrayList<>();

    // 1. FUNGSI CREATE (Menambah Data ke Database )
    public static void tambahSewa(Scanner scanner) {
        try {
            System.out.println("\n--- Input Transaksi Sewa Baru ---");
            System.out.print("Nama Penyewa: ");
            String nama = scanner.nextLine();
            System.out.print("Nama Alat Camping: ");
            String alat = scanner.nextLine();
            System.out.print("Harga Sewa per Hari: ");
            double harga = scanner.nextDouble();
            System.out.print("Durasi Sewa (Hari): ");
            int durasi = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer

            // Manipulasi String & Date 
            // Membuat No Faktur menggunakan prefix dan timestamp unik
            String noFaktur = "INV-" + System.currentTimeMillis();
            
            // Perhitungan Matematika 
            double total = harga * durasi;

            // Query SQL untuk memasukkan data 
            String sql = "INSERT INTO tb_sewa (no_faktur, nama_penyewa, nama_alat, harga_per_hari, durasi_sewa, total_bayar) VALUES (?, ?, ?, ?, ?, ?)";
            
            // Menggunakan Connection dan PreparedStatement sesuai Modul 
            try (Connection conn = DatabaseHelper.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setString(1, noFaktur);
                ps.setString(2, nama);
                ps.setString(3, alat);
                ps.setDouble(4, harga);
                ps.setInt(5, durasi);
                ps.setDouble(6, total);
                
                ps.executeUpdate(); // Menjalankan query insert
                System.out.println("Sukses! Data tersimpan dengan No Faktur: " + noFaktur);
                
                // Menambah data ke Collection 
                daftarPenyewaSesiIni.add(nama);
            }
        } catch (Exception e) { // Exception Handling 
            System.out.println("Gagal menyimpan data: " + e.getMessage());
        }
    }

    // 2. FUNGSI READ (Menampilkan Data dari Database )
    public static void tampilkanData() {
        // Query untuk mengambil semua data 
        String sql = "SELECT * FROM tb_sewa"; 
        
        try (Connection conn = DatabaseHelper.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) { // Menggunakan ResultSet sebagai iterator 
            
            System.out.println("\n--- DAFTAR TRANSAKSI ALAM LESTARI ---");
            while (rs.next()) { // Perulangan untuk membaca setiap baris data
                System.out.println("No Faktur : " + rs.getString("no_faktur"));
                // Manipulasi String: Mengubah nama penyewa jadi Huruf Kapital 
                System.out.println("Penyewa   : " + rs.getString("nama_penyewa").toUpperCase());
                System.out.println("Alat      : " + rs.getString("nama_alat"));
                System.out.println("Total     : Rp " + rs.getDouble("total_bayar"));
                System.out.println("-------------------------------------");
            }
        } catch (SQLException e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
        }
    }

    // 3. FUNGSI UPDATE (Mengubah Data di Database )
    public static void ubahSewa(Scanner scanner) {
        try {
            System.out.print("\nMasukkan No Faktur yang ingin diubah: ");
            String noFaktur = scanner.nextLine();
            
            System.out.print("Nama Penyewa Baru: ");
            String namaBaru = scanner.nextLine();
            System.out.print("Durasi Sewa Baru (Hari): ");
            int durasiBaru = scanner.nextInt();
            scanner.nextLine(); // Membersihkan buffer

            // Query SQL Update sesuai Modul 6
            String sql = "UPDATE tb_sewa SET nama_penyewa = ?, durasi_sewa = ?, total_bayar = (harga_per_hari * ?) WHERE no_faktur = ?";
            
            try (Connection conn = DatabaseHelper.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setString(1, namaBaru);
                ps.setInt(2, durasiBaru);
                ps.setInt(3, durasiBaru); // Untuk menghitung total_bayar baru
                ps.setString(4, noFaktur);
                
                int rowsUpdated = ps.executeUpdate(); // Menjalankan perintah update
                if (rowsUpdated > 0) {
                    System.out.println("Data Berhasil Diperbarui!");
                } else {
                    System.out.println("Faktur tidak ditemukan.");
                }
            }
        } catch (SQLException e) { // Exception Handling
            System.out.println("Gagal Update: " + e.getMessage());
        }
    }

    // 4. FUNGSI DELETE (Menghapus Data di Database )
    public static void hapusSewa(Scanner scanner) {
        try {
            System.out.print("\nMasukkan No Faktur yang akan dihapus: ");
            String noFaktur = scanner.nextLine();

            // Query SQL Delete sesuai Modul 6
            String sql = "DELETE FROM tb_sewa WHERE no_faktur = ?";
            
            try (Connection conn = DatabaseHelper.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                
                ps.setString(1, noFaktur);
                int rowsDeleted = ps.executeUpdate(); // Menjalankan perintah hapus
                
                if (rowsDeleted > 0) {
                    System.out.println("Data Berhasil Dihapus!");
                } else {
                    System.out.println("Faktur tidak ditemukan.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Gagal Menghapus: " + e.getMessage());
        }
    }

}