// Super Class atau induk dari semua alat camping 
public class AlatCamping {
    // Atribut umum
    protected String namaAlat;
    protected double hargaPerHari;

    // Constructor untuk inisialisasi objek
    public AlatCamping(String namaAlat, double hargaPerHari) {
        this.namaAlat = namaAlat;
        this.hargaPerHari = hargaPerHari;
    }
}