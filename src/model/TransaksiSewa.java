    package model;

// Kelas TransaksiSewa: Objek untuk mencatat satu kali transaksi
public class TransaksiSewa {
    private String idTransaksi;
    // Atribut dengan tipe Object (Komposisi)
    private Kendaraan kendaraan;
    private Penyewa penyewa;
    private int jumlahHari;
    private double totalBiaya;

    // Konstruktor
    public TransaksiSewa(String idTransaksi, Kendaraan kendaraan, Penyewa penyewa, int jumlahHari) {
        this.idTransaksi = idTransaksi;
        this.kendaraan = kendaraan;
        this.penyewa = penyewa;
        this.jumlahHari = jumlahHari;
        // Panggil method hitung saat objek dibuat
        this.totalBiaya = hitungTotalBiaya();
    }

    /**
     * Menghitung total biaya sewa menggunakan Polymorphism.
     * Memanggil method hitungBiayaSewa() yang spesifik di Mobil atau Motor.
     * @return total biaya
     */
    public double hitungTotalBiaya() {
        // Casting ke InterfaceSewa agar bisa memanggil method hitungBiayaSewa()
        return ((InterfaceSewa) kendaraan).hitungBiayaSewa(jumlahHari);
    }

    // Getter: Penerapan Encapsulation
    public String getIdTransaksi() { return idTransaksi; }
    public Kendaraan getKendaraan() { return kendaraan; }
    public Penyewa getPenyewa() { return penyewa; }
    public int getJumlahHari() { return jumlahHari; }
    public double getTotalBiaya() { return totalBiaya; }

    public String getDetailTransaksi() {
        return String.format(
            "| ID Transaksi: %s\n| Kendaraan: %s\n| Penyewa: %s\n| Durasi: %d hari\n| TOTAL BIAYA: Rp %,.2f",
            idTransaksi, kendaraan.getNoPlat(), penyewa.getNama(), jumlahHari, totalBiaya
        );
    }
}
