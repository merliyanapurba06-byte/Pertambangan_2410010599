package CRUD;
//import java.sql.Connection;
//import java.sql.Driver;
//import java.sql.DriverManager;
//import java.sql.SQLException;
//import java.sql.PreparedStatement;
//import java.sql.Statement;
//import java.sql.ResultSet;

import java.sql.*;
import javax.swing.JOptionPane;
   
public class CRUD {

    private String username = "root";
    private String password = "";
    private String urlDatabase = "jdbc:mysql://localhost:3306/pertambangann_2410010599";
    public Connection koneksidb;

    // klien
    public String VAR_KD_KLIEN, VAR_NAMA_KLIEN, VAR_ALAMAT_KLIEN, VAR_EMAIL_KLIEN, VAR_NPWP_KLIEN,
            VAR_NO_TELP_KLIEN, VAR_NO_FAX_KLIEN, VAR_USERNAME_KLIEN, VAR_PASSWORD_KLIEN, VAR_STATUS_KLIEN,
            VAR_G_NPWP, VAR_G_TDP, VAR_G_SITU, VAR_G_SIUP = null;
    // biaya_sewa
    public String VAR_ID_BIAYA, VAR_BIAYA = null;
    // alat_berat
    public String VAR_KD_ALAT, VAR_ALAT, VAR_QTY, VAR_KETERANGAN, VAR_G_ALAT = null;
    // sewa
    public String VAR_KD_SEWA, VAR_TGL_SEWA, VAR_KD_KLIEN_SEWA, VAR_KD_ALAT_SEWA, VAR_LAMA,
            VAR_STATUS_SEWA, VAR_ID_BIAYA_SEWA = null;
    // tagihan
    public String VAR_ID_TAGIHAN, VAR_NO_FAKTUR, VAR_ITEMS, VAR_TONAGE, VAR_COST,
            VAR_KD_KLIEN_TAGIHAN, VAR_STATUS_TAGIHAN = null;
    // bayar
    public String VAR_ID_BAYAR, VAR_ID_TAGIHAN_BAYAR, VAR_TOTAL, VAR_BAYAR, VAR_SISA = null;

    public boolean DUPLIKASI = false;

    public CRUD() {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, this.username, this.password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public CRUD(String username, String password) {
        try {
            Driver driverku = new com.mysql.jdbc.Driver();
            DriverManager.registerDriver(driverku);
            this.koneksidb = DriverManager.getConnection(this.urlDatabase, username, password);
            System.out.print("database terkoneksi ");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== klien =====================
    // kd_klien AUTO_INCREMENT -> tidak diisi saat simpan
    public void simpanKlien(String nama, String alamat, String email, String npwp, String noTelp, String noFax,
            String username, String password, String status, String gNpwp, String gTdp, String gSitu, String gSiup) {
        try {
            String sqlSimpan = "insert into klien (Nama, Alamat, Email, Npwp, no_telp, no_fax, Username, Password, "
                    + "Status, G_NPWP, G_TDP, G_SITU, G_SIUP) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM klien WHERE Username = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, username);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarKlien(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, nama);
                perintah.setString(2, alamat);
                perintah.setString(3, email);
                perintah.setString(4, npwp);
                perintah.setString(5, noTelp);
                perintah.setString(6, noFax);
                perintah.setString(7, username);
                perintah.setString(8, password);
                perintah.setString(9, status);
                perintah.setString(10, gNpwp);
                perintah.setString(11, gTdp);
                perintah.setString(12, gSitu);
                perintah.setString(13, gSiup);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveKlien(String nama, String alamat, String email, String npwp, String noTelp, String noFax,
            String username, String password, String status, String gNpwp, String gTdp, String gSitu, String gSiup) {
        try {
            String sql = "INSERT INTO klien (Nama,Alamat,Email,Npwp,no_telp,no_fax,Username,Password,Status,G_NPWP,G_TDP,G_SITU,G_SIUP) value"
                    + "('" + nama + "', '" + alamat + "', '" + email + "', '" + npwp + "', '" + noTelp + "', '"
                    + noFax + "', '" + username + "', '" + password + "', '" + status + "', '" + gNpwp + "', '"
                    + gTdp + "', '" + gSitu + "', '" + gSiup + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahKlien(int kdKlien, String nama, String alamat, String email, String npwp, String noTelp,
            String noFax, String username, String password, String status, String gNpwp, String gTdp,
            String gSitu, String gSiup) {
        try {
            String sqlUbah = "update klien set Nama=?, Alamat=?, Email=?, Npwp=?, no_telp=?, no_fax=?, Username=?, "
                    + "Password=?, Status=?, G_NPWP=?, G_TDP=?, G_SITU=?, G_SIUP=? where kd_klien=?";

            // <=> = perbandingan aman untuk kolom yang boleh NULL
            String duplikasi = "SELECT * FROM klien WHERE kd_klien = ? AND Nama <=> ? AND Alamat <=> ? AND Email <=> ? "
                    + "AND Npwp <=> ? AND no_telp <=> ? AND no_fax <=> ? AND Username <=> ? AND Password <=> ? "
                    + "AND Status <=> ? AND G_NPWP <=> ? AND G_TDP <=> ? AND G_SITU <=> ? AND G_SIUP <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kdKlien);
            cekduplikasi.setString(2, nama);
            cekduplikasi.setString(3, alamat);
            cekduplikasi.setString(4, email);
            cekduplikasi.setString(5, npwp);
            cekduplikasi.setString(6, noTelp);
            cekduplikasi.setString(7, noFax);
            cekduplikasi.setString(8, username);
            cekduplikasi.setString(9, password);
            cekduplikasi.setString(10, status);
            cekduplikasi.setString(11, gNpwp);
            cekduplikasi.setString(12, gTdp);
            cekduplikasi.setString(13, gSitu);
            cekduplikasi.setString(14, gSiup);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarKlien(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, nama);
                perintah.setString(2, alamat);
                perintah.setString(3, email);
                perintah.setString(4, npwp);
                perintah.setString(5, noTelp);
                perintah.setString(6, noFax);
                perintah.setString(7, username);
                perintah.setString(8, password);
                perintah.setString(9, status);
                perintah.setString(10, gNpwp);
                perintah.setString(11, gTdp);
                perintah.setString(12, gSitu);
                perintah.setString(13, gSiup);
                perintah.setInt(14, kdKlien);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusKlien(int kdKlien) {
        try {
            String sqlHapus = "delete from klien where kd_klien = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kdKlien);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void isiVarKlien(ResultSet data) throws SQLException {
        this.VAR_KD_KLIEN = data.getString("kd_klien");
        this.VAR_NAMA_KLIEN = data.getString("Nama");
        this.VAR_ALAMAT_KLIEN = data.getString("Alamat");
        this.VAR_EMAIL_KLIEN = data.getString("Email");
        this.VAR_NPWP_KLIEN = data.getString("Npwp");
        this.VAR_NO_TELP_KLIEN = data.getString("no_telp");
        this.VAR_NO_FAX_KLIEN = data.getString("no_fax");
        this.VAR_USERNAME_KLIEN = data.getString("Username");
        this.VAR_PASSWORD_KLIEN = data.getString("Password");
        this.VAR_STATUS_KLIEN = data.getString("Status");
        this.VAR_G_NPWP = data.getString("G_NPWP");
        this.VAR_G_TDP = data.getString("G_TDP");
        this.VAR_G_SITU = data.getString("G_SITU");
        this.VAR_G_SIUP = data.getString("G_SIUP");
    }

    // ===================== biaya_sewa =====================
    // id_biaya AUTO_INCREMENT -> tidak diisi saat simpan
    public void simpanBiayaSewa(long biaya) {
        try {
            String sqlSimpan = "insert into biaya_sewa (Biaya) values(?)";

            String duplikasi = "SELECT * FROM biaya_sewa WHERE Biaya = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setLong(1, biaya);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_BIAYA = data.getString("id_biaya");
                this.VAR_BIAYA = data.getString("Biaya");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setLong(1, biaya);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveBiayaSewa(long biaya) {
        try {
            String sql = "INSERT INTO biaya_sewa (Biaya) value" + "('" + biaya + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahBiayaSewa(int idBiaya, long biaya) {
        try {
            String sqlUbah = "update biaya_sewa set Biaya=? where id_biaya=?";

            String duplikasi = "SELECT * FROM biaya_sewa WHERE id_biaya = ? AND Biaya <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idBiaya);
            cekduplikasi.setLong(2, biaya);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                this.VAR_ID_BIAYA = data.getString("id_biaya");
                this.VAR_BIAYA = data.getString("Biaya");
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setLong(1, biaya);
                perintah.setInt(2, idBiaya);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusBiayaSewa(int idBiaya) {
        try {
            String sqlHapus = "delete from biaya_sewa where id_biaya = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idBiaya);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    // ===================== alat_berat =====================
    // kd_alat AUTO_INCREMENT -> tidak diisi saat simpan
    public void simpanAlatBerat(String alat, int qty, String keterangan, String gAlat) {
        try {
            String sqlSimpan = "insert into alat_berat (Alat, Qty, Keterangan, g_alat) values(?,?,?,?)";

            String duplikasi = "SELECT * FROM alat_berat WHERE Alat = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, alat);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarAlat(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, alat);
                perintah.setInt(2, qty);
                perintah.setString(3, keterangan);
                perintah.setString(4, gAlat);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveAlatBerat(String alat, int qty, String keterangan, String gAlat) {
        try {
            String sql = "INSERT INTO alat_berat (Alat,Qty,Keterangan,g_alat) value"
                    + "('" + alat + "', '" + qty + "', '" + keterangan + "', '" + gAlat + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahAlatBerat(int kdAlat, String alat, int qty, String keterangan, String gAlat) {
        try {
            String sqlUbah = "update alat_berat set Alat=?, Qty=?, Keterangan=?, g_alat=? where kd_alat=?";

            String duplikasi = "SELECT * FROM alat_berat WHERE kd_alat = ? AND Alat <=> ? AND Qty <=> ? "
                    + "AND Keterangan <=> ? AND g_alat <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, kdAlat);
            cekduplikasi.setString(2, alat);
            cekduplikasi.setInt(3, qty);
            cekduplikasi.setString(4, keterangan);
            cekduplikasi.setString(5, gAlat);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarAlat(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, alat);
                perintah.setInt(2, qty);
                perintah.setString(3, keterangan);
                perintah.setString(4, gAlat);
                perintah.setInt(5, kdAlat);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusAlatBerat(int kdAlat) {
        try {
            String sqlHapus = "delete from alat_berat where kd_alat = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, kdAlat);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void isiVarAlat(ResultSet data) throws SQLException {
        this.VAR_KD_ALAT = data.getString("kd_alat");
        this.VAR_ALAT = data.getString("Alat");
        this.VAR_QTY = data.getString("Qty");
        this.VAR_KETERANGAN = data.getString("Keterangan");
        this.VAR_G_ALAT = data.getString("g_alat");
    }

    // ===================== sewa =====================
    // kd_sewa varchar(5) adalah primary key yang diisi manual; tgl_sewa bertipe DATE -> java.sql.Date
    public void simpanSewa(String kdSewa, java.sql.Date tglSewa, int kdKlien, int kdAlat, int lama,
            int statusSewa, int idBiaya) {
        try {
            String sqlSimpan = "insert into sewa (kd_sewa, tgl_sewa, kd_klien, kd_alat, Lama, status_sewa, id_biaya) "
                    + "values(?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM sewa WHERE kd_sewa = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kdSewa);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarSewa(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, kdSewa);
                perintah.setDate(2, tglSewa);
                perintah.setInt(3, kdKlien);
                perintah.setInt(4, kdAlat);
                perintah.setInt(5, lama);
                perintah.setInt(6, statusSewa);
                perintah.setInt(7, idBiaya);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveSewa(String kdSewa, java.sql.Date tglSewa, int kdKlien, int kdAlat, int lama,
            int statusSewa, int idBiaya) {
        try {
            String sql = "INSERT INTO sewa (kd_sewa,tgl_sewa,kd_klien,kd_alat,Lama,status_sewa,id_biaya) value"
                    + "('" + kdSewa + "', '" + tglSewa + "', '" + kdKlien + "', '" + kdAlat + "', '" + lama
                    + "', '" + statusSewa + "', '" + idBiaya + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahSewa(String kdSewa, java.sql.Date tglSewa, int kdKlien, int kdAlat, int lama,
            int statusSewa, int idBiaya) {
        try {
            String sqlUbah = "update sewa set tgl_sewa=?, kd_klien=?, kd_alat=?, Lama=?, status_sewa=?, id_biaya=? "
                    + "where kd_sewa=?";

            String duplikasi = "SELECT * FROM sewa WHERE kd_sewa = ? AND tgl_sewa <=> ? AND kd_klien <=> ? "
                    + "AND kd_alat <=> ? AND Lama <=> ? AND status_sewa <=> ? AND id_biaya <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, kdSewa);
            cekduplikasi.setDate(2, tglSewa);
            cekduplikasi.setInt(3, kdKlien);
            cekduplikasi.setInt(4, kdAlat);
            cekduplikasi.setInt(5, lama);
            cekduplikasi.setInt(6, statusSewa);
            cekduplikasi.setInt(7, idBiaya);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarSewa(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setDate(1, tglSewa);
                perintah.setInt(2, kdKlien);
                perintah.setInt(3, kdAlat);
                perintah.setInt(4, lama);
                perintah.setInt(5, statusSewa);
                perintah.setInt(6, idBiaya);
                perintah.setString(7, kdSewa);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusSewa(String kdSewa) {
        try {
            String sqlHapus = "delete from sewa where kd_sewa = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, kdSewa);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void isiVarSewa(ResultSet data) throws SQLException {
        this.VAR_KD_SEWA = data.getString("kd_sewa");
        this.VAR_TGL_SEWA = data.getString("tgl_sewa");
        this.VAR_KD_KLIEN_SEWA = data.getString("kd_klien");
        this.VAR_KD_ALAT_SEWA = data.getString("kd_alat");
        this.VAR_LAMA = data.getString("Lama");
        this.VAR_STATUS_SEWA = data.getString("status_sewa");
        this.VAR_ID_BIAYA_SEWA = data.getString("id_biaya");
    }

    // ===================== tagihan =====================
    // id_tagihan varchar(28) adalah primary key yang diisi manual
    public void simpanTagihan(String idTagihan, String noFaktur, String items, double tonage, int cost,
            int kdKlien, int statusTagihan) {
        try {
            String sqlSimpan = "insert into tagihan (id_tagihan, no_faktur, Items, Tonage, Cost, kd_klien, status_tagihan) "
                    + "values(?,?,?,?,?,?,?)";

            String duplikasi = "SELECT * FROM tagihan WHERE id_tagihan = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idTagihan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarTagihan(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idTagihan);
                perintah.setString(2, noFaktur);
                perintah.setString(3, items);
                perintah.setDouble(4, tonage);
                perintah.setInt(5, cost);
                perintah.setInt(6, kdKlien);
                perintah.setInt(7, statusTagihan);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveTagihan(String idTagihan, String noFaktur, String items, double tonage, int cost,
            int kdKlien, int statusTagihan) {
        try {
            String sql = "INSERT INTO tagihan (id_tagihan,no_faktur,Items,Tonage,Cost,kd_klien,status_tagihan) value"
                    + "('" + idTagihan + "', '" + noFaktur + "', '" + items + "', '" + tonage + "', '" + cost
                    + "', '" + kdKlien + "', '" + statusTagihan + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahTagihan(String idTagihan, String noFaktur, String items, double tonage, int cost,
            int kdKlien, int statusTagihan) {
        try {
            String sqlUbah = "update tagihan set no_faktur=?, Items=?, Tonage=?, Cost=?, kd_klien=?, status_tagihan=? "
                    + "where id_tagihan=?";

            String duplikasi = "SELECT * FROM tagihan WHERE id_tagihan = ? AND no_faktur <=> ? AND Items <=> ? "
                    + "AND Tonage <=> ? AND Cost <=> ? AND kd_klien <=> ? AND status_tagihan <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idTagihan);
            cekduplikasi.setString(2, noFaktur);
            cekduplikasi.setString(3, items);
            cekduplikasi.setDouble(4, tonage);
            cekduplikasi.setInt(5, cost);
            cekduplikasi.setInt(6, kdKlien);
            cekduplikasi.setInt(7, statusTagihan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarTagihan(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, noFaktur);
                perintah.setString(2, items);
                perintah.setDouble(3, tonage);
                perintah.setInt(4, cost);
                perintah.setInt(5, kdKlien);
                perintah.setInt(6, statusTagihan);
                perintah.setString(7, idTagihan);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusTagihan(String idTagihan) {
        try {
            String sqlHapus = "delete from tagihan where id_tagihan = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setString(1, idTagihan);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void isiVarTagihan(ResultSet data) throws SQLException {
        this.VAR_ID_TAGIHAN = data.getString("id_tagihan");
        this.VAR_NO_FAKTUR = data.getString("no_faktur");
        this.VAR_ITEMS = data.getString("Items");
        this.VAR_TONAGE = data.getString("Tonage");
        this.VAR_COST = data.getString("Cost");
        this.VAR_KD_KLIEN_TAGIHAN = data.getString("kd_klien");
        this.VAR_STATUS_TAGIHAN = data.getString("status_tagihan");
    }

    // ===================== bayar =====================
    // id_bayar AUTO_INCREMENT -> tidak diisi saat simpan
    public void simpanBayar(String idTagihan, int total, int bayar, int sisa) {
        try {
            String sqlSimpan = "insert into bayar (id_tagihan, Total, Bayar, Sisa) values(?,?,?,?)";

            String duplikasi = "SELECT * FROM bayar WHERE id_tagihan = ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setString(1, idTagihan);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarBayar(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlSimpan);
                perintah.setString(1, idTagihan);
                perintah.setInt(2, total);
                perintah.setInt(3, bayar);
                perintah.setInt(4, sisa);
                perintah.executeUpdate();
                JOptionPane.showMessageDialog(null, "data berhasil disimpan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void saveBayar(String idTagihan, int total, int bayar, int sisa) {
        try {
            String sql = "INSERT INTO bayar (id_tagihan,Total,Bayar,Sisa) value"
                    + "('" + idTagihan + "', '" + total + "', '" + bayar + "', '" + sisa + "')";
            Statement stm = this.koneksidb.createStatement();
            stm.execute(sql);
            JOptionPane.showMessageDialog(null, "data berhasil disimpan");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void ubahBayar(int idBayar, String idTagihan, int total, int bayar, int sisa) {
        try {
            String sqlUbah = "update bayar set id_tagihan=?, Total=?, Bayar=?, Sisa=? where id_bayar=?";

            String duplikasi = "SELECT * FROM bayar WHERE id_bayar = ? AND id_tagihan <=> ? AND Total <=> ? "
                    + "AND Bayar <=> ? AND Sisa <=> ?";
            PreparedStatement cekduplikasi = this.koneksidb.prepareStatement(duplikasi);
            cekduplikasi.setInt(1, idBayar);
            cekduplikasi.setString(2, idTagihan);
            cekduplikasi.setInt(3, total);
            cekduplikasi.setInt(4, bayar);
            cekduplikasi.setInt(5, sisa);
            ResultSet data = cekduplikasi.executeQuery();
            if (data.next()) {
                DUPLIKASI = true;
                isiVarBayar(data);
                JOptionPane.showMessageDialog(null, "Data duplikasi");
            } else {
                DUPLIKASI = false;
                PreparedStatement perintah = this.koneksidb.prepareStatement(sqlUbah);
                perintah.setString(1, idTagihan);
                perintah.setInt(2, total);
                perintah.setInt(3, bayar);
                perintah.setInt(4, sisa);
                perintah.setInt(5, idBayar);
                int jumlah = perintah.executeUpdate();
                if (jumlah > 0) {
                    JOptionPane.showMessageDialog(null, "data berhasil diubah");
                } else {
                    JOptionPane.showMessageDialog(null, "data tidak ditemukan");
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    public void hapusBayar(int idBayar) {
        try {
            String sqlHapus = "delete from bayar where id_bayar = ?";
            PreparedStatement perintah = this.koneksidb.prepareStatement(sqlHapus);
            perintah.setInt(1, idBayar);
            int jumlah = perintah.executeUpdate();
            if (jumlah > 0) {
                JOptionPane.showMessageDialog(null, "data berhasil dihapus");
            } else {
                JOptionPane.showMessageDialog(null, "data tidak ditemukan");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
    }

    private void isiVarBayar(ResultSet data) throws SQLException {
        this.VAR_ID_BAYAR = data.getString("id_bayar");
        this.VAR_ID_TAGIHAN_BAYAR = data.getString("id_tagihan");
        this.VAR_TOTAL = data.getString("Total");
        this.VAR_BAYAR = data.getString("Bayar");
        this.VAR_SISA = data.getString("Sisa");
    }
}