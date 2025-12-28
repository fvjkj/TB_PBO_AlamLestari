// Interface untuk standarisasi layanan sewa
public interface LayananSewa {
    // Method abstract untuk menghitung total biaya
    // Akan diimplementasikan oleh class yang menggunakan interface ini
    double hitungTotalSewa(double harga, int durasi);
}