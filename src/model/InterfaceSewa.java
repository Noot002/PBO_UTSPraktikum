package model;

// Interface untuk mendefinisikan kontrak perhitungan biaya sewa
public interface InterfaceSewa {
    /**
     * Menghitung total biaya sewa kendaraan.
     * Konsep: Interface
     *
     * @param jumlahHari Durasi sewa dalam hari.
     * @return Total biaya sewa.
     */
    double hitungBiayaSewa(int jumlahHari);

    /**
     * Mendapatkan informasi singkat tentang kendaraan.
     * Konsep: Method (Kontrak)
     *
     * @return String informasi kendaraan.
     */
    String getInfoKendaraan();
}
