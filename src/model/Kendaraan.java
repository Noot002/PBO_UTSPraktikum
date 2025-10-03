package model;

// Kelas abstrak (superclass) untuk mendefinisikan properti umum kendaraan.
// Kendaraan tidak bisa di-instantiate langsung, hanya turunannya (Mobil, Motor).
public abstract class Kendaraan {
    // Atribut private: Penerapan Encapsulation
    private String noPlat;
    private String merk;
    private int tahun;
    private double hargaSewaPerHari;

    // Konstruktor untuk inisialisasi objek Kendaraan
    public Kendaraan(String noPlat, String merk, int tahun, double hargaSewaPerHari) {
        // Tipe Data dan Parameter
        this.noPlat = noPlat;
        this.merk = merk;
        this.tahun = tahun;
        this.hargaSewaPerHari = hargaSewaPerHari;
    }

    // Method abstract: harus diimplementasikan oleh subclass (Polymorphism)
    public abstract String getJenis();

    // Getter (Akses data): Penerapan Encapsulation
    public String getNoPlat() { return noPlat; }
    public String getMerk() { return merk; }
    public int getTahun() { return tahun; }
    public double getHargaSewaPerHari() { return hargaSewaPerHari; }

    // Setter (Modifikasi data): Penerapan Encapsulation
    public void setHargaSewaPerHari(double hargaSewaPerHari) {
        this.hargaSewaPerHari = hargaSewaPerHari;
    }
}
