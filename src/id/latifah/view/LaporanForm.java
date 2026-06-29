package id.latifah.view;

import id.latifah.config.DatabaseConfig;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Form Laporan — menampilkan semua transaksi dari view laporan_penjualan.
 *
 * @author Ai Latipah (2113251034)
 */
public class LaporanForm extends javax.swing.JFrame {

    Connection con;
    Statement st;
    ResultSet rs;

    public LaporanForm() {
        initComponents();
        refreshLaporan();
        mainPanel.setPreferredSize(new Dimension(950, 550));
        this.setLayout(new GridBagLayout());
        this.add(mainPanel, new GridBagConstraints());
        this.setSize(new Dimension(1000, 620));
        this.setVisible(true);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void refreshLaporan() {
        try {
            con = DatabaseConfig.getConnection();
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM laporan_penjualan ORDER BY tanggal DESC, no_transaksi");
            DefaultTableModel model = (DefaultTableModel) tableLaporan.getModel();
            model.setRowCount(0);
            int totalKeseluruhan = 0;
            while (rs.next()) {
                int sub = rs.getInt("subtotal");
                totalKeseluruhan += sub;
                model.addRow(new Object[]{rs.getString("no_transaksi"), rs.getString("tanggal"),
                    rs.getString("kode_pelanggan"), rs.getString("nama_pelanggan"),
                    rs.getString("kode_barang"), rs.getString("nama_barang"),
                    rs.getString("kategori"), rs.getInt("jumlah"), "Rp " + rs.getInt("harga_satuan"), "Rp " + sub});
            }
            lbGrandTotal.setText("Total Pendapatan: Rp " + totalKeseluruhan);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat laporan: " + ex.getMessage());
        }
    }

    private void cariLaporan() {
        try {
            String kw = txtCari.getText().trim();
            con = DatabaseConfig.getConnection();
            st = con.createStatement();
            String sql = "SELECT * FROM laporan_penjualan WHERE no_transaksi LIKE '%" + kw + "%' OR nama_pelanggan LIKE '%" + kw + "%' ORDER BY tanggal DESC";
            rs = st.executeQuery(sql);
            DefaultTableModel model = (DefaultTableModel) tableLaporan.getModel();
            model.setRowCount(0);
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString("no_transaksi"), rs.getString("tanggal"),
                    rs.getString("kode_pelanggan"), rs.getString("nama_pelanggan"),
                    rs.getString("kode_barang"), rs.getString("nama_barang"),
                    rs.getString("kategori"), rs.getInt("jumlah"), "Rp " + rs.getInt("harga_satuan"), "Rp " + rs.getInt("subtotal")});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal mencari: " + ex.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableLaporan = new javax.swing.JTable();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        lbGrandTotal = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Laporan Penjualan");
        setMinimumSize(new java.awt.Dimension(1000, 620));

        mainPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        mainPanel.setMinimumSize(new java.awt.Dimension(950, 550));
        mainPanel.setPreferredSize(new java.awt.Dimension(950, 550));

        jLabelTitle.setFont(new java.awt.Font("Tahoma", 1, 14));
        jLabelTitle.setText("Laporan Penjualan");

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKembaliActionPerformed(evt);
            }
        });

        tableLaporan.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{},
            new String[]{"No Transaksi", "Tanggal", "Kode Plg", "Nama Pelanggan", "Kode Brg", "Nama Barang", "Kategori", "Jml", "Harga", "Subtotal"}
        ) {
            boolean[] canEdit = new boolean[]{false, false, false, false, false, false, false, false, false, false};
            public boolean isCellEditable(int r, int c) { return canEdit[c]; }
        });
        jScrollPane1.setViewportView(tableLaporan);

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });
        btnRefresh.setText("Refresh");
        btnRefresh.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRefreshActionPerformed(evt);
            }
        });

        lbGrandTotal.setFont(new java.awt.Font("Tahoma", 1, 14));
        lbGrandTotal.setText("Total Pendapatan: Rp 0");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup().addContainerGap().addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(mainPanelLayout.createSequentialGroup().addComponent(jLabelTitle).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btnKembali))
                .addComponent(jScrollPane1)
                .addGroup(mainPanelLayout.createSequentialGroup().addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnCari).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnRefresh).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(lbGrandTotal)))
            .addContainerGap()));
        mainPanelLayout.setVerticalGroup(mainPanelLayout.createSequentialGroup().addContainerGap()
            .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabelTitle).addComponent(btnKembali))
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 430, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btnCari).addComponent(btnRefresh).addComponent(lbGrandTotal))
            .addContainerGap());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKembaliActionPerformed
        dispose();
    }//GEN-LAST:event_btnKembaliActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        cariLaporan();
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        refreshLaporan();
    }//GEN-LAST:event_btnRefreshActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JButton btnKembali;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableLaporan;
    private javax.swing.JTextField txtCari;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JLabel lbGrandTotal;
    // End of variables declaration//GEN-END:variables
}
