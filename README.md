# Sistem Informasi Penyewaan Alat Berat Pertambangan

Perangkat lunak desktop berbasis Java Swing dan MySQL untuk menunjang kegiatan operasional usaha penyewaan alat berat di bidang pertambangan. Sistem ini mencakup alur pencatatan data klien, inventaris alat berat, tarif biaya sewa, transaksi penyewaan, penerbitan tagihan, hingga pencatatan pembayaran.

Proyek ini disusun untuk memenuhi tugas mata kuliah Pemrograman Berorientasi Objek 2 (PBO 2).

## Data Diri

- **Nama Lengkap:** Merliyana Agustin Effendy Purba
- **NPM:** 2410010599
- **Mata Kuliah:** Pemrograman Berorientasi Objek 2

## Lingkup Fungsionalitas

Aplikasi bertumpu pada satu jendela utama (`FrameUtama`) yang menyediakan akses ke 6 modul pengelolaan data. Seluruh modul telah dilengkapi operasi basis data standar (Simpan, Ubah, Hapus, serta pemuatan data ke dalam komponen JTable):

| No | Modul / Form | Cakupan Pengelolaan Data |
|----|--------------|--------------------------|
| 1 | Data Klien (`FrameKlien`) | Pendataan perusahaan penyewa (nama, alamat, email, NPWP, telepon, fax, akun login, status, serta berkas legalitas NPWP, TDP, SITU, dan SIUP) |
| 2 | Alat Berat (`FrameAlatberat`) | Pengelolaan inventaris alat berat beserta jumlah unit (Qty), keterangan kondisi, dan kode gambar alat |
| 3 | Biaya Sewa (`FrameBiayasewa`) | Pengaturan daftar tarif biaya sewa yang menjadi acuan transaksi penyewaan |
| 4 | Penyewaan (`FrameSewa`) | Pencatatan transaksi sewa: tanggal sewa, klien, alat yang disewa, lama sewa, status sewa, dan tarif yang dipakai |
| 5 | Tagihan (`FrameTagihan`) | Penerbitan tagihan per klien: nomor faktur, item tagihan, tonase, biaya, dan status tagihan |
| 6 | Pembayaran (`FrameBayar`) | Pencatatan pembayaran atas tagihan: total tagihan, nominal dibayar, dan sisa pembayaran |

## Struktur Basis Data

Basis data `pertambangann_2410010599` (MySQL, engine InnoDB) terdiri dari 6 tabel:

| Tabel | Primary Key | Keterangan |
|-------|-------------|------------|
| `klien` | `kd_klien` (AUTO_INCREMENT) | Data perusahaan penyewa beserta berkas legalitas |
| `alat_berat` | `kd_alat` (AUTO_INCREMENT) | Data alat berat dan jumlah unit |
| `biaya_sewa` | `id_biaya` (AUTO_INCREMENT) | Daftar tarif biaya sewa |
| `sewa` | `kd_sewa` | Transaksi penyewaan, berelasi ke `klien`, `alat_berat`, dan `biaya_sewa` |
| `tagihan` | `id_tagihan` | Tagihan klien, berelasi ke `klien` |
| `bayar` | `id_bayar` (AUTO_INCREMENT) | Pembayaran tagihan, berelasi ke `tagihan` |

Relasi antar tabel (Foreign Key):

- `sewa.kd_klien` → `klien.kd_klien`
- `sewa.kd_alat` → `alat_berat.kd_alat` (ON DELETE CASCADE)
- `sewa.id_biaya` → `biaya_sewa.id_biaya` (ON DELETE CASCADE, ON UPDATE CASCADE)
- `tagihan.kd_klien` → `klien.kd_klien` (ON DELETE CASCADE)
- `bayar.id_tagihan` → `tagihan.id_tagihan` (ON DELETE CASCADE)

## Mekanisme Penanganan & Validasi Data

- **Pencegahan Duplikasi Data:** Pengecekan otomatis sebelum penyimpanan data baru agar tidak terjadi bentrok kunci maupun data ganda (misalnya `kd_sewa`, `id_tagihan`, dan `Username` klien). Pengecekan juga dilakukan saat proses ubah data.
- **Penanganan Kolom Kosong:** Kolom yang boleh bernilai NULL dibandingkan secara aman menggunakan operator `<=>`, dan form memvalidasi isian kosong sebelum query dijalankan.
- **Penggunaan Prepared Statement:** Seluruh perintah simpan, ubah, dan hapus pada kelas `CRUD` memakai `PreparedStatement` untuk keamanan dan ketepatan tipe data.
- **Notifikasi Eksepsi Database:** Penanganan error koneksi maupun kegagalan eksekusi query melalui dialog peringatan `JOptionPane` yang informatif.

## Teknologi yang Digunakan

- Java (JDK 21) dengan Java Swing (GUI)
- MySQL 5.7 sebagai basis data
- JDBC dengan `mysql-connector-java-5.1.23-bin.jar`
- Apache NetBeans sebagai IDE, dengan Apache Ant sebagai build tool
- phpMyAdmin untuk pengelolaan dan ekspor basis data

## Cara Menjalankan

1. Jalankan MySQL Server (misalnya melalui XAMPP) pada `localhost:3306`.
2. Buat basis data baru bernama `pertambangann_2410010599`, lalu impor berkas `pertambangann_2410010599.sql`.
3. Buka proyek `Pertambangan_2410010599` melalui Apache NetBeans.
4. Pastikan library `mysql-connector-java-5.1.23-bin.jar` sudah terdaftar pada *Libraries* proyek (sesuaikan lokasi berkasnya dengan komputer yang digunakan).
5. Periksa pengaturan koneksi pada `src/CRUD/CRUD.java` (default: user `root`, password kosong, URL `jdbc:mysql://localhost:3306/pertambangann_2410010599`).
6. Jalankan kelas `PraktekPbo2` (Main Class) untuk membuka jendela utama aplikasi.

## Susunan Berkas Proyek

```
Pertambangan_2410010599/
├── build/                            # Hasil kompilasi kelas Java (.class)
├── nbproject/                        # Konfigurasi proyek Apache NetBeans
├── src/
│   ├── CRUD/
│   │   └── CRUD.java                 # Kelas pusat koneksi JDBC & metode manipulasi SQL
│   ├── Frame/                        # Kumpulan antarmuka grafis pengguna (JFrame)
│   │   ├── FrameUtama.java
│   │   ├── FrameKlien.java
│   │   ├── FrameAlatberat.java
│   │   ├── FrameBiayasewa.java
│   │   ├── FrameSewa.java
│   │   ├── FrameTagihan.java
│   │   └── FrameBayar.java
│   └── Praktekpbo2/
│       └── PraktekPbo2.java          # Titik masuk eksekusi program (Main Class)
├── build.xml                         # Skrip otomatisasi build Apache Ant
├── manifest.mf                       # Berkas manifest aplikasi Java
└── pertambangann_2410010599.sql      # Skema & data awal basis data MySQL
```
