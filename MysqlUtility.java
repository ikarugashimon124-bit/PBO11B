package jdbc.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * MysqlUtility – koneksi ke database MySQL
 * Sesuaikan HOST, PORT, DATABASE, USER, PASSWORD dengan konfigurasi lokal Anda.
 * @author mahasiswa
 */
public class MysqlUtility {

    private static final String HOST     = "localhost";
    private static final String PORT     = "3306";
    private static final String DATABASE = "jdbc_mhs";
    private static final String USER     = "root";
    private static final String PASSWORD = "";   // ← sesuaikan

    private static final String URL =
        "jdbc:mysql://" + HOST + ":" + PORT + "/" + DATABASE
        + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
