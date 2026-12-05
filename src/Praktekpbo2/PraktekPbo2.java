package Praktekpbo2;
import Frame.FrameUtama;
        
//import CRUD.CRUD;

public class PraktekPbo2 {

    public static void main(String[] args) {
        // ===== SIMPAN (urutan: tabel induk dulu, baru tabel yang bergantung) =====
//        new CRUD().simpanKlien("PT Borneo Coal", "Jl. A. Yani Km 5, Banjarmasin", "borneo@mail.com", "01.234.567.8-901.000",
//                "0511123456", "0511123457", "borneo", "12345", "Aktif", "NPWP-001", "TDP-001", "SITU-001", "SIUP-001");
//        new CRUD().simpanBiayaSewa(5000000L);
//        new CRUD().simpanAlatBerat("Excavator PC200", 3, "Kondisi baik", "G-001");
//        new CRUD().simpanSewa("SW001", java.sql.Date.valueOf("2026-11-24"), 1, 1, 30, 1, 1);
//        new CRUD().simpanTagihan("TG-2026-001", "FK001", "Batu bara", 150.5, 75000000, 1, 1);
//        new CRUD().simpanBayar("TG-2026-001", 75000000, 50000000, 25000000);

        // ===== HAPUS (urutan terbalik: tabel anak dulu, baru tabel induk) =====
        //new CRUD().hapusBayar(1);
        //new CRUD().hapusTagihan("TG-2026-001");
        //new CRUD().hapusSewa("SW001");
        //new CRUD().hapusAlatBerat(1);
        //new CRUD().hapusBiayaSewa(1);
        //new CRUD().hapusKlien(1);
        new FrameUtama ().setVisible(true);
    }

}