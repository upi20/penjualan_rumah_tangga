package id.latifah.view;

import id.latifah.config.DatabaseConfig;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Form Transaksi — pilih pelanggan, pilih barang, hitung total otomatis, simpan.
 *
 * @author Ai Latipah (2113251034)
 */
public class TransaksiForm extends javax.swing.JFrame {

    Connection con;
    Statement st;
    ResultSet rs;
    String idPelangganTerpilih = "";
    int grandTotal = 0;

    public TransaksiForm() {
        initComponents();
        // Set column widths agar ID tidak terlalu lebar
        tablePelanggan.getColumnModel().getColumn(0).setPreferredWidth(30);
        tablePelanggan.getColumnModel().getColumn(0).setMaxWidth(50);
        tableBarang.getColumnModel().getColumn(0).setPreferredWidth(30);
        tableBarang.getColumnModel().getColumn(0).setMaxWidth(50);
        tableCart.getColumnModel().getColumn(0).setPreferredWidth(30);
        tableCart.getColumnModel().getColumn(0).setMaxWidth(50);
        refreshPelanggan();
        refreshBarang();
        mainPanel.setPreferredSize(new Dimension(950, 650));
        this.setLayout(new GridBagLayout());
        this.add(mainPanel, new GridBagConstraints());
        this.setSize(new Dimension(1000, 720));
        this.setVisible(true);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
    }

    private void refreshPelanggan() {
        try {
            con = DatabaseConfig.getConnection();
            st = con.createStatement();
            rs = st.executeQuery("SELECT id_pelanggan, kode_pelanggan, nama_pelanggan FROM pelanggan ORDER BY nama_pelanggan");
            DefaultTableModel m = (DefaultTableModel) tablePelanggan.getModel();
            m.setRowCount(0);
            while (rs.next()) m.addRow(new Object[]{rs.getString("id_pelanggan"), rs.getString("kode_pelanggan"), rs.getString("nama_pelanggan")});
        } catch (Exception ex) { /* ignore */ }
    }

    private void refreshBarang() {
        try {
            con = DatabaseConfig.getConnection();
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM barang ORDER BY nama_barang");
            DefaultTableModel m = (DefaultTableModel) tableBarang.getModel();
            m.setRowCount(0);
            while (rs.next()) {
                double h = rs.getDouble("harga");
                String hargaStr = (h == Math.floor(h)) ? String.valueOf((int) h) : String.valueOf(h);
                m.addRow(new Object[]{rs.getString("id_barang"), rs.getString("kode_barang"),
                    rs.getString("nama_barang"), "Rp " + hargaStr, rs.getString("stok")});
            }
        } catch (Exception ex) { /* ignore */ }
    }

    private void hitungTotal() {
        DefaultTableModel cart = (DefaultTableModel) tableCart.getModel();
        int total = 0;
        for (int i = 0; i < cart.getRowCount(); i++) {
            total += Integer.parseInt(cart.getValueAt(i, 3).toString());
        }
        grandTotal = total;
        lbTotal.setText("Rp " + total);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        btnKembali = new javax.swing.JButton();
        jPanelPelanggan = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePelanggan = new javax.swing.JTable();
        lbPelanggan = new javax.swing.JLabel();
        jPanelBarang = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableBarang = new javax.swing.JTable();
        txtJumlah = new javax.swing.JTextField();
        btnTambahCart = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jPanelCart = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableCart = new javax.swing.JTable();
        btnHapusCart = new javax.swing.JButton();
        jPanelTotal = new javax.swing.JPanel();
        lbTotal = new javax.swing.JLabel();
        btnSimpan = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        txtNoTransaksi = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Transaksi");
        setMinimumSize(new java.awt.Dimension(1000, 720));

        mainPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        mainPanel.setMinimumSize(new java.awt.Dimension(950, 650));
        mainPanel.setPreferredSize(new java.awt.Dimension(950, 650));

        jLabelTitle.setFont(new java.awt.Font("Tahoma", 1, 14));
        jLabelTitle.setText("Transaksi Penjualan");

        btnKembali.setText("Kembali");
        btnKembali.addActionListener(evt -> dispose());

        jPanelPelanggan.setBorder(javax.swing.BorderFactory.createTitledBorder("Pilih Pelanggan"));
        tablePelanggan.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"ID", "Kode", "Nama"}){
            boolean[] canEdit = new boolean[]{false, false, false};
            public boolean isCellEditable(int r, int c) { return canEdit[c]; }
        });
        tablePelanggan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tablePelanggan.getSelectedRow();
                if (row >= 0) {
                    idPelangganTerpilih = tablePelanggan.getValueAt(row, 0).toString();
                    lbPelanggan.setText("Pelanggan: " + tablePelanggan.getValueAt(row, 2));
                }
            }
        });
        jScrollPane1.setViewportView(tablePelanggan);
        javax.swing.GroupLayout jPanelPelangganLayout = new javax.swing.GroupLayout(jPanelPelanggan);
        jPanelPelanggan.setLayout(jPanelPelangganLayout);
        jPanelPelangganLayout.setHorizontalGroup(jPanelPelangganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 280, Short.MAX_VALUE));
        jPanelPelangganLayout.setVerticalGroup(jPanelPelangganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE));

        jPanelBarang.setBorder(javax.swing.BorderFactory.createTitledBorder("Pilih Barang"));
        tableBarang.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"ID", "Kode", "Nama", "Harga", "Stok"}){
            boolean[] canEdit = new boolean[]{false, false, false, false, false};
            public boolean isCellEditable(int r, int c) { return canEdit[c]; }
        });
        jScrollPane2.setViewportView(tableBarang);

        jLabel1.setText("Jumlah:");
        txtJumlah.setText("1");
        btnTambahCart.setText("Tambah ke Cart");
        btnTambahCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahCartActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanelBarangLayout = new javax.swing.GroupLayout(jPanelBarang);
        jPanelBarang.setLayout(jPanelBarangLayout);
        jPanelBarangLayout.setHorizontalGroup(jPanelBarangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2)
            .addGroup(jPanelBarangLayout.createSequentialGroup().addContainerGap().addComponent(jLabel1).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnTambahCart).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanelBarangLayout.setVerticalGroup(jPanelBarangLayout.createSequentialGroup().addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addGroup(jPanelBarangLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel1).addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btnTambahCart)));

        jPanelCart.setBorder(javax.swing.BorderFactory.createTitledBorder("Keranjang"));
        tableCart.setModel(new javax.swing.table.DefaultTableModel(new Object[][]{}, new String[]{"ID Barang", "Nama Barang", "Jumlah", "Subtotal"}){
            boolean[] canEdit = new boolean[]{false, false, false, false};
            public boolean isCellEditable(int r, int c) { return canEdit[c]; }
        });
        jScrollPane3.setViewportView(tableCart);
        btnHapusCart.setText("Hapus Item");
        btnHapusCart.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusCartActionPerformed(evt);
            }
        });

        jPanelTotal.setBorder(javax.swing.BorderFactory.createTitledBorder("Total"));
        lbTotal.setFont(new java.awt.Font("Tahoma", 1, 18));
        lbTotal.setText("Rp 0");
        btnSimpan.setText("Simpan Transaksi");
        btnSimpan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSimpanActionPerformed(evt);
            }
        });
        btnReset.setText("Reset");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
            }
        });
        jLabel2.setText("No Transaksi:");
        txtNoTransaksi.setText("TRX" + new SimpleDateFormat("yyMMddHHmm").format(new Date()));

        javax.swing.GroupLayout jPanelTotalLayout = new javax.swing.GroupLayout(jPanelTotal);
        jPanelTotal.setLayout(jPanelTotalLayout);
        jPanelTotalLayout.setHorizontalGroup(jPanelTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTotalLayout.createSequentialGroup().addContainerGap().addGroup(jPanelTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(lbTotal).addGroup(jPanelTotalLayout.createSequentialGroup().addComponent(btnSimpan).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(btnReset)).addGroup(jPanelTotalLayout.createSequentialGroup().addComponent(jLabel2).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(txtNoTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanelTotalLayout.setVerticalGroup(jPanelTotalLayout.createSequentialGroup().addContainerGap().addGroup(jPanelTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(txtNoTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(lbTotal).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addGroup(jPanelTotalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(btnSimpan).addComponent(btnReset)).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));

        javax.swing.GroupLayout jPanelCartLayout = new javax.swing.GroupLayout(jPanelCart);
        jPanelCart.setLayout(jPanelCartLayout);
        jPanelCartLayout.setHorizontalGroup(jPanelCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3)
            .addGroup(jPanelCartLayout.createSequentialGroup().addContainerGap()
                .addComponent(btnHapusCart)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanelTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap()));
        jPanelCartLayout.setVerticalGroup(jPanelCartLayout.createSequentialGroup()
            .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
            .addGroup(jPanelCartLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(btnHapusCart)
                .addComponent(jPanelTotal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addContainerGap());

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup().addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    // Title row
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(jLabelTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKembali)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbPelanggan))
                    // Row 2: Pelanggan 50% | Barang 50%
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(jPanelPelanggan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanelBarang, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    // Row 3: Cart full width
                    .addComponent(jPanelCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap()));
        mainPanelLayout.setVerticalGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup().addContainerGap()
                // Title
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTitle).addComponent(btnKembali).addComponent(lbPelanggan))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                // Pelanggan | Barang (same height)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanelPelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanelBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                // Cart fills remaining
                .addComponent(jPanelCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap()));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 950, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addContainerGap().addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahCartActionPerformed
        int row = tableBarang.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Pilih barang!"); return; }
        int stok = Integer.parseInt(tableBarang.getValueAt(row, 4).toString());
        int jml = Integer.parseInt(txtJumlah.getText());
        if (jml > stok) { JOptionPane.showMessageDialog(this, "Stok tidak cukup! (tersedia: " + stok + ")"); return; }
        String hargaStr = tableBarang.getValueAt(row, 3).toString().replace("Rp ", "").trim();
        int harga = (int) Double.parseDouble(hargaStr);
        int subtotal = harga * jml;
        DefaultTableModel cart = (DefaultTableModel) tableCart.getModel();
        cart.addRow(new Object[]{tableBarang.getValueAt(row, 0), tableBarang.getValueAt(row, 2), jml, subtotal});
        hitungTotal();
    }//GEN-LAST:event_btnTambahCartActionPerformed

    private void btnHapusCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusCartActionPerformed
        int row = tableCart.getSelectedRow();
        if (row < 0) return;
        ((DefaultTableModel) tableCart.getModel()).removeRow(row);
        hitungTotal();
    }//GEN-LAST:event_btnHapusCartActionPerformed

    private void btnSimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSimpanActionPerformed
        simpanTransaksi();
    }//GEN-LAST:event_btnSimpanActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        ((DefaultTableModel) tableCart.getModel()).setRowCount(0);
        lbTotal.setText("Rp 0"); grandTotal = 0;
        idPelangganTerpilih = ""; lbPelanggan.setText("Pelanggan: -");
    }//GEN-LAST:event_btnResetActionPerformed

    private void simpanTransaksi() {
        if (idPelangganTerpilih.isEmpty()) { JOptionPane.showMessageDialog(this, "Pilih pelanggan!"); return; }
        DefaultTableModel cart = (DefaultTableModel) tableCart.getModel();
        if (cart.getRowCount() == 0) { JOptionPane.showMessageDialog(this, "Keranjang kosong!"); return; }
        try {
            con = DatabaseConfig.getConnection();
            con.setAutoCommit(false);
            String no = txtNoTransaksi.getText();
            PreparedStatement psTrans = con.prepareStatement("INSERT INTO transaksi (no_transaksi, id_pelanggan, tanggal, total) VALUES (?,?,NOW(),?)", Statement.RETURN_GENERATED_KEYS);
            psTrans.setString(1, no); psTrans.setString(2, idPelangganTerpilih); psTrans.setInt(3, grandTotal);
            psTrans.executeUpdate();
            ResultSet keys = psTrans.getGeneratedKeys();
            keys.next();
            int idTrans = keys.getInt(1);

            PreparedStatement psDet = con.prepareStatement("INSERT INTO detail_transaksi (id_transaksi, id_barang, jumlah, harga_satuan, subtotal) VALUES (?,?,?,?,?)");
            for (int i = 0; i < cart.getRowCount(); i++) {
                String idBarang = cart.getValueAt(i, 0).toString();
                int jml = Integer.parseInt(cart.getValueAt(i, 2).toString());
                int sub = Integer.parseInt(cart.getValueAt(i, 3).toString());
                int hargaSatuan = sub / jml;
                psDet.setInt(1, idTrans); psDet.setString(2, idBarang); psDet.setInt(3, jml);
                psDet.setInt(4, hargaSatuan); psDet.setInt(5, sub);
                psDet.executeUpdate();
                // kurangi stok
                con.createStatement().executeUpdate("UPDATE barang SET stok = stok - " + jml + " WHERE id_barang = " + idBarang);
            }
            con.commit();
            con.setAutoCommit(true);
            JOptionPane.showMessageDialog(this, "Transaksi berhasil disimpan!\nNo: " + no + "\nTotal: Rp " + grandTotal);
            cart.setRowCount(0); lbTotal.setText("Rp 0"); grandTotal = 0;
            idPelangganTerpilih = ""; lbPelanggan.setText("Pelanggan: -");
            txtNoTransaksi.setText("TRX" + new SimpleDateFormat("yyMMddHHmm").format(new Date()));
            refreshBarang();
        } catch (Exception ex) {
            try { con.rollback(); } catch (Exception ignored) {}
            JOptionPane.showMessageDialog(this, "Gagal simpan: " + ex.getMessage());
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JButton btnKembali;
    private javax.swing.JPanel jPanelPelanggan;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePelanggan;
    private javax.swing.JLabel lbPelanggan;
    private javax.swing.JPanel jPanelBarang;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tableBarang;
    private javax.swing.JTextField txtJumlah;
    private javax.swing.JButton btnTambahCart;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanelCart;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tableCart;
    private javax.swing.JButton btnHapusCart;
    private javax.swing.JPanel jPanelTotal;
    private javax.swing.JLabel lbTotal;
    private javax.swing.JButton btnSimpan;
    private javax.swing.JButton btnReset;
    private javax.swing.JTextField txtNoTransaksi;
    private javax.swing.JLabel jLabel2;
    // End of variables declaration//GEN-END:variables
}
