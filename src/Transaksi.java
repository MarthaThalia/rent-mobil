/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Martha Thalia
 */
// File: com/sewamobil/service/Transaksi.java

// File: com/sewamobil/service/Transaksi.java

// File: com/sewamobil/service/Transaksi.java

package com.sewamobil.service;

import com.sewamobil.model.*;
import java.util.ArrayList;
import java.util.List;

public class Transaksi {
    // --- Kumpulan Data Utama (List Collection) ---
    private final List<Mobil> daftarMobil = new ArrayList<>();
    private final List<Pelanggan> daftarPelanggan = new ArrayList<>();
    private final List<Sewa> daftarSewa = new ArrayList<>();
    private final List<Admin> daftarAdmin = new ArrayList<>();

    public Transaksi() {
        // Inisialisasi data dummy untuk pengujian
        daftarAdmin.add(new Admin(1, "adminutama", "admin123"));
        daftarPelanggan.add(new Pelanggan("P001", "Budi Santoso", "081123xxx", "35xxx", "Jl. Merdeka"));
        daftarPelanggan.add(new Pelanggan("P002", "Sari Dewi", "087654xxx", "32xxx", "Jl. Damai"));
    }
    
    // ===================================
    //     METHOD PENCARIAN (Helper)
    // ===================================
    
    /** Mencari mobil yang tersedia berdasarkan plat nomor */
    public Mobil cariMobilTersedia(String plat) {
        for (Mobil m : daftarMobil) {
            // Cek Plat dan Status Ketersediaan
            if (m.getPlatNomor().equalsIgnoreCase(plat) && m.isStatus()) {
                return m;
            }
        }
        return null; // Mobil tidak ditemukan atau sedang disewa
    }

    /** Mencari semua mobil, terlepas dari status ketersediaan */
    public Mobil cariMobilByPlat(String plat) {
        for (Mobil m : daftarMobil) {
            if (m.getPlatNomor().equalsIgnoreCase(plat)) {
                return m;
            }
        }
        return null; // Mobil tidak terdaftar
    }
    
    /** Mencari pelanggan berdasarkan ID */
    public Pelanggan cariPelangganByID(String id) {
        for (Pelanggan p : daftarPelanggan) {
            if (p.getUserID().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
    
    // ===================================
    //       METHOD MANAJEMEN DATA
    // ===================================

    public void tambahMobil(Mobil m) {
        daftarMobil.add(m);
        System.out.println("[INFO] Mobil " + m.tampilTipe() + " (" + m.getPlatNomor() + ") berhasil ditambahkan.");
    }
    
    public void tambahPelanggan(Pelanggan p) {
        daftarPelanggan.add(p);
        System.out.println("[INFO] Pelanggan " + p.getNama() + " berhasil ditambahkan.");
    }
    
    // ===================================
    //       METHOD LOGIKA TRANSAKSI
    // ===================================

    /** * Memproses penyewaan mobil.
     * @return Objek Sewa yang berhasil dibuat, atau NULL jika gagal. 
     */
    public Sewa prosesSewa(String pelangganID, String platNomor, int durasi) {
        // 1. Validasi Pelanggan
        Pelanggan p = cariPelangganByID(pelangganID);
        if (p == null) {
            System.err.println("❌ Gagal Sewa: Pelanggan ID " + pelangganID + " tidak ditemukan.");
            return null; 
        }

        // 2. Validasi Mobil
        Mobil m = cariMobilTersedia(platNomor);
        if (m == null) {
            System.err.println("❌ Gagal Sewa: Mobil " + platNomor + " tidak tersedia atau sedang disewa.");
            return null;
        }

        // 3. Buat Objek Sewa (Asosiasi)
        String idSewa = "SW" + String.format("%03d", daftarSewa.size() + 1); // SW001, SW002, dst.
        Sewa sewaBaru = new Sewa(idSewa, p, m, durasi);
        
        // 4. Update Status Mobil (Enkapsulasi)
        m.setStatus(false); 
        
        // 5. Simpan Transaksi
        daftarSewa.add(sewaBaru);
        System.out.println("✅ Sewa berhasil: " + idSewa + ". Mobil " + platNomor + " statusnya menjadi Disewa.");
        return sewaBaru;
    }
    
    /** * Memproses pengembalian mobil.
     * @return Mobil yang berhasil dikembalikan, atau NULL jika gagal. 
     */
    public Mobil prosesPengembalian(String platNomor) {
        // 1. Cari mobil yang terdaftar
        Mobil m = cariMobilByPlat(platNomor);
        
        if (m == null) {
            System.err.println("❌ Gagal Kembali: Mobil dengan plat " + platNomor + " tidak terdaftar.");
            return null;
        }
        
        // 2. Cek apakah mobil memang sedang disewa (status=false)
        if (m.isStatus()) {
            System.err.println("❌ Gagal Kembali: Mobil " + platNomor + " statusnya sudah Tersedia.");
            return null;
        }

        // 3. Update Status Mobil
        m.setStatus(true);
        
        // Dalam aplikasi nyata, di sini akan ada pencatatan denda/biaya
        
        System.out.println("✅ Mobil " + platNomor + " berhasil dikembalikan. Status diubah menjadi Tersedia.");
        return m;
    }

    // ===================================
    //           METHOD LAPORAN
    // ===================================
    
    public void tampilDaftarMobil() {
        System.out.println("\n--- DAFTAR MOBIL SAAT INI ---");
        if (daftarMobil.isEmpty()) {
             System.out.println("Belum ada data mobil.");
             return;
        }
        for (Mobil m : daftarMobil) {
            System.out.println(m.toString());
        }
        System.out.println("-----------------------------");
    }
    
    public void tampilRiwayatSewa() {
        System.out.println("\n--- RIWAYAT SEMUA TRANSAKSI SEWA (" + daftarSewa.size() + " total) ---");
        if (daftarSewa.isEmpty()) {
             System.out.println("Belum ada riwayat transaksi.");
             return;
        }
        for (Sewa s : daftarSewa) {
            s.tampilDetailSewa();
        }
        System.out.println("------------------------------------");
    }
    
    // --- Manajemen Admin ---
    public Admin autentikasiAdmin(String user, String pass) {
        for (Admin a : daftarAdmin) {
            if (a.login(user, pass)) {
                return a;
            }
        }
        return null;
    }
}