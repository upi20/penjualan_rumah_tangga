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

/**
 * Form Dashboard — tampil setelah login.
 * Menampilkan counter (barang, pelanggan, transaksi, pendapatan)
 * dan menu navigasi ke form lainnya.
 *
 * @author Ai Latipah (2113251034)
 */
public class DashboardForm extends javax.swing.JFrame {

    Connection con;
    Statement st;
    ResultSet rs;

    public DashboardForm() {
        initComponents();
        mainPanel.setPreferredSize(new Dimension(550, 400));
        this.setLayout(new GridBagLayout());
        this.add(mainPanel, new GridBagConstraints());
        this.setSize(new Dimension(800, 600));
        this.setVisible(true);
        this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        refreshDashboard();
    }

    // ===================== COUNTER =====================

    private void refreshDashboard() {
        try {
            con = DatabaseConfig.getConnection();
            st = con.createStatement();

            // Total Barang
            rs = st.executeQuery("SELECT COUNT(*) AS jml FROM barang");
            if (rs.next()) lbBarang.setText(rs.getString("jml"));

            // Total Pelanggan
            rs = st.executeQuery("SELECT COUNT(*) AS jml FROM pelanggan");
            if (rs.next()) lbPelanggan.setText(rs.getString("jml"));

            // Total Transaksi
            rs = st.executeQuery("SELECT COUNT(*) AS jml FROM transaksi");
            if (rs.next()) lbTransaksi.setText(rs.getString("jml"));

            // Total Pendapatan
            rs = st.executeQuery("SELECT COALESCE(SUM(total), 0) AS jml FROM transaksi");
            if (rs.next()) lbPendapatan.setText("Rp " + rs.getString("jml"));

        } catch (Exception ex) {
            JFrame jf = new JFrame();
            jf.setAlwaysOnTop(true);
            JOptionPane.showMessageDialog(jf, "Gagal memuat data: " + ex.getMessage());
        }
    }

    // ===================== GENERATED =====================

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        jLabelTitle = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        btnDashboard = new javax.swing.JButton();
        btnBarang = new javax.swing.JButton();
        btnPelanggan = new javax.swing.JButton();
        btnTransaksi = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        jPanelCounter = new javax.swing.JPanel();
        jLabelBarang = new javax.swing.JLabel();
        lbBarang = new javax.swing.JLabel();
        jLabelPelanggan = new javax.swing.JLabel();
        lbPelanggan = new javax.swing.JLabel();
        jLabelTransaksi = new javax.swing.JLabel();
        lbTransaksi = new javax.swing.JLabel();
        jLabelPendapatan = new javax.swing.JLabel();
        lbPendapatan = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard - Penjualan Alat Rumah Tangga");
        setMinimumSize(new java.awt.Dimension(620, 450));
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosed(java.awt.event.WindowEvent evt) {
                formWindowClosed(evt);
            }
        });

        mainPanel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        mainPanel.setMinimumSize(new java.awt.Dimension(550, 400));
        mainPanel.setPreferredSize(new java.awt.Dimension(550, 400));

        jLabelTitle.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jLabelTitle.setText("DASHBOARD PENJUALAN ALAT RUMAH TANGGA");

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        btnDashboard.setText("Dashboard");
        btnDashboard.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDashboardActionPerformed(evt);
            }
        });

        btnBarang.setText("Data Barang");
        btnBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBarangActionPerformed(evt);
            }
        });

        btnPelanggan.setText("Data Pelanggan");
        btnPelanggan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPelangganActionPerformed(evt);
            }
        });

        btnTransaksi.setText("Transaksi");
        btnTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTransaksiActionPerformed(evt);
            }
        });

        btnLaporan.setText("Laporan");
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        jPanelCounter.setBorder(javax.swing.BorderFactory.createTitledBorder("Ringkasan"));

        jLabelBarang.setText("Total Barang");

        lbBarang.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lbBarang.setText("0");

        jLabelPelanggan.setText("Total Pelanggan");

        lbPelanggan.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lbPelanggan.setText("0");

        jLabelTransaksi.setText("Total Transaksi");

        lbTransaksi.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lbTransaksi.setText("0");

        jLabelPendapatan.setText("Total Pendapatan");

        lbPendapatan.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        lbPendapatan.setText("0");

        javax.swing.GroupLayout jPanelCounterLayout = new javax.swing.GroupLayout(jPanelCounter);
        jPanelCounter.setLayout(jPanelCounterLayout);
        jPanelCounterLayout.setHorizontalGroup(
            jPanelCounterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCounterLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelCounterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelBarang)
                    .addComponent(lbBarang)
                    .addComponent(jLabelPelanggan)
                    .addComponent(lbPelanggan)
                    .addComponent(jLabelTransaksi)
                    .addComponent(lbTransaksi)
                    .addComponent(jLabelPendapatan)
                    .addComponent(lbPendapatan))
                .addContainerGap(127, Short.MAX_VALUE))
        );
        jPanelCounterLayout.setVerticalGroup(
            jPanelCounterLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelCounterLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelBarang)
                .addGap(1, 1, 1)
                .addComponent(lbBarang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelPelanggan)
                .addGap(3, 3, 3)
                .addComponent(lbPelanggan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelTransaksi)
                .addGap(3, 3, 3)
                .addComponent(lbTransaksi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelPendapatan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbPendapatan)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(jLabelTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(btnDashboard, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
                            .addComponent(btnBarang, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnPelanggan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnTransaksi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnLaporan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addComponent(jPanelCounter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelTitle)
                    .addComponent(btnLogout))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(btnDashboard, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnPelanggan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanelCounter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    // ===================== EVENT HANDLERS =====================

    private void formWindowClosed(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosed
        System.exit(0);
    }//GEN-LAST:event_formWindowClosed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginForm();
        dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnDashboardActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDashboardActionPerformed
        refreshDashboard();
    }//GEN-LAST:event_btnDashboardActionPerformed

    private void btnBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBarangActionPerformed
        new BarangForm();
    }//GEN-LAST:event_btnBarangActionPerformed

    private void btnPelangganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPelangganActionPerformed
        new PelangganForm();
    }//GEN-LAST:event_btnPelangganActionPerformed

    private void btnTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTransaksiActionPerformed
        new TransaksiForm();
    }//GEN-LAST:event_btnTransaksiActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        new LaporanForm();
    }//GEN-LAST:event_btnLaporanActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnDashboard;
    private javax.swing.JButton btnBarang;
    private javax.swing.JButton btnPelanggan;
    private javax.swing.JButton btnTransaksi;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JPanel jPanelCounter;
    private javax.swing.JLabel jLabelBarang;
    private javax.swing.JLabel lbBarang;
    private javax.swing.JLabel jLabelPelanggan;
    private javax.swing.JLabel lbPelanggan;
    private javax.swing.JLabel jLabelTransaksi;
    private javax.swing.JLabel lbTransaksi;
    private javax.swing.JLabel jLabelPendapatan;
    private javax.swing.JLabel lbPendapatan;
    // End of variables declaration//GEN-END:variables
}
