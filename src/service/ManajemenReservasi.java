package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

// Kelas service untuk mengelola data dan logika bisnis.
public class ManajemenReservasi {
    // Menggunakan List untuk menyimpan koleksi objek
    private List<Kendaraan> daftarKendaraan;
    private List<Penyewa> daftarPenyewa;
    private List<TransaksiSewa> daftarTransaksi;

    // Konstruktor
    public ManajemenReservasi() {
        this.daftarKendaraan = new ArrayList<>();
        this.daftarPenyewa = new ArrayList<>();
        this.daftarTransaksi = new ArrayList<>();
    }

    // Method untuk menambah Kendaraan
    public void tambahKendaraan(Kendaraan k) {
        daftarKendaraan.add(k);
    }

    // Method untuk menambah Penyewa
    public void tambahPenyewa(Penyewa p) {
        daftarPenyewa.add(p);
    }

    // Method pencarian Kendaraan (berdasarkan plat)
    public Kendaraan cariKendaraan(String noPlat) {
        for (Kendaraan k : daftarKendaraan) {
            // Branching (Seleksi): Mencocokkan plat
            if (k.getNoPlat().equalsIgnoreCase(noPlat)) {
                return k;
            }
        }
        return null; // Jika tidak ditemukan
    }

    // Method pencarian Penyewa (berdasarkan ID)
    public Penyewa cariPenyewa(String idPenyewa) {
        for (Penyewa p : daftarPenyewa) {
            if (p.getId().equalsIgnoreCase(idPenyewa)) {
                return p;
            }
        }
        return null;
    }

    // Method untuk melakukan proses penyewaan
    public TransaksiSewa prosesSewa(String noPlat, String idPenyewa, int jumlahHari) {
        Kendaraan kendaraan = cariKendaraan(noPlat);
        Penyewa penyewa = cariPenyewa(idPenyewa);

        if (kendaraan == null) {
            System.out.println("  [ERROR] Kendaraan dengan Plat " + noPlat + " tidak ditemukan.");
            return null;
        }

        if (penyewa == null) {
            System.out.println("  [ERROR] Penyewa dengan ID " + idPenyewa + " tidak ditemukan.");
            return null;
        }

        // Generate ID Transaksi sederhana
        String idTransaksi = "TRX-" + (daftarTransaksi.size() + 1);

        // Buat objek TransaksiSewa baru
        TransaksiSewa transaksi = new TransaksiSewa(idTransaksi, kendaraan, penyewa, jumlahHari);

        // Simpan transaksi
        daftarTransaksi.add(transaksi);

        return transaksi;
    }

    // Getter untuk daftar kendaraan
    public List<Kendaraan> getDaftarKendaraan() {
        return daftarKendaraan;
    }

    // Getter untuk daftar penyewa
    public List<Penyewa> getDaftarPenyewa() {
        return daftarPenyewa;
    }

    // Getter untuk daftar transaksi
    public List<TransaksiSewa> getDaftarTransaksi() {
        return daftarTransaksi;
    }
}
