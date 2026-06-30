/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package nilaimahasiswa.view;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;
import nilaimahasiswa.config.DBConnection;

/**
 *
 * @author Mirai
 */
public class panelDashboard extends javax.swing.JPanel {

    private Dashboard dashboard;
    private static final Logger logger = Logger.getLogger(panelDashboard.class.getName());

    public void setDashboard(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    /**
     * Creates new form panelDashboard
     */
    public panelDashboard() {
        initComponents();
        loadStatistics();
        loadRecentGrades();
    }

    /**
     * Memuat statistik jumlah data dari database dan menampilkannya di label.
     */
    private void loadStatistics() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement stmt = conn.createStatement();

            // Total Mahasiswa
            ResultSet rsMhs = stmt.executeQuery("SELECT COUNT(*) FROM students");
            if (rsMhs.next()) {
                jLabelTotalMhs.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
                jLabelTotalMhs.setText(String.valueOf(rsMhs.getInt(1)));
            }

            // Total Dosen
            ResultSet rsDsn = stmt.executeQuery("SELECT COUNT(*) FROM dosen");
            if (rsDsn.next()) {
                jLabelTotalDsn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
                jLabelTotalDsn.setText(String.valueOf(rsDsn.getInt(1)));
            }

            // Total Mata Kuliah
            ResultSet rsMK = stmt.executeQuery("SELECT COUNT(*) FROM mata_kuliah");
            if (rsMK.next()) {
                jLabelTotalMK.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
                jLabelTotalMK.setText(String.valueOf(rsMK.getInt(1)));
            }

            // Total KRS
            ResultSet rsKRS = stmt.executeQuery("SELECT COUNT(*) FROM krs");
            if (rsKRS.next()) {
                jLabelTotalKRS.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
                jLabelTotalKRS.setText(String.valueOf(rsKRS.getInt(1)));
            }

            // Distribusi Nilai
            int totalKRS = Integer.parseInt(jLabelTotalKRS.getText().equals("-") ? "0" : jLabelTotalKRS.getText());
            if (totalKRS > 0) {
                int[] counts = new int[4]; // A, B, C, D
                String[] grades = {"A", "B", "C", "D"};
                for (int i = 0; i < grades.length; i++) {
                    ResultSet rsGrade = stmt.executeQuery(
                        "SELECT COUNT(*) FROM krs WHERE grade = '" + grades[i] + "'");
                    if (rsGrade.next()) counts[i] = rsGrade.getInt(1);
                }
                jProgressBarNilaiA.setValue(counts[0] * 100 / totalKRS);
                jProgressBarNilaiB.setValue(counts[1] * 100 / totalKRS);
                jProgressBarNilaiC.setValue(counts[2] * 100 / totalKRS);
                jProgressBarNilaiD.setValue(counts[3] * 100 / totalKRS);
                jLabelPercentA.setText(counts[0] * 100 / totalKRS + "%");
                jLabelPercentB.setText(counts[1] * 100 / totalKRS + "%");
                jLabelPercentC.setText(counts[2] * 100 / totalKRS + "%");
                jLabelPercentD.setText(counts[3] * 100 / totalKRS + "%");
            } else {
                jProgressBarNilaiA.setValue(0);
                jProgressBarNilaiB.setValue(0);
                jProgressBarNilaiC.setValue(0);
                jProgressBarNilaiD.setValue(0);
                jLabelPercentA.setText("0%");
                jLabelPercentB.setText("0%");
                jLabelPercentC.setText("0%");
                jLabelPercentD.setText("0%");
            }

        } catch (SQLException e) {
            logger.log(Level.WARNING, "Gagal memuat statistik dashboard", e);
        }
    }

    /**
     * Memuat data nilai terbaru ke dalam tabel jTableNilaiTerbaru.
     */
    private void loadRecentGrades() {
        javax.swing.table.DefaultTableModel model =
            (javax.swing.table.DefaultTableModel) jTableNilaiTerbaru.getModel();
        model.setRowCount(0);
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT s.NIM, s.name, mk.nama AS mata_kuliah, k.grade " +
                         "FROM krs k " +
                         "JOIN students s ON k.nim = s.NIM " +
                         "JOIN mata_kuliah mk ON k.kode_mk = mk.kode " +
                         "ORDER BY k.id DESC LIMIT 10";
            ResultSet rs = conn.createStatement().executeQuery(sql);
            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getString("NIM"),
                    rs.getString("name"),
                    rs.getString("mata_kuliah"),
                    rs.getString("grade")
                });
            }
        } catch (SQLException e) {
            logger.log(Level.WARNING, "Gagal memuat data nilai terbaru", e);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabelMhs = new javax.swing.JLabel();
        jLabelTotalMhs = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabelDsn = new javax.swing.JLabel();
        jLabelTotalDsn = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabelMK = new javax.swing.JLabel();
        jLabelTotalMK = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabelKRS = new javax.swing.JLabel();
        jLabelTotalKRS = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jProgressBarNilaiA = new javax.swing.JProgressBar();
        jLabelPercentA = new javax.swing.JLabel();
        jProgressBarNilaiB = new javax.swing.JProgressBar();
        jProgressBarNilaiC = new javax.swing.JProgressBar();
        jProgressBarNilaiD = new javax.swing.JProgressBar();
        jLabelPercentB = new javax.swing.JLabel();
        jLabelPercentC = new javax.swing.JLabel();
        jLabelPercentD = new javax.swing.JLabel();
        jPanelTabel = new javax.swing.JPanel();
        jPanelTabel.putClientProperty("component.arc", 16);
        jLabel3 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTableNilaiTerbaru = new javax.swing.JTable();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(0, 255, 204), new java.awt.Color(0, 255, 204), null, new java.awt.Color(0, 255, 204)));

        jLabelMhs.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        jLabelMhs.setText("Total Mahasiswa");

        jLabelTotalMhs.setText("-");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelMhs)
                    .addComponent(jLabelTotalMhs, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelMhs)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelTotalMhs, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(255, 255, 51), new java.awt.Color(255, 255, 51), null, new java.awt.Color(255, 255, 51)));

        jLabelDsn.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        jLabelDsn.setText("Total Dosen");

        jLabelTotalDsn.setText("-");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelDsn)
                    .addComponent(jLabelTotalDsn, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelDsn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelTotalDsn, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(153, 153, 255), new java.awt.Color(153, 153, 255), null, new java.awt.Color(153, 153, 255)));

        jLabelMK.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        jLabelMK.setText("Total Mata Kuliah");

        jLabelTotalMK.setText("-");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelMK)
                    .addComponent(jLabelTotalMK, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabelMK)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelTotalMK, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(36, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.LOWERED, new java.awt.Color(255, 0, 255), new java.awt.Color(255, 0, 255), null, new java.awt.Color(255, 0, 255)));

        jLabelKRS.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        jLabelKRS.setText("Total KRS");

        jLabelTotalKRS.setText("-");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelKRS)
                    .addComponent(jLabelTotalKRS, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabelKRS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelTotalKRS, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Segoe Print", 1, 24)); // NOI18N
        jLabel1.setText("Dashboard");

        jLabel2.setFont(new java.awt.Font("Segoe UI Variable", 1, 14)); // NOI18N
        jLabel2.setText("Welcome to SPD!");

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        jLabel12.setBackground(new java.awt.Color(0, 0, 0));
        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("Distribusi Nilai");

        jLabel13.setBackground(new java.awt.Color(0, 0, 0));
        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setText("Nilai A");

        jLabel14.setBackground(new java.awt.Color(0, 0, 0));
        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel14.setText("Nilai B");

        jLabel15.setBackground(new java.awt.Color(0, 0, 0));
        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel15.setText("Nilai C");

        jLabel16.setBackground(new java.awt.Color(0, 0, 0));
        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel16.setText("Nilai D");

        jProgressBarNilaiA.setBackground(new java.awt.Color(231, 231, 231));
        jProgressBarNilaiA.setForeground(new java.awt.Color(76, 175, 80));
        jProgressBarNilaiA.setOpaque(true);
        jProgressBarNilaiA.setStringPainted(true);

        jLabelPercentA.setBackground(new java.awt.Color(0, 0, 0));
        jLabelPercentA.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelPercentA.setText("50%");

        jProgressBarNilaiB.setBackground(new java.awt.Color(229, 229, 229));
        jProgressBarNilaiB.setForeground(new java.awt.Color(33, 150, 243));
        jProgressBarNilaiB.setOpaque(true);
        jProgressBarNilaiB.setStringPainted(true);

        jProgressBarNilaiC.setBackground(new java.awt.Color(229, 229, 229));
        jProgressBarNilaiC.setForeground(new java.awt.Color(255, 152, 0));
        jProgressBarNilaiC.setOpaque(true);
        jProgressBarNilaiC.setStringPainted(true);

        jProgressBarNilaiD.setBackground(new java.awt.Color(229, 229, 229));
        jProgressBarNilaiD.setForeground(new java.awt.Color(244, 67, 54));
        jProgressBarNilaiD.setOpaque(true);
        jProgressBarNilaiD.setStringPainted(true);

        jLabelPercentB.setBackground(new java.awt.Color(0, 0, 0));
        jLabelPercentB.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelPercentB.setText("50%");

        jLabelPercentC.setBackground(new java.awt.Color(0, 0, 0));
        jLabelPercentC.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelPercentC.setText("50%");

        jLabelPercentD.setBackground(new java.awt.Color(0, 0, 0));
        jLabelPercentD.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelPercentD.setText("50%");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jProgressBarNilaiA, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelPercentA))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel12)
                            .addComponent(jLabel13)
                            .addComponent(jLabel15)
                            .addComponent(jLabel16)
                            .addComponent(jLabel14)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jProgressBarNilaiC, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelPercentC))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jProgressBarNilaiD, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelPercentD))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jProgressBarNilaiB, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabelPercentB)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jProgressBarNilaiA, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPercentA))
                .addGap(18, 18, 18)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelPercentB)
                    .addComponent(jProgressBarNilaiB, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jLabel15)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jProgressBarNilaiC, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPercentC))
                .addGap(18, 18, 18)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jProgressBarNilaiD, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPercentD))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanelTabel.setBackground(new java.awt.Color(255, 255, 255));

        jLabel3.setBackground(new java.awt.Color(0, 0, 0));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Data Nilai Terbaru");

        jTableNilaiTerbaru.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NIM", "Nama", "Mata Kuliah", "Nilai"
            }
        ));
        jTableNilaiTerbaru.setRowHeight(40);
        jScrollPane3.setViewportView(jTableNilaiTerbaru);

        javax.swing.GroupLayout jPanelTabelLayout = new javax.swing.GroupLayout(jPanelTabel);
        jPanelTabel.setLayout(jPanelTabelLayout);
        jPanelTabelLayout.setHorizontalGroup(
            jPanelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelTabelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 378, Short.MAX_VALUE)
                    .addGroup(jPanelTabelLayout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanelTabelLayout.setVerticalGroup(
            jPanelTabelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelTabelLayout.createSequentialGroup()
                .addGap(4, 4, 4)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel2)
                    .addComponent(jLabel1))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jPanelTabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(92, 92, 92)
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(47, 47, 47)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 48, Short.MAX_VALUE)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanelTabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(48, 48, 48)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(25, 25, 25))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabelDsn;
    private javax.swing.JLabel jLabelKRS;
    private javax.swing.JLabel jLabelMK;
    private javax.swing.JLabel jLabelMhs;
    private javax.swing.JLabel jLabelPercentA;
    private javax.swing.JLabel jLabelPercentB;
    private javax.swing.JLabel jLabelPercentC;
    private javax.swing.JLabel jLabelPercentD;
    private javax.swing.JLabel jLabelTotalDsn;
    private javax.swing.JLabel jLabelTotalKRS;
    private javax.swing.JLabel jLabelTotalMK;
    private javax.swing.JLabel jLabelTotalMhs;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanelTabel;
    private javax.swing.JProgressBar jProgressBarNilaiA;
    private javax.swing.JProgressBar jProgressBarNilaiB;
    private javax.swing.JProgressBar jProgressBarNilaiC;
    private javax.swing.JProgressBar jProgressBarNilaiD;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTableNilaiTerbaru;
    // End of variables declaration//GEN-END:variables
}
