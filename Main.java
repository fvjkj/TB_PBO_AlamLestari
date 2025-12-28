import java.util.Scanner; // Library untuk input 

public class Main {
    public static void main(String[] args) {
        // Inisialisasi Scanner untuk menangkap input 
        Scanner scanner = new Scanner(System.in);
        int pilihan = 0;

        // Cek koneksi ke database di awal program
        DatabaseHelper.checkConnection(); 

        // Perulangan do-while agar program terus berjalan sampai user memilih Keluar 
        do {
            try {
                System.out.println("\n====================================");
                System.out.println("   RENTAL ALAM LESTARI - ADMIN      ");
                System.out.println("====================================");
                System.out.println("1. Tambah Transaksi Sewa");
                System.out.println("2. Lihat Daftar Transaksi");
                System.out.println("3. Ubah Data Transaksi");
                System.out.println("4. Hapus Transaksi");
                System.out.println("5. Info Alat (Cek Inheritance)");
                System.out.println("0. Keluar");
                System.out.print("Pilih Menu (0-5): ");
                
                pilihan = scanner.nextInt(); 
                scanner.nextLine(); // Membersihkan buffer 

                // Percabangan switch-case untuk logika menu 
                switch (pilihan) {
                    case 1:
                        Transaksi.tambahSewa(scanner); 
                        break;
                    case 2:
                        Transaksi.tampilkanData(); 
                        break;
                    case 3:
                        Transaksi.ubahSewa(scanner); 
                        break;
                    case 4:
                        Transaksi.hapusSewa(scanner); 
                        break;
                    case 5:
                        // Menunjukkan Poin Inheritance & Constructor 
                        Tenda tendaBagus = new Tenda("Tenda Dome Eiger", 50000.0, 4);
                        System.out.println("\nInfo Alat Saat Ini:");
                        System.out.println("Alat: " + tendaBagus.getKapasitas() + "-Person Tent");
                        break;
                    case 0:
                        System.out.println("Terima kasih! Program Selesai."); 
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!"); 
                }
            } catch (Exception e) {
                // Exception Handling jika user salah input tipe data 
                System.out.println("Error: Input harus berupa angka!");
                scanner.nextLine(); // Reset scanner
            }
        } while (pilihan != 0); 

        scanner.close();
    }
}