package jdbc.model;

/**
 * Model class Mahasiswa
 * @author mahasiswa
 */
public class Mahasiswa {

    private int    id;
    private String nama;

    public Mahasiswa() {}

    public Mahasiswa(int id, String nama) {
        this.id   = id;
        this.nama = nama;
    }

    public Mahasiswa(String nama) {
        this.nama = nama;
    }

    public int    getId()           { return id;   }
    public void   setId(int id)     { this.id = id; }
    public String getNama()         { return nama; }
    public void   setNama(String n) { this.nama = n; }

    @Override
    public String toString() {
        return "Mahasiswa{id=" + id + ", nama='" + nama + "'}";
    }
}
