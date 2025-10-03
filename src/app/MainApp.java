package app;

import model.*;
import service.ManajemenReservasi;
import java.util.Scanner;

// Kelas utama untuk eksekusi program.
public class MainApp {
    private static ManajemenReservasi manajemen = new ManajemenReservasi();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Data Awal (Contoh): Demonstrasi pembuatan objek dengan Constructor
        manajemen.tambahKendaraan(new Mobil("B 1001 XYZ", "Toyota Avanza", 2020, 350000.0, 7, true));
        manajemen.tambahKendaraan(new Motor("D 5432 ABC", "Honda Vario", 2022, 50000.0, "Otomatis"));
        manajemen.tambahPenyewa(new Penyewa("P001", "Ani Susanti", "Jl. Mawar No. 5", "081234567890"));
        manajemen.tambahPenyewa(new Penyewa("P002", "Budi Santoso", "Jl. Bunga No. 10", "089876543210"));

        int pilihan = 0;
        System.out.println("==================================================");
        System.out.println("|| SISTEM RESERVASI KENDARAAN (UTS Mini Project) ||");
        System.out.println("==================================================");

        // Loop utama menu: Penerapan Input/Branching
        while (pilihan != 6) {
            tampilkanMenu();
            System.out.print("Masukkan Pilihan Anda: ");
            
            try {
                pilihan = Integer.parseInt(scanner.nextLine());
                prosesPilihan(pilihan);
            } catch (NumberFormatException e) {
                // Penanganan Error (Tipe Data)
                System.out.println("\n[INFO] Input harus berupa angka. Silakan coba lagi.");
            } catch (Exception e) {
                System.out.println("\n[ERROR] Terjadi kesalahan: " + e.getMessage());
            }
        }
        System.out.println("\nTerima kasih telah menggunakan Sistem Reservasi Kendaraan.");
        scanner.close();
    }

    private static void tampilkanMenu() {
        System.out.println("\n--- MENU UTAMA ---");
        System.out.println("1. Tambah Kendaraan Baru");
        System.out.println("2. Tambah Penyewa Baru");
        System.out.println("3. Tampilkan Data Kendaraan");
        System.out.println("4. Lakukan Penyewaan Kendaraan");
        System.out.println("5. Tampilkan Riwayat Transaksi");
        System.out.println("6. Keluar Program");
        System.out.println("------------------");
    }

    private static void prosesPilihan(int pilihan) {
        // Branching (Switch-Case)
        switch (pilihan) {
            case 1: tambahKendaraan(); break;
            case 2: tambahPenyewa(); break;
            case 3: tampilkanKendaraan(); break;
            case 4: lakukanPenyewaan(); break;
            case 5: tampilkanTransaksi(); break;
            case 6: break;
            default:
                System.out.println("\n[INFO] Pilihan tidak valid. Silakan pilih 1-6.");
        }
    }

    private static void tampilkanKendaraan() {
        System.out.println("\n--- DATA KENDARAAN TERSEDIA ---");
        if (manajemen.getDaftarKendaraan().isEmpty()) {
            System.out.println("Belum ada data kendaraan.");
            return;
        }

        for (Kendaraan k : manajemen.getDaftarKendaraan()) {
            // Penggunaan Polymorphism untuk mendapatkan info spesifik
            System.out.printf("[%s] - %s\n", k.getJenis(), ((InterfaceSewa)k).getInfoKendaraan());
        }
    }

    private static void tampilkanPenyewa() {
        System.out.println("\n--- DATA PENYEWA TERDAFTAR ---");
        if (manajemen.getDaftarPenyewa().isEmpty()) {
            System.out.println("Belum ada data penyewa.");
            return;
        }
        for (Penyewa p : manajemen.getDaftarPenyewa()) {
            System.out.println(p.getInfoPenyewa());
        }
    }

    private static void tampilkanTransaksi() {
        System.out.println("\n--- RIWAYAT TRANSAKSI SEWA ---");
        if (manajemen.getDaftarTransaksi().isEmpty()) {
            System.out.println("Belum ada transaksi yang tercatat.");
            return;
        }

        for (TransaksiSewa t : manajemen.getDaftarTransaksi()) {
            System.out.println("---------------------------------------");
            System.out.println(t.getDetailTransaksi());
        }
        System.out.println("---------------------------------------");
    }

    private static void tambahKendaraan() {
        System.out.println("\n--- TAMBAH KENDARAAN ---");
        System.out.print("Jenis Kendaraan (1: Mobil / 2: Motor): ");
        String jenisInput = scanner.nextLine();

        System.out.print("No Plat: ");
        String plat = scanner.nextLine();
        System.out.print("Merk: ");
        String merk = scanner.nextLine();

        int tahun = 0;
        double harga = 0.0;
        
        try {
            System.out.print("Tahun: ");
            tahun = Integer.parseInt(scanner.nextLine());
            System.out.print("Harga Sewa Per Hari (Rp): ");
            harga = Double.parseDouble(scanner.nextLine());

            // Branching (Seleksi) untuk input jenis kendaraan
            if (jenisInput.equals("1")) {
                System.out.print("Kapasitas Penumpang: ");
                int kapasitas = Integer.parseInt(scanner.nextLine());
                System.out.print("Pakai Supir (Ya/Tidak): ");
                boolean supir = scanner.nextLine().trim().equalsIgnoreCase("Ya");
                
                // Tambah objek Mobil
                manajemen.tambahKendaraan(new Mobil(plat, merk, tahun, harga, kapasitas, supir));
                System.out.println("\n[SUCCESS] Mobil berhasil ditambahkan.");

            } else if (jenisInput.equals("2")) {
                System.out.print("Tipe Transmisi (Manual/Otomatis): ");
                String transmisi = scanner.nextLine();

                // Tambah objek Motor
                manajemen.tambahKendaraan(new Motor(plat, merk, tahun, harga, transmisi));
                System.out.println("\n[SUCCESS] Motor berhasil ditambahkan.");
            } else {
                System.out.println("\n[INFO] Pilihan jenis kendaraan tidak valid.");
            }

        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] Input Tahun atau Harga harus berupa angka.");
        }
    }

    private static void tambahPenyewa() {
        System.out.println("\n--- TAMBAH PENYEWA ---");
        System.out.print("ID Penyewa (Contoh: P003): ");
        String id = scanner.nextLine();
        System.out.print("Nama Lengkap: ");
        String nama = scanner.nextLine();
        System.out.print("Alamat: ");
        String alamat = scanner.nextLine();
        System.out.print("Nomor Telepon: ");
        String telp = scanner.nextLine();

        // Tambah objek Penyewa
        manajemen.tambahPenyewa(new Penyewa(id, nama, alamat, telp));
        System.out.println("\n[SUCCESS] Penyewa berhasil ditambahkan.");
    }

    private static void lakukanPenyewaan() {
        System.out.println("\n--- PROSES PENYEWAAN ---");
        tampilkanKendaraan();
        tampilkanPenyewa();

        System.out.print("Masukkan No Plat Kendaraan yang disewa: ");
        String plat = scanner.nextLine();
        System.out.print("Masukkan ID Penyewa: ");
        String idPenyewa = scanner.nextLine();
        
        int hari = 0;
        try {
            System.out.print("Lama Sewa (Hari): ");
            hari = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("\n[ERROR] Durasi sewa harus berupa angka.");
            return;
        }

        // Memanggil method prosesSewa di service layer
        TransaksiSewa transaksi = manajemen.prosesSewa(plat, idPenyewa, hari);

        if (transaksi != null) {
            System.out.println("\n[SUCCESS] Penyewaan berhasil dilakukan!");
            // Menghitung total biaya sewa: Penerapan Polymorphism (otomatis dipanggil di TransaksiSewa constructor)
            System.out.println("  --- RINCIAN BIAYA ---");
            System.out.println(transaksi.getDetailTransaksi());
            System.out.println("  ---------------------");
        }
    }
}
