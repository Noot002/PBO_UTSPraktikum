package model;

// Kelas Penyewa: Penerapan Encapsulation
public class Penyewa {
    private String id;
    private String nama;
    private String alamat;
    private String noTelp;

    // Konstruktor
    public Penyewa(String id, String nama, String alamat, String noTelp) {
        this.id = id;
        this.nama = nama;
        this.alamat = alamat;
        this.noTelp = noTelp;
    }

    // Getter untuk akses data: Penerapan Encapsulation
    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getAlamat() { return alamat; }
    public String getNoTelp() { return noTelp; }

    public String getInfoPenyewa() {
        return String.format("ID: %s | Nama: %s | Telp: %s", id, nama, noTelp);
    }
}
