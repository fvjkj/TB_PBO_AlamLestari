// Sub Class yang mewarisi AlatCamping dan mengimplementasikan LayananSewa
public class Tenda extends AlatCamping implements LayananSewa {
    // Variabel private agar aman (Encapsulation)
    private int kapasitas; 

    // Constructor untuk mengisi data saat objek dibuat
    public Tenda(String namaAlat, double hargaPerHari, int kapasitas) {
        // Memanggil constructor dari bapaknya (Super Class)
        super(namaAlat, hargaPerHari);
        this.kapasitas = kapasitas;
    }

    // Method Getter: Inilah "kunci" untuk mengambil nilai kapasitas
    // Sekaligus untuk menghilangkan garis kuning (Warning: unused field)
    public int getKapasitas() {
        return this.kapasitas;
    }

    // Menjalankan tugas dari interface LayananSewa
    @Override
    public double hitungTotalSewa(double harga, int durasi) {
        return harga * durasi; // Rumus matematika sederhana
    }
}