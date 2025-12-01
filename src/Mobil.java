/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author Martha Thalia
 */
// File: com/sewamobil/model/Mobil.java

public abstract class Mobil {
    protected String id_mobil;
    protected String merk;
    protected String model;
    protected String platNomor;
    protected double hargaSewaPerHari;
    protected boolean status; // true = Tersedia, false = Disewa

    public Mobil(String id, String merk, String model, String plat, double harga) {
        this.id_mobil = id;
        this.merk = merk;
        this.model = model;
        this.platNomor = plat;
        this.hargaSewaPerHari = harga;
        this.status = true; 
    }

    // --- Getter dan Setter ---
    public String getId_mobil() { return id_mobil; }
    public String getPlatNomor() { return platNomor; }
    public double getHargaSewaPerHari() { return hargaSewaPerHari; }
    public boolean isStatus() { return status; }
    public void setStatus(boolean status) { this.status = status; }
    
    // --- Method Abstrak (Wajib di-override oleh Subclass) ---
    public abstract String tampilTipe(); 

    // --- Method Umum ---
    @Override
    public String toString() {
        return "ID: " + id_mobil + ", Merk: " + merk + " " + model + 
               ", Plat: " + platNomor + ", Harga/Hari: " + hargaSewaPerHari +
               ", Status: " + (status ? "Tersedia" : "Disewa");
    }
}
