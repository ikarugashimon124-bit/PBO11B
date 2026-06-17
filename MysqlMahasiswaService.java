package jdbc.service;

import jdbc.model.Mahasiswa;
import jdbc.utilities.MysqlUtility;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MysqlMahasiswaService – operasi CRUD tabel mahasiswa
 * @author mahasiswa
 */
public class MysqlMahasiswaService {

    private Connection conn;

    // Constructor
    public MysqlMahasiswaService() {
        try {
            conn = MysqlUtility.getConnection();
            System.out.println("[DB] Koneksi berhasil: " + conn.getCatalog());
        } catch (SQLException e) {
            System.err.println("[DB] Gagal koneksi: " + e.getMessage());
        }
    }

    /** Membuat objek mahasiswa ...4 lines */
    public Mahasiswa makeMhsObject() {
        return new Mahasiswa();
    }

    /** Menambahkan data mahasiswa ...3 lines */
    public void add(Mahasiswa mhs) {
        String sql = "INSERT INTO mahasiswa (nama) VALUES (?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mhs.getNama());
            ps.executeUpdate();
            System.out.println("[ADD] '" + mhs.getNama() + "' ditambahkan.");
        } catch (SQLException e) {
            System.err.println("[ADD] Error: " + e.getMessage());
        }
    }

    /** Update data mahasiswa ...4 lines */
    public void update(Mahasiswa mhs) {
        String sql = "UPDATE mahasiswa SET nama = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, mhs.getNama());
            ps.setInt(2, mhs.getId());
            ps.executeUpdate();
            System.out.println("[UPDATE] ID=" + mhs.getId() + " → '" + mhs.getNama() + "'.");
        } catch (SQLException e) {
            System.err.println("[UPDATE] Error: " + e.getMessage());
        }
    }

    /** Delete data mahasiswa sesuai id ...5 lines */
    public void delete(int id) {
        String sql = "DELETE FROM mahasiswa WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("[DELETE] ID=" + id + " dihapus.");
        } catch (SQLException e) {
            System.err.println("[DELETE] Error: " + e.getMessage());
        }
    }

    /** Ambil mahasiswa sesuai id ...6 lines */
    public Mahasiswa getById(int id) {
        String sql = "SELECT * FROM mahasiswa WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Mahasiswa(rs.getInt("id"), rs.getString("nama"));
            }
        } catch (SQLException e) {
            System.err.println("[GET_BY_ID] Error: " + e.getMessage());
        }
        return null;
    }

    /** Ambil semua isi tabel mahasiswa ...5 lines */
    public List<Mahasiswa> getAll() {
        List<Mahasiswa> list = new ArrayList<>();
        String sql = "SELECT * FROM mahasiswa ORDER BY id";
        try (Statement st  = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Mahasiswa(rs.getInt("id"), rs.getString("nama")));
            }
        } catch (SQLException e) {
            System.err.println("[GET_ALL] Error: " + e.getMessage());
        }
        return list;
    }

    /** Reset indeks tabel mahasiswa ke 1 ...3 lines */
    public void indexReset() {
        if (isEmpty()) {
            try (Statement st = conn.createStatement()) {
                st.executeUpdate("ALTER TABLE mahasiswa AUTO_INCREMENT = 1");
                System.out.println("[RESET] AUTO_INCREMENT di-reset ke 1.");
            } catch (SQLException e) {
                System.err.println("[RESET] Error: " + e.getMessage());
            }
        } else {
            System.out.println("[RESET] Tabel tidak kosong, tidak bisa reset.");
        }
    }

    /** Memeriksa apakah tabel kosong ...5 lines */
    public boolean isEmpty() {
        String sql = "SELECT COUNT(*) AS total FROM mahasiswa";
        try (Statement st  = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("total") == 0;
        } catch (SQLException e) {
            System.err.println("[IS_EMPTY] Error: " + e.getMessage());
        }
        return true;
    }

    /** Menutup koneksi ke DB ...3 lines */
    public void closeConnection() {
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
                System.out.println("[DB] Koneksi ditutup.");
            }
        } catch (SQLException e) {
            System.err.println("[CLOSE] Error: " + e.getMessage());
        }
    }
}
