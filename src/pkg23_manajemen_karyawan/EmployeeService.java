/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg23_manajemen_karyawan;

/**
 *
 * @author Enhadeee
 */
public class EmployeeService {
    public void daftarkanKaryawan(Karyawan karyawan, Departemen departemen) {
        if (karyawan != null && departemen != null) {
            departemen.tambahKaryawan(karyawan);
            System.out.println("Berhasil: " + karyawan.getNama() + " didaftarkan ke departemen " + departemen.getNamaDepartemen());
        }
    }

    public void pindahkanKaryawan(Karyawan karyawan, Departemen asal, Departemen tujuan) {
        if (karyawan == null || asal == null || tujuan == null) return;

        boolean terhapus = asal.hapusKaryawan(karyawan.getId());
        if (terhapus) {
            tujuan.tambahKaryawan(karyawan);
            System.out.println("Pindah: " + karyawan.getNama() + " dari " + asal.getNamaDepartemen() + " ke " + tujuan.getNamaDepartemen());
        }
    }

    public void cetakLaporan(Departemen departemen) {
        System.out.println("=== LAPORAN DEPARTEMEN: " + departemen.getNamaDepartemen() + " ===");
        System.out.println("Kode: " + departemen.getKode());
        System.out.println("Jumlah Karyawan: " + departemen.getDaftarKaryawan().size());
        System.out.println("Total Pengeluaran Gaji: Rp " + new java.text.DecimalFormat("#,###").format(departemen.hitungTotalGaji()));
        System.out.println("Detail Karyawan:");
        for (Karyawan k : departemen.getDaftarKaryawan()) {
            System.out.println("  - " + k.toString());
        }
        System.out.println("================================================\n");
    }
}