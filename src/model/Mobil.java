package model;

// Kelas Mobil: Penerapan Inheritance (extends Kendaraan) dan Interface (implements InterfaceSewa)
public class Mobil extends Kendaraan implements InterfaceSewa {
    // Atribut tambahan Mobil
    private int kapasitasPenumpang;
    private boolean pakaiSupir;
    private static final double BIAYA_SUPIR_PER_HARI = 75000.0; // Konstanta

    // Konstruktor: Memanggil konstruktor superclass (Kendaraan)
    public Mobil(String noPlat, String merk, int tahun, double hargaSewaPerHari, int kapasitasPenumpang, boolean pakaiSupir) {
        super(noPlat, merk, tahun, hargaSewaPerHari); // Konsep Konstruktor
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.pakaiSupir = pakaiSupir;
    }

    @Override
    public String getJenis() {
        return "Mobil";
    }

    // Penerapan Polymorphism: Implementasi hitungBiayaSewa untuk Mobil
    @Override
    public double hitungBiayaSewa(int jumlahHari) {
        double biayaDasar = super.getHargaSewaPerHari() * jumlahHari;
        if (pakaiSupir) {
            // Branching (kondisi): Menambah biaya supir jika ya
            biayaDasar += BIAYA_SUPIR_PER_HARI * jumlahHari;
        }
        return biayaDasar;
    }

    // Penerapan Encapsulation (Getter khusus Mobil)
    public boolean isPakaiSupir() {
        return pakaiSupir;
    }

    @Override
    public String getInfoKendaraan() {
        String supirStatus = pakaiSupir ? "Ya" : "Tidak";
        return String.format("%s %s (Plat: %s, Kapasitas: %d, Supir: %s) - Rp %,.2f/hari",
                getMerk(), getTahun(), getNoPlat(), kapasitasPenumpang, supirStatus, getHargaSewaPerHari());
    }
}
