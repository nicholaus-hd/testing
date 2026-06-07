/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg23_manajemen_karyawan;

/**
 *
 * @author Enhadeee
 */

import java.util.ArrayList;
import java.util.List;

public class Departemen {
    private String kode;
    private String namaDepartemen;
    private List<Karyawan> daftarKaryawan;

    public Departemen(String kode, String namaDepartemen) { 
        this.kode = kode;
        this.namaDepartemen = namaDepartemen;
        this.daftarKaryawan = new ArrayList<>();
    }

    public String getKode() { return kode; }
    public String getNamaDepartemen() { return namaDepartemen; }
    
    // Mengembalikan salinan list untuk menjaga encapsulation
    public List<Karyawan> getDaftarKaryawan() {
        return new ArrayList<>(daftarKaryawan);
    }

    public void tambahKaryawan(Karyawan k) {
        if (k != null && !daftarKaryawan.contains(k)) {
            daftarKaryawan.add(k);
        }
    }

    public boolean hapusKaryawan(String idKaryawan) {
        return daftarKaryawan.removeIf(k -> k.getId().equals(idKaryawan));
    }

    public double hitungTotalGaji() {
        double total = 0;
        for (Karyawan k : daftarKaryawan) {
            total += k.getGaji();
        }
        return total;
    }
}