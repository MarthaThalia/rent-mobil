/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Martha Thalia
 */
// File: com/sewamobil/model/Pelanggan.java

public class Pelanggan {
    private String userID;
    private String nama;
    private String nomorTelepon;
    private String NIK;
    private String alamat;

    public Pelanggan(String userID, String nama, String nomorTelepon, String NIK, String alamat) {
        this.userID = userID;
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
        this.NIK = NIK;
        this.alamat = alamat;
    }

    // --- Getter ---
    public String getUserID() { return userID; }
    public String getNama() { return nama; }
    // ... (Getter lainnya)
    
    @Override
    public String toString() {
        return "ID: " + userID + ", Nama: " + nama + ", Telp: " + nomorTelepon;
    }
}
