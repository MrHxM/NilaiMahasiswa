/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package nilaimahasiswa.view;

/**
 *
 * @author Mirai
 */
public class panelKRS extends javax.swing.JPanel {

    private Dashboard dashboard;

    public void setDashboard(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    /**
     * Creates new form panelStudent
     */
    public panelKRS() {
        initComponents();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelForm = new javax.swing.JPanel();
        jLabelPengisian = new javax.swing.JLabel();
        jLabelMhs = new javax.swing.JLabel();
        jLabelNim = new javax.swing.JLabel();
        jTextFieldTaj = new javax.swing.JTextField();
        jLabelProdi = new javax.swing.JLabel();
        jLabelTaj = new javax.swing.JLabel();
        jButtonsave = new javax.swing.JButton();
        jComboBoxMhs = new javax.swing.JComboBox<>();
        jComboBoxSms = new javax.swing.JComboBox<>();
        jComboBoxMK = new javax.swing.JComboBox<>();
        jDataMhs = new javax.swing.JLabel();
        jLabelDaftar = new javax.swing.JLabel();
        jPanelDataMhs = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableDataMhs = new javax.swing.JTable();
        jLabelDataMhs = new javax.swing.JLabel();
        jButtonPrev = new javax.swing.JButton();
        jButtonNext = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jTextFieldsearch = new javax.swing.JTextField();
        jLabelTotal = new javax.swing.JLabel();

        jPanelForm.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabelPengisian.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelPengisian.setText("Form Data KRS");

        jLabelMhs.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelMhs.setText("Mahasiswa");

        jLabelNim.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelNim.setText("Semester");

        jLabelProdi.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelProdi.setText("Mata Kuliah");

        jLabelTaj.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelTaj.setText("Tahun Ajaran");

        jButtonsave.setBackground(new java.awt.Color(153, 255, 153));
        jButtonsave.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonsave.setText("Save");
        jButtonsave.addActionListener(this::jButtonsaveActionPerformed);

        jComboBoxMhs.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        jComboBoxMhs.addItemListener(this::jComboBoxMhsItemStateChanged);

        jComboBoxSms.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jComboBoxMK.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanelFormLayout = new javax.swing.GroupLayout(jPanelForm);
        jPanelForm.setLayout(jPanelFormLayout);
        jPanelFormLayout.setHorizontalGroup(
            jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelPengisian)
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jComboBoxMhs, 0, 300, Short.MAX_VALUE)
                            .addComponent(jComboBoxMK, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jTextFieldTaj, javax.swing.GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)
                            .addComponent(jComboBoxSms, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jButtonsave))
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addComponent(jLabelProdi)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 281, Short.MAX_VALUE)
                        .addComponent(jLabelTaj)
                        .addGap(215, 215, 215))
                    .addGroup(jPanelFormLayout.createSequentialGroup()
                        .addComponent(jLabelMhs)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabelNim)
                        .addGap(242, 242, 242))))
        );
        jPanelFormLayout.setVerticalGroup(
            jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabelPengisian)
                .addGap(21, 21, 21)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelMhs)
                    .addComponent(jLabelNim))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jComboBoxSms, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(jComboBoxMhs))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelProdi)
                    .addComponent(jLabelTaj))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldTaj, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBoxMK, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addComponent(jButtonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18))
        );

        jDataMhs.setFont(new java.awt.Font("Segoe Print", 1, 24)); // NOI18N
        jDataMhs.setText("Data KRS");

        jLabelDaftar.setFont(new java.awt.Font("Segoe Print", 0, 14)); // NOI18N
        jLabelDaftar.setText("Mendaftarkan Mahasiswa terhadap Mk tiap semester ");

        jPanelDataMhs.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTableDataMhs.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Mahasiswa", "Semester", "Mata Kuliah", "Tahun Ajaran"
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

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("1 of 10");

        javax.swing.GroupLayout jPanelDataMhsLayout = new javax.swing.GroupLayout(jPanelDataMhs);
        jPanelDataMhs.setLayout(jPanelDataMhsLayout);
        jPanelDataMhsLayout.setHorizontalGroup(
            jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelDataMhsLayout.createSequentialGroup()
                .addGroup(jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelDataMhsLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelDataMhs)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 641, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanelDataMhsLayout.createSequentialGroup()
                        .addGap(218, 218, 218)
                        .addComponent(jButtonPrev)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel1)
                        .addGap(18, 18, 18)
                        .addComponent(jButtonNext)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanelDataMhsLayout.setVerticalGroup(
            jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelDataMhsLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabelDataMhs)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelDataMhsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonPrev)
                    .addComponent(jButtonNext)
                    .addComponent(jLabel1))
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
                            .addComponent(jPanelDataMhs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jDataMhs)
                                    .addComponent(jLabelDaftar))))))
                .addContainerGap(26, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jDataMhs)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelDaftar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTotal))
                .addGap(18, 18, 18)
                .addComponent(jPanelDataMhs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(30, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonsaveActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonsaveActionPerformed

    private void jButtonPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPrevActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButtonPrevActionPerformed

    private void jComboBoxMhsItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBoxMhsItemStateChanged
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBoxMhsItemStateChanged


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrev;
    private javax.swing.JButton jButtonsave;
    private javax.swing.JComboBox<String> jComboBoxMK;
    private javax.swing.JComboBox<String> jComboBoxMhs;
    private javax.swing.JComboBox<String> jComboBoxSms;
    private javax.swing.JLabel jDataMhs;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabelDaftar;
    private javax.swing.JLabel jLabelDataMhs;
    private javax.swing.JLabel jLabelMhs;
    private javax.swing.JLabel jLabelNim;
    private javax.swing.JLabel jLabelPengisian;
    private javax.swing.JLabel jLabelProdi;
    private javax.swing.JLabel jLabelTaj;
    private javax.swing.JLabel jLabelTotal;
    private javax.swing.JPanel jPanelDataMhs;
    private javax.swing.JPanel jPanelForm;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDataMhs;
    private javax.swing.JTextField jTextFieldTaj;
    private javax.swing.JTextField jTextFieldsearch;
    // End of variables declaration//GEN-END:variables
}
