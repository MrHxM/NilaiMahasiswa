package nilaimahasiswa.view;

import java.util.List;
import javax.swing.JOptionPane;
import nilaimahasiswa.controller.StudentController;
import nilaimahasiswa.model.Student;

public class panelMahasiswa extends javax.swing.JPanel {

    private Dashboard dashboard;
    private StudentController studentController;
    private int currentPage = 1;
    private int totalPages = 1;

    public void setDashboard(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    public panelMahasiswa() {
        initComponents();
        try {
            this.studentController = new StudentController();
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
                    jTextFieldNama.setText(jTableDataMhs.getValueAt(selectedRow, 0).toString());
                    jTextFieldNim.setText(jTableDataMhs.getValueAt(selectedRow, 1).toString());
                    jComboBoxProdi.setSelectedItem(jTableDataMhs.getValueAt(selectedRow, 2).toString());
                    jTextFieldTang.setText(jTableDataMhs.getValueAt(selectedRow, 3).toString());
                }
            }
        });

        // Delete button listener
        jButtonDel.addActionListener(e -> {
            int selectedRow = jTableDataMhs.getSelectedRow();
            if (selectedRow < 0) {
                JOptionPane.showMessageDialog(this, "Pilih baris mahasiswa yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String nim = jTableDataMhs.getValueAt(selectedRow, 1).toString();
            int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus mahasiswa dengan NIM " + nim + "?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    studentController.hapus(nim);
                    JOptionPane.showMessageDialog(this, "Data Mahasiswa berhasil dihapus!");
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
                    List<Student> list = studentController.cari(keyword);
                    javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTableDataMhs.getModel();
                    model.setRowCount(0);
                    for (Student s : list) {
                        model.addRow(new Object[]{s.getName(), s.getNim(), s.getStudyProgram(), s.getCardID()});
                    }
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });
    }

    private void loadData() {
        try {
            List<Student> list = studentController.getHalaman(currentPage);
            totalPages = studentController.getTotalHalaman();
            if (totalPages == 0) totalPages = 1;

            jLabelPage.setText(currentPage + " of " + totalPages);
            jLabelTotal.setText("TOTAL: " + studentController.getTotalData());

            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTableDataMhs.getModel();
            model.setRowCount(0);

            for (Student s : list) {
                model.addRow(new Object[]{s.getName(), s.getNim(), s.getStudyProgram(), s.getCardID()});
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void clearForm() {
        jTextFieldNama.setText("");
        jTextFieldNim.setText("");
        jComboBoxProdi.setSelectedIndex(0);
        jTextFieldTang.setText("");
        jTableDataMhs.clearSelection();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelForm = new javax.swing.JPanel();
        jLabelFormMhs = new javax.swing.JLabel();
        jTextFieldNama = new javax.swing.JTextField();
        jLabelNama = new javax.swing.JLabel();
        jTextFieldNim = new javax.swing.JTextField();
        jLabelNim = new javax.swing.JLabel();
        jTextFieldTang = new javax.swing.JTextField();
        jLabelProdi = new javax.swing.JLabel();
        jLabelTang = new javax.swing.JLabel();
        jButtonsave = new javax.swing.JButton();
        jButtonDel = new javax.swing.JButton();
        jComboBoxProdi = new javax.swing.JComboBox<>();
        jDataMhs = new javax.swing.JLabel();
        jLabelkelola = new javax.swing.JLabel();
        jPanelDataDsn = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataMhs = new javax.swing.JTable();
        jLabelDataMhs = new javax.swing.JLabel();
        jButtonPrev = new javax.swing.JButton();
        jButtonNext = new javax.swing.JButton();
        jLabelPage = new javax.swing.JLabel();
        jTextFieldsearch = new javax.swing.JTextField();
        jLabelTotal = new javax.swing.JLabel();

        jPanelForm.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelFormMhs.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelFormMhs.setText("Form Mahasiswa");

        jTextFieldNama.addActionListener(this::jTextFieldNamaActionPerformed);

        jLabelNama.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelNama.setText("Nama");

        jLabelNim.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelNim.setText("Nim");

        jLabelProdi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelProdi.setText("Program Studi");

        jLabelTang.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelTang.setText("Tahun Angkatan");

        jButtonsave.setBackground(new java.awt.Color(153, 255, 153));
        jButtonsave.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonsave.setText("Save");
        jButtonsave.addActionListener(this::jButtonsaveActionPerformed);

        jButtonDel.setBackground(new java.awt.Color(255, 0, 51));
        jButtonDel.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonDel.setText("Delete");

        jComboBoxProdi.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-", "Ilmu Komputer", "Teknik Rekayasa Perangkat Lunak", "Sistem Informasi" }));

        javax.swing.GroupLayout jPanelFormLayout = new javax.swing.GroupLayout(jPanelForm);
        jPanelForm.setLayout(jPanelFormLayout);
        jPanelFormLayout.setHorizontalGroup(
            jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabelProdi)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelTang)
                .addGap(199, 199, 199))
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelFormMhs)
                            .addGroup(jPanelFormLayout.createSequentialGroup()
                                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextFieldNama, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
                                    .addComponent(jComboBoxProdi, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(60, 60, 60)
                                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jTextFieldNim)
                                    .addComponent(jTextFieldTang, javax.swing.GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)))))
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jLabelNama)
                        .addGap(326, 326, 326)
                        .addComponent(jLabelNim))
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
                .addComponent(jLabelFormMhs)
                .addGap(21, 21, 21)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelNama)
                    .addComponent(jLabelNim))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldNim, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(jTextFieldNama))
                .addGap(49, 49, 49)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelProdi)
                    .addComponent(jLabelTang))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextFieldTang, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(jComboBoxProdi))
                .addGap(34, 34, 34)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonDel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jButtonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );

        jDataMhs.setFont(new java.awt.Font("Segoe Print", 1, 24)); // NOI18N
        jDataMhs.setText("Data Mahasiswa");

        jLabelkelola.setFont(new java.awt.Font("Segoe Print", 0, 14)); // NOI18N
        jLabelkelola.setText("Mengelola Data Mahasiswa");

        jPanelDataDsn.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTableDataMhs.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nama", "Nim", "Program Studi", "Tahun Angkatan"
            }
        ));
        jScrollPane1.setViewportView(jTableDataMhs);

        jLabelDataMhs.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelDataMhs.setText("Data Mahasiswa ");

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
                            .addComponent(jLabelDataMhs)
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
                .addComponent(jLabelDataMhs)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelDataDsnLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonPrev)
                    .addComponent(jButtonNext)
                    .addComponent(jLabelPage))
                .addContainerGap())
        );

        jTextFieldsearch.addActionListener(this::jTextFieldsearchActionPerformed);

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
                                    .addComponent(jDataMhs)
                                    .addComponent(jLabelkelola))))))
                .addContainerGap(23, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jDataMhs)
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
        String nim = jTextFieldNim.getText().trim();
        String prodi = jComboBoxProdi.getSelectedItem().toString();
        String angkatan = jTextFieldTang.getText().trim();

        try {
            int selectedRow = jTableDataMhs.getSelectedRow();
            if (selectedRow >= 0 && jTableDataMhs.getValueAt(selectedRow, 1).toString().equals(nim)) {
                studentController.update(nim, nama, prodi, angkatan);
                JOptionPane.showMessageDialog(this, "Data Mahasiswa berhasil diperbarui!");
            } else {
                studentController.tambah(nim, nama, prodi, angkatan);
                JOptionPane.showMessageDialog(this, "Data Mahasiswa berhasil disimpan!");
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

    private void jTextFieldsearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextFieldsearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextFieldsearchActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonDel;
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrev;
    private javax.swing.JButton jButtonsave;
    private javax.swing.JComboBox<String> jComboBoxProdi;
    private javax.swing.JLabel jDataMhs;
    private javax.swing.JLabel jLabelDataMhs;
    private javax.swing.JLabel jLabelFormMhs;
    private javax.swing.JLabel jLabelNama;
    private javax.swing.JLabel jLabelNim;
    private javax.swing.JLabel jLabelPage;
    private javax.swing.JLabel jLabelProdi;
    private javax.swing.JLabel jLabelTang;
    private javax.swing.JLabel jLabelTotal;
    private javax.swing.JLabel jLabelkelola;
    private javax.swing.JPanel jPanelDataDsn;
    private javax.swing.JPanel jPanelForm;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDataMhs;
    private javax.swing.JTextField jTextFieldNama;
    private javax.swing.JTextField jTextFieldNim;
    private javax.swing.JTextField jTextFieldTang;
    private javax.swing.JTextField jTextFieldsearch;
    // End of variables declaration//GEN-END:variables
}
