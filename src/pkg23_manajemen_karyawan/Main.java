/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg23_manajemen_karyawan;

/**
 *
 * @author Enhadeee
 */
public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        // Inisialisasi Departemen
        Departemen it = new Departemen("IT01", "Teknologi Informasi");
        Departemen hr = new Departemen("HR02", "Sumber Daya Manusia");

        // Inisialisasi Karyawan
        Karyawan emp1 = new Karyawan("K001", "Arif", "Programmer", 8000000);
        Karyawan emp2 = new Karyawan("K002", "Bondi", "HR Staff", 6500000);
        Karyawan emp3 = new Karyawan("K003", "Candra", "System Analyst", 9500000);

        // 1. Proses Pendaftaran
        System.out.println("--- PROSES PENDAFTARAN ---");
        service.daftarkanKaryawan(emp1, it);
        service.daftarkanKaryawan(emp2, hr);
        service.daftarkanKaryawan(emp3, it);
        System.out.println();

        // 2. Cetak Laporan Awal
        service.cetakLaporan(it);
        service.cetakLaporan(hr);

        // 3. Proses Pindah Departemen (Membuktikan Aggregation)
        System.out.println("--- PROSES PINDAH DEPARTEMEN ---");
        service.pindahkanKaryawan(emp3, it, hr);
        System.out.println();

        // 4. Cetak Laporan Setelah Pindah
        service.cetakLaporan(it);
        service.cetakLaporan(hr);
    }
}