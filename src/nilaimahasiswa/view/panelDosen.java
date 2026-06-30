package nilaimahasiswa.view;

import java.util.List;
import javax.swing.JOptionPane;
import nilaimahasiswa.controller.LecturerController;
import nilaimahasiswa.model.Lecturer;

public class panelDosen extends javax.swing.JPanel {

    private Dashboard dashboard;
    private LecturerController lecturerController;
    private int currentPage = 1;
    private int totalPages = 1;

    public void setDashboard(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    public panelDosen() {
        initComponents();
        try {
            this.lecturerController = new LecturerController();
            initCustom();
            loadData();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void initCustom() {
        // Table row click listener
        jTableDataDsn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = jTableDataDsn.getSelectedRow();
                if (selectedRow >= 0) {
                    jTextFieldNama.setText(jTableDataDsn.getValueAt(selectedRow, 0).toString());
                    jTextFieldNIDN.setText(jTableDataDsn.getValueAt(selectedRow, 1).toString());
                    jTextFieldMK.setText(jTableDataDsn.getValueAt(selectedRow, 2).toString());
                    jTextFieldNoHP.setText(jTableDataDsn.getValueAt(selectedRow, 3).toString());
                }
            }
        });

        // Delete button listener
        jButtonDel.addActionListener(e -> {
            int selectedRow = jTableDataDsn.getSelectedRow();
            if (selectedRow < 0) {
                JOptionPane.showMessageDialog(this, "Pilih baris dosen yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String nidn = jTableDataDsn.getValueAt(selectedRow, 1).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus dosen dengan NIDN " + nidn + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    lecturerController.hapus(nidn);
                    JOptionPane.showMessageDialog(this, "Data Dosen berhasil dihapus!");
                    clearForm();
                    loadData();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Pagination buttons
        jButtonPrev.addActionListener(e -> {
            if (currentPage > 1) {
                currentPage--;
                loadData();
            }
        });
        jButtonNext.addActionListener(e -> {
            if (currentPage < totalPages) {
                currentPage++;
                loadData();
            }
        });

        // Real-time search listener
        jTextFieldsearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { doSearch(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { doSearch(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { doSearch(); }

            private void doSearch() {
                String keyword = jTextFieldsearch.getText().trim();
                try {
                    List<Lecturer> list = lecturerController.cari(keyword);
                    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTableDataDsn.getModel();
                    model.setRowCount(0);
                    for (Lecturer l : list) {
                        model.addRow(new Object[]{l.getName(), l.getNidn(), l.getExpertise(), l.getNoHp()});
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    private void loadData() {
        try {
            List<Lecturer> list = lecturerController.getHalaman(currentPage);
            totalPages = lecturerController.getTotalHalaman();
            if (totalPages == 0) totalPages = 1;

            jLabelPage.setText(currentPage + " of " + totalPages);
            jLabelTotal.setText("TOTAL: " + lecturerController.getTotalData());

            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTableDataDsn.getModel();
            model.setRowCount(0);

            for (Lecturer l : list) {
                model.addRow(new Object[]{l.getName(), l.getNidn(), l.getExpertise(), l.getNoHp()});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearForm() {
        jTextFieldNama.setText("");
        jTextFieldNIDN.setText("");
        jTextFieldMK.setText("");
        jTextFieldNoHP.setText("");
        jTableDataDsn.clearSelection();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelForm = new javax.swing.JPanel();
        jLabelFormDsn = new javax.swing.JLabel();
        jTextFieldNama = new javax.swing.JTextField();
        jLabelNama = new javax.swing.JLabel();
        jTextFieldNIDN = new javax.swing.JTextField();
        jLabelNIDN = new javax.swing.JLabel();
        jTextFieldMK = new javax.swing.JTextField();
        jTextFieldNoHP = new javax.swing.JTextField();
        jLabelMK = new javax.swing.JLabel();
        jLabelNoHP = new javax.swing.JLabel();
        jButtonsave = new javax.swing.JButton();
        jButtonDel = new javax.swing.JButton();
        jDataDsn = new javax.swing.JLabel();
        jLabelkelola = new javax.swing.JLabel();
        jPanelDataDsn = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataDsn = new javax.swing.JTable();
        jLabelDataDsn = new javax.swing.JLabel();
        jButtonPrev = new javax.swing.JButton();
        jButtonNext = new javax.swing.JButton();
        jLabelPage = new javax.swing.JLabel();
        jTextFieldsearch = new javax.swing.JTextField();
        jLabelTotal = new javax.swing.JLabel();

        jPanelForm.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelFormDsn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelFormDsn.setText("Form Data Dosen");

        jTextFieldNama.addActionListener(this::jTextFieldNamaActionPerformed);

        jLabelNama.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelNama.setText("Nama");

        jLabelNIDN.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelNIDN.setText("NIDN");

        jLabelMK.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelMK.setText("Mata Kuliah");

        jLabelNoHP.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelNoHP.setText("Nomor HP");

        jButtonsave.setBackground(new java.awt.Color(153, 255, 153));
        jButtonsave.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonsave.setText("Save");
        jButtonsave.addActionListener(this::jButtonsaveActionPerformed);

        jButtonDel.setBackground(new java.awt.Color(255, 0, 51));
        jButtonDel.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonDel.setText("Delete");

        javax.swing.GroupLayout jPanelFormLayout = new javax.swing.GroupLayout(jPanelForm);
        jPanelForm.setLayout(jPanelFormLayout);
        jPanelFormLayout.setHorizontalGroup(
            jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabelMK)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelNoHP)
                .addGap(235, 235, 235))
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelFormDsn)
                            .addGroup(jPanelFormLayout.createSequentialGroup()
                                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextFieldNama, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextFieldMK, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(60, 60, 60)
                                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextFieldNIDN)
                                    .addComponent(jTextFieldNoHP, javax.swing.GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)))))
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabelNama)
                        .addGap(326, 326, 326)
                        .addComponent(jLabelNIDN))
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jButtonsave)
                        .addGap(32, 32, 32)
                        .addComponent(jButtonDel)))
                .addContainerGap(7, Short.MAX_VALUE))
        );
        jPanelFormLayout.setVerticalGroup(
            jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabelFormDsn)
                .addGap(21, 21, 21)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNama)
                    .addComponent(jLabelNIDN))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldNIDN, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(jTextFieldNama))
                .addGap(49, 49, 49)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelMK)
                    .addComponent(jLabelNoHP))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldNoHP, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldMK, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonDel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );

        jDataDsn.setFont(new java.awt.Font("Segoe Print", 1, 24)); // NOI18N
        jDataDsn.setText("Data Dosen");

        jLabelkelola.setFont(new java.awt.Font("Segoe Print", 0, 14)); // NOI18N
        jLabelkelola.setText("Mengelola Data Dosen Pengampu Mata Kuliah");

        jPanelDataDsn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTableDataDsn.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Nama", "NIDN", "Mata Kuliah", "Nomor HP"
            }
        ));
        jScrollPane1.setViewportView(jTableDataDsn);

        jLabelDataDsn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelDataDsn.setText("Data Dosen ");

        jButtonPrev.setBackground(new java.awt.Color(153, 204, 255));
        jButtonPrev.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonPrev.setText("Previous");
        jButtonPrev.addActionListener(this::jButtonPrevActionPerformed);

        jButtonNext.setBackground(new java.awt.Color(153, 204, 255));
        jButtonNext.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonNext.setText("Next");

        jLabelPage.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelPage.setText("1 of 10");

        javax.swing.GroupLayout jPanelDataDsnLayout = new javax.swing.GroupLayout(jPanelDataDsn);
        jPanelDataDsn.setLayout(jPanelDataDsnLayout);
        jPanelDataDsnLayout.setHorizontalGroup(
            jPanelDataDsnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataDsnLayout.createSequentialGroup()
                .addGroup(jPanelDataDsnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelDataDsnLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanelDataDsnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelDataDsn)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 641, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanelDataDsnLayout.createSequentialGroup()
                        .addGap(218, 218, 218)
                        .addComponent(jButtonPrev)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelPage)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonNext)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanelDataDsnLayout.setVerticalGroup(
            jPanelDataDsnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelDataDsnLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelDataDsn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelDataDsnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonPrev)
                    .addComponent(jButtonNext)
                    .addComponent(jLabelPage))
                .addContainerGap())
        );

        jLabelTotal.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelTotal.setText("TOTAL :");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextFieldsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelTotal))
                            .addComponent(jPanelForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanelDataDsn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jDataDsn)
                                    .addComponent(jLabelkelola))))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jDataDsn)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelkelola)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTotal))
                .addGap(18, 18, 18)
                .addComponent(jPanelDataDsn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldNamaActionPerformed

    private void jButtonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonsaveActionPerformed
        String nama = jTextFieldNama.getText().trim();
        String nidn = jTextFieldNIDN.getText().trim();
        String keahlian = jTextFieldMK.getText().trim();
        String noHp = jTextFieldNoHP.getText().trim();

        try {
            int selectedRow = jTableDataDsn.getSelectedRow();
            if (selectedRow >= 0 && jTableDataDsn.getValueAt(selectedRow, 1).toString().equals(nidn)) {
                lecturerController.update(nidn, nama, keahlian, noHp);
                JOptionPane.showMessageDialog(this, "Data Dosen berhasil diperbarui!");
            } else {
                lecturerController.tambah(nidn, nama, keahlian, noHp);
                JOptionPane.showMessageDialog(this, "Data Dosen berhasil disimpan!");
            }
            clearForm();
            loadData();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButtonsaveActionPerformed

    private void jButtonPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPrevActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonPrevActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonDel;
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrev;
    private javax.swing.JButton jButtonsave;
    private javax.swing.JLabel jDataDsn;
    private javax.swing.JLabel jLabelDataDsn;
    private javax.swing.JLabel jLabelFormDsn;
    private javax.swing.JLabel jLabelMK;
    private javax.swing.JLabel jLabelNIDN;
    private javax.swing.JLabel jLabelNama;
    private javax.swing.JLabel jLabelNoHP;
    private javax.swing.JLabel jLabelPage;
    private javax.swing.JLabel jLabelTotal;
    private javax.swing.JLabel jLabelkelola;
    private javax.swing.JPanel jPanelDataDsn;
    private javax.swing.JPanel jPanelForm;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDataDsn;
    private javax.swing.JTextField jTextFieldMK;
    private javax.swing.JTextField jTextFieldNIDN;
    private javax.swing.JTextField jTextFieldNama;
    private javax.swing.JTextField jTextFieldNoHP;
    private javax.swing.JTextField jTextFieldsearch;
    // End of variables declaration//GEN-END:variables
}
