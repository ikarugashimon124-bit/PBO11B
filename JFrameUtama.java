package jdbc.program;

import jdbc.model.Mahasiswa;
import jdbc.service.MysqlMahasiswaService;

import java.util.List;
import javax.swing.table.DefaultTableModel;

/**
 * Praktikum 10 – Akses Basis Data
 * JFrameUtama: GUI antarmuka CRUD Mahasiswa via JDBC + MySQL  ← PENUGASAN
 *
 * Cara pakai:
 *   CREATE → isi "nama:" → klik Tambahkan → klik Ambil Semua Data
 *   READ   → klik Ambil Semua Data
 *   UPDATE → klik baris tabel → ubah nama di field Edit → klik Edit
 *   DELETE → klik baris tabel → klik Hapus
 *
 * @author mahasiswa
 */
public class JFrameUtama extends javax.swing.JFrame {

    private MysqlMahasiswaService service;

    /**
     * Creates new form JFrameUtama
     */
    public JFrameUtama() {
        service = new MysqlMahasiswaService();
        initComponents();
        // Klik baris tabel → isi otomatis field edit & hapus
        jTableMahasiswa.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = jTableMahasiswa.getSelectedRow();
                if (row < 0) return;
                String id   = tableModel.getValueAt(row, 0).toString();
                String nama = tableModel.getValueAt(row, 1).toString();
                jTextFieldEditId.setText(id);
                jTextFieldEditNama.setText(nama);
                jTextFieldHapusId.setText(id);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">
    private void initComponents() {

        jScrollPane1        = new javax.swing.JScrollPane();
        jTableMahasiswa     = new javax.swing.JTable();
        jLabelTitle         = new javax.swing.JLabel();
        jButtonAmbilSemua   = new javax.swing.JButton();
        jLabelNama          = new javax.swing.JLabel();
        jTextFieldNama      = new javax.swing.JTextField();
        jButtonTambahkan    = new javax.swing.JButton();
        jSeparator1         = new javax.swing.JSeparator();
        jTextFieldEditId    = new javax.swing.JTextField();
        jTextFieldEditNama  = new javax.swing.JTextField();
        jButtonEdit         = new javax.swing.JButton();
        jTextFieldHapusId   = new javax.swing.JTextField();
        jButtonHapus        = new javax.swing.JButton();
        jSeparator2         = new javax.swing.JSeparator();
        jButtonResetIndeks  = new javax.swing.JButton();
        jLabelIndexInfo     = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Kelola Data Mahasiswa – JDBC MySQL");

        // ── Tabel ─────────────────────────────────────────────────────
        tableModel = new DefaultTableModel(new String[]{"ID", "NAMA"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) { return false; }
        };
        jTableMahasiswa.setModel(tableModel);
        jTableMahasiswa.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jTableMahasiswa.getColumnModel().getColumn(0).setPreferredWidth(45);
        jTableMahasiswa.getColumnModel().getColumn(1).setPreferredWidth(190);
        jTableMahasiswa.setRowHeight(22);
        jTableMahasiswa.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jTableMahasiswa);

        // ── Komponen kanan ────────────────────────────────────────────
        jLabelTitle.setFont(new java.awt.Font("Tahoma", 1, 13));
        jLabelTitle.setText("Kelola Data Mahasiswa");

        jButtonAmbilSemua.setText("Ambil Semua Data");
        jButtonAmbilSemua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonAmbilSemuaActionPerformed(evt);
            }
        });

        jLabelNama.setText("nama :");

        jButtonTambahkan.setText("Tambahkan");
        jButtonTambahkan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonTambahkanActionPerformed(evt);
            }
        });

        jTextFieldEditId.setColumns(5);
        jTextFieldEditNama.setColumns(12);

        jButtonEdit.setText("Edit");
        jButtonEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonEditActionPerformed(evt);
            }
        });

        jTextFieldHapusId.setColumns(5);

        jButtonHapus.setText("Hapus");
        jButtonHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonHapusActionPerformed(evt);
            }
        });

        jButtonResetIndeks.setText("Reset Indeks");
        jButtonResetIndeks.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonResetIndeksActionPerformed(evt);
            }
        });

        jLabelIndexInfo.setText("Index di reset ke 0");

        // ── GroupLayout ───────────────────────────────────────────────
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                // Tabel di kiri
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 255,
                        javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                // Panel kontrol di kanan
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelTitle)
                    .addComponent(jButtonAmbilSemua)
                    .addComponent(jLabelNama)
                    .addComponent(jTextFieldNama, javax.swing.GroupLayout.PREFERRED_SIZE, 200,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonTambahkan)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 250,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextFieldEditId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldEditNama, javax.swing.GroupLayout.PREFERRED_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonEdit))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jTextFieldHapusId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonHapus))
                    .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 250,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonResetIndeks)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelIndexInfo)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 380,
                            javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelTitle)
                        .addGap(10, 10, 10)
                        .addComponent(jButtonAmbilSemua)
                        .addGap(10, 10, 10)
                        .addComponent(jLabelNama)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldNama, javax.swing.GroupLayout.PREFERRED_SIZE,
                                javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonTambahkan)
                        .addGap(10, 10, 10)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 4,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextFieldEditId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                    javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldEditNama, javax.swing.GroupLayout.PREFERRED_SIZE,
                                    javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonEdit))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextFieldHapusId, javax.swing.GroupLayout.PREFERRED_SIZE,
                                    javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButtonHapus))
                        .addGap(10, 10, 10)
                        .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 4,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButtonResetIndeks)
                            .addComponent(jLabelIndexInfo))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>

    // ── Event handlers ────────────────────────────────────────────────

    private void jButtonAmbilSemuaActionPerformed(java.awt.event.ActionEvent evt) {
        refreshTable();
    }

    private void jButtonTambahkanActionPerformed(java.awt.event.ActionEvent evt) {
        String nama = jTextFieldNama.getText().trim();
        if (nama.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Nama tidak boleh kosong!", "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        service.add(new Mahasiswa(nama));
        refreshTable();
    }

    private void jButtonEditActionPerformed(java.awt.event.ActionEvent evt) {
        String idTxt = jTextFieldEditId.getText().trim();
        String nama  = jTextFieldEditNama.getText().trim();
        if (idTxt.isEmpty() || nama.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "ID dan Nama harus diisi!", "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int id = Integer.parseInt(idTxt);
            service.update(new Mahasiswa(id, nama));
            refreshTable();
            jTextFieldEditId.setText("");
            jTextFieldEditNama.setText("");
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "ID harus berupa angka!", "Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButtonHapusActionPerformed(java.awt.event.ActionEvent evt) {
        String idTxt = jTextFieldHapusId.getText().trim();
        if (idTxt.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "ID tidak boleh kosong!", "Peringatan",
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            int id  = Integer.parseInt(idTxt);
            int ok  = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Hapus mahasiswa ID = " + id + "?", "Konfirmasi Hapus",
                    javax.swing.JOptionPane.YES_NO_OPTION);
            if (ok == javax.swing.JOptionPane.YES_OPTION) {
                service.delete(id);
                refreshTable();
                jTextFieldHapusId.setText("");
                jTextFieldEditId.setText("");
                jTextFieldEditNama.setText("");
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "ID harus berupa angka!", "Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButtonResetIndeksActionPerformed(java.awt.event.ActionEvent evt) {
        service.indexReset();
        jLabelIndexInfo.setText("Index di reset ke 0");
        javax.swing.JOptionPane.showMessageDialog(this,
                "AUTO_INCREMENT di-reset!\n(Hanya berhasil jika tabel kosong)",
                "Reset Indeks", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }

    // ── Helper ───────────────────────────────────────────────────────
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Mahasiswa> list = service.getAll();
        for (Mahasiswa mhs : list) {
            tableModel.addRow(new Object[]{ mhs.getId(), mhs.getNama() });
        }
    }

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException |
                 IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(JFrameUtama.class.getName())
                    .log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(() -> new JFrameUtama().setVisible(true));
    }

    // Variables declaration - do not modify
    private javax.swing.JButton         jButtonAmbilSemua;
    private javax.swing.JButton         jButtonEdit;
    private javax.swing.JButton         jButtonHapus;
    private javax.swing.JButton         jButtonResetIndeks;
    private javax.swing.JButton         jButtonTambahkan;
    private javax.swing.JLabel          jLabelIndexInfo;
    private javax.swing.JLabel          jLabelNama;
    private javax.swing.JLabel          jLabelTitle;
    private javax.swing.JScrollPane     jScrollPane1;
    private javax.swing.JSeparator      jSeparator1;
    private javax.swing.JSeparator      jSeparator2;
    private javax.swing.JTable          jTableMahasiswa;
    private javax.swing.JTextField      jTextFieldEditId;
    private javax.swing.JTextField      jTextFieldEditNama;
    private javax.swing.JTextField      jTextFieldHapusId;
    private javax.swing.JTextField      jTextFieldNama;
    private DefaultTableModel           tableModel;
    // End of variables declaration
}
