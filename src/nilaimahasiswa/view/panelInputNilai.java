/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package nilaimahasiswa.view;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import nilaimahasiswa.controller.KRSController;
import nilaimahasiswa.model.KRS;
import nilaimahasiswa.model.Student;
import nilaimahasiswa.model.Course;
import nilaimahasiswa.model.Lecturer;

/**
 *
 * @author Mirai
 */
public class panelInputNilai extends javax.swing.JPanel {

    private Dashboard dashboard;
    private KRSController krsController;
    private int currentPage = 1;
    private int totalPages = 1;
    private int selectedKrsId = -1;
    private List<KRS> currentKrsList;

    public void setDashboard(Dashboard dashboard) {
        this.dashboard = dashboard;
    }

    /**
     * Creates new form panelStudent
     */
    public panelInputNilai() {
        initComponents();
        try {
            this.krsController = new KRSController();
            jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<>(new Integer[] { 2, 3 }));
            loadDosenComboBox();
            loadMahasiswaComboBox();
            loadMataKuliahComboBox();
            initCustom();
            loadData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadDosenComboBox() {
        try {
            nilaimahasiswa.dao.LecturerDAO dao = new nilaimahasiswa.dao.LecturerDAO();
            javax.swing.DefaultComboBoxModel<nilaimahasiswa.model.Lecturer> model =
                new javax.swing.DefaultComboBoxModel<>();
            for (nilaimahasiswa.model.Lecturer d : dao.findAll()) {
                model.addElement(d);
            }
            jComboBox3.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadMahasiswaComboBox() {
        try {
            nilaimahasiswa.dao.StudentDAO dao = new nilaimahasiswa.dao.StudentDAO();
            javax.swing.DefaultComboBoxModel<nilaimahasiswa.model.Student> model =
                new javax.swing.DefaultComboBoxModel<>();
            for (nilaimahasiswa.model.Student s : dao.findAll()) {
                model.addElement(s);
            }
            jComboBox1.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadMataKuliahComboBox() {
        try {
            nilaimahasiswa.dao.CourseDAO dao = new nilaimahasiswa.dao.CourseDAO();
            javax.swing.DefaultComboBoxModel<nilaimahasiswa.model.Course> model =
                new javax.swing.DefaultComboBoxModel<>();
            for (nilaimahasiswa.model.Course mk : dao.findAll()) {
                model.addElement(mk);
            }
            jComboBox2.setModel(model);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelFormMK = new javax.swing.JPanel();
        jLabelFormKRS = new javax.swing.JLabel();
        jLabelIdenMhs = new javax.swing.JLabel();
        jLabelMK = new javax.swing.JLabel();
        jLabelDosen = new javax.swing.JLabel();
        jLabelSms = new javax.swing.JLabel();
        jButtonsave = new javax.swing.JButton();
        jButtonDel = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jComboBox2 = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jTextFieldSikap = new javax.swing.JTextField();
        jTextFieldUTS = new javax.swing.JTextField();
        jTextFieldUAS = new javax.swing.JTextField();
        jComboBox3 = new javax.swing.JComboBox<>();
        jComboBox4 = new javax.swing.JComboBox<>();
        jLabelInfoStudent = new javax.swing.JLabel();
        jLabelInfoCourse = new javax.swing.JLabel();
        jTextField4 = new javax.swing.JTextField();
        jLabelSikap = new javax.swing.JLabel();
        jLabelUTS = new javax.swing.JLabel();
        jLabelUAS = new javax.swing.JLabel();
        jLabelAkhir = new javax.swing.JLabel();
        jDataInputNilai = new javax.swing.JLabel();
        jLabelkelolaInputan = new javax.swing.JLabel();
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

        jLabelFormKRS.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabelFormKRS.setText("Form Pengisian Data KRS");

        jLabelIdenMhs.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelIdenMhs.setText("Identitas Mahasiswa");

        jLabelMK.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelMK.setText("Mata Kuliah");

        jLabelDosen.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelDosen.setText("Dosen");

        jLabelSms.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabelSms.setText("Semester");

        jButtonsave.setBackground(new java.awt.Color(153, 255, 153));
        jButtonsave.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonsave.setText("Save");
        jButtonsave.addActionListener(this::jButtonsaveActionPerformed);

        jButtonDel.setBackground(new java.awt.Color(255, 0, 51));
        jButtonDel.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButtonDel.setText("Delete");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<nilaimahasiswa.model.Student>());

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<nilaimahasiswa.model.Course>());

        jButton1.setBackground(new java.awt.Color(255, 255, 153));
        jButton1.setFont(new java.awt.Font("Segoe Print", 1, 12)); // NOI18N
        jButton1.setText("Clear");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jComboBox3.setModel(new javax.swing.DefaultComboBoxModel<nilaimahasiswa.model.Lecturer>());

        jComboBox4.setModel(new javax.swing.DefaultComboBoxModel<Integer>());
        jComboBox4.addActionListener(this::jComboBox4ActionPerformed);

        jLabelInfoStudent.setBackground(new java.awt.Color(51, 204, 255));
        jLabelInfoStudent.setText("NIM: 3023992 | Prodi: Ilmu Komputer");
        jLabelInfoStudent.setOpaque(true);

        jLabelInfoCourse.setBackground(new java.awt.Color(51, 204, 255));
        jLabelInfoCourse.setText("Code: MK001 | SKS: 3");
        jLabelInfoCourse.setOpaque(true);

        jLabelSikap.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelSikap.setText("Nilai Sikap");

        jLabelUTS.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelUTS.setText("Nilai UTS");

        jLabelUAS.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelUAS.setText("Nilai UAS");

        jLabelAkhir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabelAkhir.setText("Nilai AKhir");

        javax.swing.GroupLayout jPanelFormMKLayout = new javax.swing.GroupLayout(jPanelFormMK);
        jPanelFormMK.setLayout(jPanelFormMKLayout);
        jPanelFormMKLayout.setHorizontalGroup(
            jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabelDosen)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFormMKLayout.createSequentialGroup()
                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelInfoStudent, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                .addGap(98, 98, 98)
                                .addComponent(jButtonsave))
                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabelSms)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabelInfoCourse, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jComboBox2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(51, 51, 51))
                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(jButton1)
                                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                                .addComponent(jLabelSikap)
                                                .addGap(6, 6, 6)))
                                        .addGap(45, 45, 45))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanelFormMKLayout.createSequentialGroup()
                                        .addComponent(jTextFieldSikap, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(jTextFieldUTS, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                                .addGap(47, 47, 47)
                                                .addComponent(jButtonDel))
                                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                                .addGap(44, 44, 44)
                                                .addComponent(jLabelUAS))
                                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                                .addGap(36, 36, 36)
                                                .addComponent(jTextFieldUAS, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addComponent(jLabelUTS)
                                    .addComponent(jLabelAkhir))
                                .addGap(40, 40, 40))))
                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabelFormKRS)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 286, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabelIdenMhs)
                                .addGap(217, 217, 217)
                                .addComponent(jLabelMK)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanelFormMKLayout.setVerticalGroup(
            jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabelFormKRS)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelIdenMhs)
                    .addComponent(jLabelMK))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jComboBox2, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelInfoCourse, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelInfoStudent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelDosen)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jComboBox3, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabelSms))
                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabelSikap)
                            .addComponent(jLabelUTS)
                            .addComponent(jLabelUAS))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextFieldUTS, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldUAS, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextFieldSikap, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFormMKLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 15, Short.MAX_VALUE)
                        .addComponent(jLabelAkhir)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31))
                    .addGroup(jPanelFormMKLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanelFormMKLayout.createSequentialGroup()
                                .addComponent(jComboBox4, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButtonsave, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelFormMKLayout.createSequentialGroup()
                                .addGroup(jPanelFormMKLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButtonDel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(23, 23, 23))))))
        );

        jDataInputNilai.setFont(new java.awt.Font("Segoe Print", 1, 24)); // NOI18N
        jDataInputNilai.setText("Input Nilai Mahasiswa");

        jLabelkelolaInputan.setFont(new java.awt.Font("Segoe Print", 0, 14)); // NOI18N
        jLabelkelolaInputan.setText("Menginput Nilai Berdasarkan KRS yang Telah Diregistrasi");

        jPanelDataMhs.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTableDataMhs.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Nama", "Nim", "Mata Kuliah", "SKS", "Dosen", "Nilai"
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
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanelDataMhs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jDataInputNilai)
                                    .addComponent(jLabelkelolaInputan)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanelFormMK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jTextFieldsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabelTotal)))))
                .addContainerGap(62, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jDataInputNilai)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabelkelolaInputan)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanelFormMK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextFieldsearch, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelTotal))
                .addGap(18, 18, 18)
                .addComponent(jPanelDataMhs, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonsaveActionPerformed
        Student s = (Student) jComboBox1.getSelectedItem();
        Course c = (Course) jComboBox2.getSelectedItem();
        Lecturer d = (Lecturer) jComboBox3.getSelectedItem();
        Integer sem = (Integer) jComboBox4.getSelectedItem();
        
        if (s == null) {
            JOptionPane.showMessageDialog(this, "Pilih mahasiswa terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (c == null) {
            JOptionPane.showMessageDialog(this, "Pilih mata kuliah terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (d == null) {
            JOptionPane.showMessageDialog(this, "Pilih dosen terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (sem == null) {
            JOptionPane.showMessageDialog(this, "Pilih semester terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            double sikap = Double.parseDouble(jTextFieldSikap.getText().trim());
            double uts = Double.parseDouble(jTextFieldUTS.getText().trim());
            double uas = Double.parseDouble(jTextFieldUAS.getText().trim());
            
            if (selectedKrsId > 0) {
                krsController.update(selectedKrsId, s.getNim(), c.getCode(), sikap, uts, uas, sem, "2023/2024", d.getNidn());
                JOptionPane.showMessageDialog(this, "Data Nilai KRS berhasil diperbarui!");
            } else {
                krsController.save(s.getNim(), c.getCode(), sikap, uts, uas, sem, "2023/2024", d.getNidn());
                JOptionPane.showMessageDialog(this, "Data Nilai KRS berhasil disimpan!");
            }
            clearForm();
            loadData();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Nilai Sikap, UTS, dan UAS harus berupa angka!", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Gagal menyimpan data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButtonsaveActionPerformed

    private void jButtonPrevActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonPrevActionPerformed
        if (currentPage > 1) {
            currentPage--;
            loadData();
        }
    }//GEN-LAST:event_jButtonPrevActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        clearForm();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jComboBox4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jComboBox4ActionPerformed

    private void initCustom() {
        // Table row click listener
        jTableDataMhs.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = jTableDataMhs.getSelectedRow();
                if (selectedRow >= 0 && currentKrsList != null && selectedRow < currentKrsList.size()) {
                    KRS krs = currentKrsList.get(selectedRow);
                    selectedKrsId = krs.getId();
                    
                    // Populate combo box selections
                    selectStudentByNim(krs.getNim());
                    selectCourseByCode(krs.getCourse().getCode());
                    selectLecturerByNidn(krs.getNidnDosen());
                    jComboBox4.setSelectedItem(krs.getSemester());
                    
                    // Populate text fields
                    jTextFieldSikap.setText(String.valueOf(krs.getNilaiSikap()));
                    jTextFieldUTS.setText(String.valueOf(krs.getNilaiUTS()));
                    jTextFieldUAS.setText(String.valueOf(krs.getNilaiUAS()));
                    jTextField4.setText(krs.getGrade());
                }
            }
        });

        // Add document listeners for real-time grade calculation
        javax.swing.event.DocumentListener dl = new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { updateAutomaticGrade(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { updateAutomaticGrade(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { updateAutomaticGrade(); }
        };
        jTextFieldSikap.getDocument().addDocumentListener(dl);
        jTextFieldUTS.getDocument().addDocumentListener(dl);
        jTextFieldUAS.getDocument().addDocumentListener(dl);

        // Delete button listener
        jButtonDel.addActionListener(e -> {
            if (selectedKrsId <= 0) {
                JOptionPane.showMessageDialog(this, "Pilih baris nilai yang ingin dihapus!", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirm = JOptionPane.showConfirmDialog(this, "Apakah Anda yakin ingin menghapus data nilai ini?", "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    krsController.delete(selectedKrsId);
                    JOptionPane.showMessageDialog(this, "Data nilai berhasil dihapus!");
                    clearForm();
                    loadData();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Gagal menghapus data: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Pagination buttons
        jButtonNext.addActionListener(e -> {
            if (currentPage < totalPages) {
                currentPage++;
                loadData();
            }
        });

        // Search action
        jTextFieldsearch.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            @Override
            public void insertUpdate(javax.swing.event.DocumentEvent e) { doSearch(); }
            @Override
            public void removeUpdate(javax.swing.event.DocumentEvent e) { doSearch(); }
            @Override
            public void changedUpdate(javax.swing.event.DocumentEvent e) { doSearch(); }

            private void doSearch() {
                currentPage = 1;
                loadData();
            }
        });
        
        // Also load details of student and course when they are selected in ComboBoxes
        jComboBox1.addActionListener(e -> updateStudentInfo());
        jComboBox2.addActionListener(e -> updateCourseInfo());
    }

    private void updateStudentInfo() {
        Student s = (Student) jComboBox1.getSelectedItem();
        if (s != null) {
            jLabelInfoStudent.setText("NIM: " + s.getNim() + " | Prodi: " + s.getStudyProgram());
        } else {
            jLabelInfoStudent.setText("");
        }
    }

    private void updateCourseInfo() {
        Course c = (Course) jComboBox2.getSelectedItem();
        if (c != null) {
            jLabelInfoCourse.setText("Code: " + c.getCode() + " | SKS: " + c.getSKS());
        } else {
            jLabelInfoCourse.setText("");
        }
    }

    private void selectStudentByNim(String nim) {
        if (nim == null) return;
        for (int i = 0; i < jComboBox1.getItemCount(); i++) {
            Student s = jComboBox1.getItemAt(i);
            if (s.getNim().equals(nim)) {
                jComboBox1.setSelectedIndex(i);
                break;
            }
        }
    }

    private void selectCourseByCode(String code) {
        if (code == null) return;
        for (int i = 0; i < jComboBox2.getItemCount(); i++) {
            Course c = jComboBox2.getItemAt(i);
            if (c.getCode().equals(code)) {
                jComboBox2.setSelectedIndex(i);
                break;
            }
        }
    }

    private void selectLecturerByNidn(String nidn) {
        if (nidn == null) return;
        for (int i = 0; i < jComboBox3.getItemCount(); i++) {
            Lecturer l = jComboBox3.getItemAt(i);
            if (l.getNidn().equals(nidn)) {
                jComboBox3.setSelectedIndex(i);
                break;
            }
        }
    }

    private void loadData() {
        try {
            String keyword = jTextFieldsearch.getText().trim();
            if (!keyword.isEmpty()) {
                currentKrsList = krsController.search(keyword);
                totalPages = 1;
                currentPage = 1;
            } else {
                currentKrsList = krsController.getPage(currentPage);
                totalPages = krsController.getTotalPages();
                if (totalPages == 0) totalPages = 1;
            }

            jLabelPage.setText(currentPage + " of " + totalPages);
            jLabelTotal.setText("TOTAL: " + (keyword.isEmpty() ? krsController.getTotalData() : currentKrsList.size()));

            javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jTableDataMhs.getModel();
            model.setRowCount(0);

            for (KRS k : currentKrsList) {
                String mhsName = getStudentName(k.getNim());
                String dosenName = getLecturerName(k.getNidnDosen());
                model.addRow(new Object[]{
                    mhsName,
                    k.getNim(),
                    k.getCourse().getCourseName(),
                    k.getCourse().getSKS(),
                    dosenName,
                    k.getGrade()
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String getStudentName(String nim) {
        for (int i = 0; i < jComboBox1.getItemCount(); i++) {
            Student s = jComboBox1.getItemAt(i);
            if (s.getNim().equals(nim)) {
                return s.getName();
            }
        }
        try {
            nilaimahasiswa.dao.StudentDAO dao = new nilaimahasiswa.dao.StudentDAO();
            for (Student s : dao.findAll()) {
                if (s.getNim().equals(nim)) return s.getName();
            }
        } catch (Exception e) {}
        return nim;
    }

    private String getLecturerName(String nidn) {
        if (nidn == null) return "-";
        for (int i = 0; i < jComboBox3.getItemCount(); i++) {
            Lecturer l = jComboBox3.getItemAt(i);
            if (l.getNidn().equals(nidn)) {
                return l.getName();
            }
        }
        try {
            nilaimahasiswa.dao.LecturerDAO dao = new nilaimahasiswa.dao.LecturerDAO();
            for (Lecturer l : dao.findAll()) {
                if (l.getNidn().equals(nidn)) return l.getName();
            }
        } catch (Exception e) {}
        return nidn;
    }

    private void updateAutomaticGrade() {
        try {
            String sikapStr = jTextFieldSikap.getText().trim();
            String utsStr = jTextFieldUTS.getText().trim();
            String uasStr = jTextFieldUAS.getText().trim();
            
            if (sikapStr.isEmpty() || utsStr.isEmpty() || uasStr.isEmpty()) {
                jTextField4.setText("");
                return;
            }
            
            double sikap = Double.parseDouble(sikapStr);
            double uts = Double.parseDouble(utsStr);
            double uas = Double.parseDouble(uasStr);
            
            double score = (sikap * 0.3) + (uts * 0.35) + (uas * 0.35);
            String grade = KRS.hitungGrade(score);
            jTextField4.setText(grade);
        } catch (NumberFormatException e) {
            jTextField4.setText("");
        }
    }

    private void clearForm() {
        if (jComboBox1.getItemCount() > 0) jComboBox1.setSelectedIndex(0);
        if (jComboBox2.getItemCount() > 0) jComboBox2.setSelectedIndex(0);
        if (jComboBox3.getItemCount() > 0) jComboBox3.setSelectedIndex(0);
        if (jComboBox4.getItemCount() > 0) jComboBox4.setSelectedIndex(0);
        
        jTextFieldSikap.setText("");
        jTextFieldUTS.setText("");
        jTextFieldUAS.setText("");
        jTextField4.setText("");
        selectedKrsId = -1;
        jTableDataMhs.clearSelection();
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButtonDel;
    private javax.swing.JButton jButtonNext;
    private javax.swing.JButton jButtonPrev;
    private javax.swing.JButton jButtonsave;
    private javax.swing.JComboBox<nilaimahasiswa.model.Student> jComboBox1;
    private javax.swing.JComboBox<nilaimahasiswa.model.Course> jComboBox2;
    private javax.swing.JComboBox<nilaimahasiswa.model.Lecturer> jComboBox3;
    private javax.swing.JComboBox<Integer> jComboBox4;
    private javax.swing.JLabel jDataInputNilai;
    private javax.swing.JLabel jLabelAkhir;
    private javax.swing.JLabel jLabelDataMK;
    private javax.swing.JLabel jLabelDosen;
    private javax.swing.JLabel jLabelFormKRS;
    private javax.swing.JLabel jLabelIdenMhs;
    private javax.swing.JLabel jLabelInfoCourse;
    private javax.swing.JLabel jLabelInfoStudent;
    private javax.swing.JLabel jLabelMK;
    private javax.swing.JLabel jLabelPage;
    private javax.swing.JLabel jLabelSikap;
    private javax.swing.JLabel jLabelSms;
    private javax.swing.JLabel jLabelTotal;
    private javax.swing.JLabel jLabelUAS;
    private javax.swing.JLabel jLabelUTS;
    private javax.swing.JLabel jLabelkelolaInputan;
    private javax.swing.JPanel jPanelDataMhs;
    private javax.swing.JPanel jPanelFormMK;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableDataMhs;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextFieldSikap;
    private javax.swing.JTextField jTextFieldUAS;
    private javax.swing.JTextField jTextFieldUTS;
    private javax.swing.JTextField jTextFieldsearch;
    // End of variables declaration//GEN-END:variables
}
