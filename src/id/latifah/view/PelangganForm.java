package id.latifah.view;

import id.latifah.config.DatabaseConfig;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Form Data Pelanggan — CRUD (Create, Read, Update, Delete).
 *
 * @author Ai Latipah (2113251034)
 */
public class PelangganForm extends javax.swing.JFrame {

    Connection con;
    Statement st;
    ResultSet rs;

    public PelangganForm() {
        initComponents();
        refreshPelanggan();
        mainPanel.setPreferredSize(new Dimension(850, 550));
        this.setLayout(new GridBagLayout());
        this.add(mainPanel, new GridBagConstraints());
        this.setSize(new Dimension(900, 620));
        this.setVisible(true);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void refreshPelanggan() {
        try {
            con = DatabaseConfig.getConnection();
            String sql = "SELECT * FROM pelanggan ORDER BY id_pelanggan DESC";
            st = con.createStatement();
            rs = st.executeQuery(sql);
            DefaultTableModel model = (DefaultTableModel) tablePelanggan.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString("id_pelanggan"), rs.getString("kode_pelanggan"),
                    rs.getString("nama_pelanggan"), rs.getString("alamat"), rs.getString("no_telp")});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePelanggan = new javax.swing.JTable();
        keywordCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        jPanelTambah = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtTambahKode = new javax.swing.JTextField();
        txtTambahNama = new javax.swing.JTextField();
        txtTambahAlamat = new javax.swing.JTextField();
        txtTambahTelp = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        jPanelUbah = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtUbahKode = new javax.swing.JTextField();
        txtUbahNama = new javax.swing.JTextField();
        txtUbahAlamat = new javax.swing.JTextField();
        txtUbahTelp = new javax.swing.JTextField();
        btnUbah = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Data Pelanggan");
        setMinimumSize(new java.awt.Dimension(900, 620));

        mainPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        mainPanel.setMinimumSize(new java.awt.Dimension(850, 550));
        mainPanel.setPreferredSize(new java.awt.Dimension(850, 550));

        jLabelTitle.setFont(new java.awt.Font("Tahoma", 1, 14));
        jLabelTitle.setText("Data Pelanggan");

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(evt -> dispose());

        tablePelanggan.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][]{}, new String[]{"ID", "Kode", "Nama", "Alamat", "No Telp"}
        ) {
            boolean[] canEdit = new boolean[]{false, false, false, false, false};
            public boolean isCellEditable(int r, int c) { return canEdit[c]; }
        });
        tablePelanggan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tablePelanggan.getSelectedRow();
                if (row >= 0) {
                    txtUbahKode.setText(tablePelanggan.getValueAt(row, 1).toString());
                    txtUbahNama.setText(tablePelanggan.getValueAt(row, 2).toString());
                    txtUbahAlamat.setText(tablePelanggan.getValueAt(row, 3).toString());
                    txtUbahTelp.setText(tablePelanggan.getValueAt(row, 4).toString());
                }
            }
        });
        jScrollPane1.setViewportView(tablePelanggan);

        btnCari.setText("Cari");
        btnCari.addActionListener(evt -> {
            try {
                String kw = keywordCari.getText().trim();
                con = DatabaseConfig.getConnection();
                String sql = "SELECT * FROM pelanggan WHERE nama_pelanggan LIKE '%" + kw + "%' OR kode_pelanggan LIKE '%" + kw + "%' ORDER BY id_pelanggan DESC";
                st = con.createStatement();
                rs = st.executeQuery(sql);
                DefaultTableModel m = (DefaultTableModel) tablePelanggan.getModel();
                m.setRowCount(0);
                while (rs.next()) m.addRow(new Object[]{rs.getString("id_pelanggan"), rs.getString("kode_pelanggan"),
                    rs.getString("nama_pelanggan"), rs.getString("alamat"), rs.getString("no_telp")});
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage()); }
        });

        jPanelTambah.setBorder(javax.swing.BorderFactory.createTitledBorder("Tambah"));
        jLabel1.setText("Kode"); jLabel2.setText("Nama"); jLabel3.setText("Alamat"); jLabel4.setText("No Telp");
        btnTambah.setText("Tambah");
        btnTambah.addActionListener(evt -> {
            try {
                String sql = "INSERT INTO pelanggan (kode_pelanggan, nama_pelanggan, alamat, no_telp) VALUES (?,?,?,?)";
                con = DatabaseConfig.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, txtTambahKode.getText()); ps.setString(2, txtTambahNama.getText());
                ps.setString(3, txtTambahAlamat.getText()); ps.setString(4, txtTambahTelp.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data berhasil ditambah!");
                txtTambahKode.setText(""); txtTambahNama.setText(""); txtTambahAlamat.setText(""); txtTambahTelp.setText("");
                refreshPelanggan();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage()); }
        });

        javax.swing.GroupLayout jPanelTambahLayout = new javax.swing.GroupLayout(jPanelTambah);
        jPanelTambah.setLayout(jPanelTambahLayout);
        jPanelTambahLayout.setHorizontalGroup(
            jPanelTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTambahLayout.createSequentialGroup().addContainerGap()
                .addGroup(jPanelTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1).addComponent(jLabel2).addComponent(jLabel3).addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanelTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTambahKode, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(txtTambahNama, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(txtTambahAlamat, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(txtTambahTelp, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTambahLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btnTambah).addContainerGap())
        );
        jPanelTambahLayout.setVerticalGroup(
            jPanelTambahLayout.createSequentialGroup().addContainerGap()
                .addGroup(jPanelTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(txtTambahKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(txtTambahNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel3).addComponent(txtTambahAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel4).addComponent(txtTambahTelp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(btnTambah)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanelUbah.setBorder(javax.swing.BorderFactory.createTitledBorder("Ubah"));
        jLabel6.setText("Kode"); jLabel7.setText("Nama"); jLabel8.setText("Alamat"); jLabel9.setText("No Telp");
        jLabel11.setText("Klik baris di tabel untuk mengisi");
        btnUbah.setText("Ubah");
        btnUbah.addActionListener(evt -> {
            try {
                int row = tablePelanggan.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data!"); return; }
                String id = tablePelanggan.getValueAt(row, 0).toString();
                String sql = "UPDATE pelanggan SET kode_pelanggan=?, nama_pelanggan=?, alamat=?, no_telp=? WHERE id_pelanggan=?";
                con = DatabaseConfig.getConnection();
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, txtUbahKode.getText()); ps.setString(2, txtUbahNama.getText());
                ps.setString(3, txtUbahAlamat.getText()); ps.setString(4, txtUbahTelp.getText());
                ps.setString(5, id); ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data berhasil diubah!"); refreshPelanggan();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage()); }
        });
        btnHapus.setText("Hapus");
        btnHapus.addActionListener(evt -> {
            try {
                int row = tablePelanggan.getSelectedRow();
                if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih data!"); return; }
                if (JOptionPane.showConfirmDialog(this, "Yakin hapus?", "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) return;
                String id = tablePelanggan.getValueAt(row, 0).toString();
                con = DatabaseConfig.getConnection();
                PreparedStatement ps = con.prepareStatement("DELETE FROM pelanggan WHERE id_pelanggan=?");
                ps.setString(1, id); ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Data berhasil dihapus!"); refreshPelanggan();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage()); }
        });

        javax.swing.GroupLayout jPanelUbahLayout = new javax.swing.GroupLayout(jPanelUbah);
        jPanelUbah.setLayout(jPanelUbahLayout);
        jPanelUbahLayout.setHorizontalGroup(
            jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelUbahLayout.createSequentialGroup().addContainerGap()
                .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addGroup(jPanelUbahLayout.createSequentialGroup()
                        .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jLabel6).addComponent(jLabel7).addComponent(jLabel8).addComponent(jLabel9))
                        .addGap(18, 18, 18)
                        .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtUbahKode, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE).addComponent(txtUbahNama, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                            .addComponent(txtUbahAlamat, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE).addComponent(txtUbahTelp, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelUbahLayout.createSequentialGroup().addComponent(btnHapus).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnUbah)))
                .addContainerGap())
        );
        jPanelUbahLayout.setVerticalGroup(
            jPanelUbahLayout.createSequentialGroup().addComponent(jLabel11).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel6).addComponent(txtUbahKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel7).addComponent(txtUbahNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel8).addComponent(txtUbahAlamat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel9).addComponent(txtUbahTelp, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelUbahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(btnHapus).addComponent(btnUbah))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup().addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup().addComponent(jLabelTitle).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btnKembali))
                    .addComponent(jScrollPane1)
                    .addGroup(mainPanelLayout.createSequentialGroup().addComponent(keywordCari, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnCari))
                    .addGroup(mainPanelLayout.createSequentialGroup().addComponent(jPanelTambah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanelUbah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup().addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabelTitle).addComponent(btnKembali))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(keywordCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btnCari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanelTambah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jPanelUbah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 850, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JButton btnKembali;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePelanggan;
    private javax.swing.JTextField keywordCari;
    private javax.swing.JButton btnCari;
    private javax.swing.JPanel jPanelTambah;
    private javax.swing.JLabel jLabel1, jLabel2, jLabel3, jLabel4;
    private javax.swing.JTextField txtTambahKode, txtTambahNama, txtTambahAlamat, txtTambahTelp;
    private javax.swing.JButton btnTambah;
    private javax.swing.JPanel jPanelUbah;
    private javax.swing.JLabel jLabel6, jLabel7, jLabel8, jLabel9, jLabel11;
    private javax.swing.JTextField txtUbahKode, txtUbahNama, txtUbahAlamat, txtUbahTelp;
    private javax.swing.JButton btnUbah, btnHapus;
    // End of variables declaration//GEN-END:variables
}
