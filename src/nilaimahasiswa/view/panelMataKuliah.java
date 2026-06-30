package nilaimahasiswa.view;

import java.util.List;
import javax.swing.JOptionPane;
import nilaimahasiswa.controller.CourseController;
import nilaimahasiswa.model.Course;

public class panelMataKuliah extends javax.swing.JPanel {

    private Dashboard dashboard;
    private CourseController courseController;
    private int currentPage = 1;
    private int totalPages = 1;

    public void setDashboard(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    public panelMataKuliah() {
        initComponents();
        try {
            this.courseController = new CourseController();
            initCustom();
            loadData();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void initCustom() {
        // Table row click listener
        jTableDataMhs.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = jTableDataMhs.getSelectedRow();
                if (selectedRow >= 0) {
                    jTextFieldName.setText(jTableDataMhs.getValueAt(selectedRow, 0).toString());
                    jTextFieldCode.setText(jTableDataMhs.getValueAt(selectedRow, 1).toString());
                    jTextFieldProdi.setText(jTableDataMhs.getValueAt(selectedRow, 2).toString()); // SKS
                    jTextFieldSms.setText(jTableDataMhs.getValueAt(selectedRow, 3).toString());   // Semester
                }
            }
        });

        // Delete button listener
        jButtonDel.addActionListener(e -> {
            int selectedRow = jTableDataMhs.getSelectedRow();
            if (selectedRow < 0) {
                JOptionPane.showMessageDialog(this, "Pilih baris mata kuliah yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String kode = jTableDataMhs.getValueAt(selectedRow, 1).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus mata kuliah dengan Kode " + kode + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    courseController.hapus(kode);
                    JOptionPane.showMessageDialog(this, "Data Mata Kuliah berhasil dihapus!");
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
                    List<Course> list = courseController.cari(keyword);
                    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTableDataMhs.getModel();
                    model.setRowCount(0);
                    for (Course c : list) {
                        model.addRow(new Object[]{c.getCourseName(), c.getCode(), c.getSKS(), c.getSemester()});
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    private void loadData() {
        try {
            List<Course> list = courseController.getHalaman(currentPage);
            totalPages = courseController.getTotalHalaman();
            if (totalPages == 0) totalPages = 1;

            jLabelPage.setText(currentPage + " of " + totalPages);
            jLabelTotal.setText("TOTAL: " + courseController.getTotalData());

            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTableDataMhs.getModel();
            model.setRowCount(0);

            for (Course c : list) {
                model.addRow(new Object[]{c.getCourseName(), c.getCode(), c.getSKS(), c.getSemester()});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearForm() {
        jTextFieldName.setText("");
        jTextFieldCode.setText("");
        jTextFieldProdi.setText("");
        jTextFieldSms.setText("");
        jTableDataMhs.clearSelection();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelFormMK = new javax.swing.JPanel();
        jLabelPengisianMK = new javax.swing.JLabel();
        jTextFieldName = new javax.swing.JTextField();
        jLabelNama = new javax.swing.JLabel();
        jTextFieldCode = new javax.swing.JTextField();
        jLabelCode = new javax.swing.JLabel();
        jTextFieldProdi = new javax.swing.JTextField();
        jTextFieldSms = new javax.swing.JTextField();
        jLabelSKS = new javax.swing.JLabel();
        jLabelSms = new javax.swing.JLabel();
        jButtonsave = new javax.swing.JButton();
        jButtonDel = new javax.swing.JButton();
        jDataMK = new javax.swing.JLabel();
        jLabelkelolaMK = new javax.swing.JLabel();
        jPanelDataMhs = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataMhs = new javax.swing.JTable();
        jLabelDataMK = new javax.swing.JLabel();
        jButtonPrev = new javax.swing.JButton();
        jButtonNext = new javax.swing.JButton();
        jLabelPage = new javax.swing.JLabel();
        jTextFieldsearch = new javax.swing.JTextField();
        jLabelTotal = new javax.swing.JLabel();

        jPanelFormMK.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelPengisianMK.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelPengisianMK.setText("Form Pengisian Data Mata Kuliah");

        jTextFieldName.addActionListener(this::jTextFieldNameActionPerformed);

        jLabelNama.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelNama.setText("Nama");

        jLabelCode.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelCode.setText("Code");

        jLabelSKS.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelSKS.setText("SKS");

        jLabelSms.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelSms.setText("Semester");

        jButtonsave.setBackground(new java.awt.Color(153, 255, 153));
        jButtonsave.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonsave.setText("Save");
        jButtonsave.addActionListener(this::jButtonsaveActionPerformed);

        jButtonDel.setBackground(new java.awt.Color(255, 0, 51));
        jButtonDel.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonDel.setText("Delete");

        javax.swing.GroupLayout jPanelFormMKLayout = new javax.swing.GroupLayout(jPanelFormMK);
        jPanelFormMK.setLayout(jPanelFormMKLayout);
        jPanelFormMKLayout.setHorizontalGroup(
            jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelPengisianMK)
                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextFieldName, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jTextFieldProdi, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                        .addGap(9, 9, 9)
                                        .addComponent(jLabelSKS)))
                                .addGap(60, 60, 60)
                                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextFieldCode)
                                    .addComponent(jTextFieldSms, javax.swing.GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)
                                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                        .addGap(10, 10, 10)
                                        .addComponent(jLabelSms))))))
                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabelNama)
                        .addGap(326, 326, 326)
                        .addComponent(jLabelCode))
                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jButtonsave)
                        .addGap(32, 32, 32)
                        .addComponent(jButtonDel)))
                .addContainerGap(7, Short.MAX_VALUE))
        );
        jPanelFormMKLayout.setVerticalGroup(
            jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabelPengisianMK)
                .addGap(21, 21, 21)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNama)
                    .addComponent(jLabelCode))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldCode, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(jTextFieldName))
                .addGap(49, 49, 49)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelSKS)
                    .addComponent(jLabelSms))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldSms, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextFieldProdi, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonDel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );

        jDataMK.setFont(new java.awt.Font("Segoe Print", 1, 24)); // NOI18N
        jDataMK.setText("Data Mata Kuliah");

        jLabelkelolaMK.setFont(new java.awt.Font("Segoe Print", 0, 14)); // NOI18N
        jLabelkelolaMK.setText("Mengelola Data Mata Kuliah");

        jPanelDataMhs.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTableDataMhs.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nama", "Code", "SKS", "Semester"
            }
        ));
        jScrollPane1.setViewportView(jTableDataMhs);

        jLabelDataMK.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelDataMK.setText("Data Mata Kuliah ");

        jButtonPrev.setBackground(new java.awt.Color(153, 204, 255));
        jButtonPrev.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonPrev.setText("Previous");
        jButtonPrev.addActionListener(this::jButtonPrevActionPerformed);

        jButtonNext.setBackground(new java.awt.Color(153, 204, 255));
        jButtonNext.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonNext.setText("Next");

        jLabelPage.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelPage.setText("1 of 10");

        javax.swing.GroupLayout jPanelDataMhsLayout = new javax.swing.GroupLayout(jPanelDataMhs);
        jPanelDataMhs.setLayout(jPanelDataMhsLayout);
        jPanelDataMhsLayout.setHorizontalGroup(
            jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataMhsLayout.createSequentialGroup()
                .addGroup(jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelDataMhsLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelDataMK)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 641, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanelDataMhsLayout.createSequentialGroup()
                        .addGap(218, 218, 218)
                        .addComponent(jButtonPrev)
                        .addGap(18, 18, 18)
                        .addComponent(jLabelPage)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonNext)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanelDataMhsLayout.setVerticalGroup(
            jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelDataMhsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelDataMK)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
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
                            .addComponent(jPanelFormMK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanelDataMhs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jDataMK)
                                    .addComponent(jLabelkelolaMK))))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jDataMK)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelkelolaMK)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelFormMK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTotal))
                .addGap(18, 18, 18)
                .addComponent(jPanelDataMhs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(21, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jTextFieldNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldNameActionPerformed

    private void jButtonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonsaveActionPerformed
        String nama = jTextFieldName.getText().trim();
        String kode = jTextFieldCode.getText().trim();
        String sksStr = jTextFieldProdi.getText().trim();
        String smsStr = jTextFieldSms.getText().trim();

        try {
            int sks = Integer.parseInt(sksStr);
            int semester = Integer.parseInt(smsStr);

            int selectedRow = jTableDataMhs.getSelectedRow();
            if (selectedRow >= 0 && jTableDataMhs.getValueAt(selectedRow, 1).toString().equals(kode)) {
                courseController.update(kode, nama, sks, semester);
                JOptionPane.showMessageDialog(this, "Data Mata Kuliah berhasil diperbarui!");
            } else {
                courseController.tambah(kode, nama, sks, semester);
                JOptionPane.showMessageDialog(this, "Data Mata Kuliah berhasil disimpan!");
            }
            clearForm();
            loadData();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "SKS dan Semester harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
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
    private javax.swing.JLabel jDataMK;
    private javax.swing.JLabel jLabelCode;
    private javax.swing.JLabel jLabelDataMK;
    private javax.swing.JLabel jLabelNama;
    private javax.swing.JLabel jLabelPage;
    private javax.swing.JLabel jLabelPengisianMK;
    private javax.swing.JLabel jLabelSKS;
    private javax.swing.JLabel jLabelSms;
    private javax.swing.JLabel jLabelTotal;
    private javax.swing.JLabel jLabelkelolaMK;
    private javax.swing.JPanel jPanelDataMhs;
    private javax.swing.JPanel jPanelFormMK;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDataMhs;
    private javax.swing.JTextField jTextFieldCode;
    private javax.swing.JTextField jTextFieldName;
    private javax.swing.JTextField jTextFieldProdi;
    private javax.swing.JTextField jTextFieldSms;
    private javax.swing.JTextField jTextFieldsearch;
    // End of variables declaration//GEN-END:variables
}
