/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Martha Thalia
 */
// File: com/sewamobil/model/Sewa.java

// File: com/sewamobil/model/Sewa.java

public class Sewa {
    private String idSewa;
    private Pelanggan pelanggan; // Asosiasi
    private Mobil mobil;         // Asosiasi
    private int durasiHari;
    private double totalBiaya;

    public Sewa(String id, Pelanggan p, Mobil m, int hari) {
        this.idSewa = id;
        this.pelanggan = p;
        this.mobil = m;
        this.durasiHari = hari;
        this.totalBiaya = hitungTotalBiaya(); // <-- Potensi Error di sini
    }
    
    // --- Getter ---
    public String getIdSewa() { return idSewa; }
    public Mobil getMobil() { return mobil; }

    public double hitungTotalBiaya() {
        return mobil.getHargaSewaPerHari() * durasiHari;
    }
    
    // ... (metode tampilDetailSewa)
}
