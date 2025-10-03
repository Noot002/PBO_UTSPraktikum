package model;

// Kelas Motor: Penerapan Inheritance (extends Kendaraan) dan Interface (implements InterfaceSewa)
public class Motor extends Kendaraan implements InterfaceSewa {
    // Atribut tambahan Motor
    private String tipeTransmisi; // Manual/Otomatis

    // Konstruktor
    public Motor(String noPlat, String merk, int tahun, double hargaSewaPerHari, String tipeTransmisi) {
        super(noPlat, merk, tahun, hargaSewaPerHari);
        this.tipeTransmisi = tipeTransmisi;
    }

    @Override
    public String getJenis() {
        return "Motor";
    }

    // Penerapan Polymorphism: Implementasi hitungBiayaSewa untuk Motor
    @Override
    public double hitungBiayaSewa(int jumlahHari) {
        // Biaya sewa motor lebih sederhana, tanpa biaya tambahan supir
        return super.getHargaSewaPerHari() * jumlahHari;
    }

    @Override
    public String getInfoKendaraan() {
        return String.format("%s %s (Plat: %s, Transmisi: %s) - Rp %,.2f/hari",
                getMerk(), getTahun(), getNoPlat(), tipeTransmisi, getHargaSewaPerHari());
    }
}
