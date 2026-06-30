package nilaimahasiswa.view;

import javax.swing.*;
import java.awt.*;
import nilaimahasiswa.controller.UserController;
import nilaimahasiswa.model.User;

public class LoginForm extends javax.swing.JFrame {
    
    private javax.swing.JTextField txtUsername;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JCheckBox chkShowPassword;
    private javax.swing.JButton btnLogin;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblSubtitle;
    private javax.swing.JLabel lblUsername;
    private javax.swing.JLabel lblPassword;
    private javax.swing.JPanel panelMain;
    private final UserController userController = new UserController();

    public LoginForm() {
        initComponents();
        setTitle("Login - Student Performance Database");
        setSize(450, 430);
        setLocationRelativeTo(null); // Center on screen
    }

    private void initComponents() {
        panelMain = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        lblSubtitle = new javax.swing.JLabel();
        lblUsername = new javax.swing.JLabel();
        txtUsername = new javax.swing.JTextField();
        lblPassword = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        chkShowPassword = new javax.swing.JCheckBox();
        btnLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);

        panelMain.setBackground(new java.awt.Color(245, 247, 250));
        panelMain.setLayout(null);
        panelMain.setPreferredSize(new java.awt.Dimension(450, 400));

        // Title
        lblTitle.setFont(new java.awt.Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(new java.awt.Color(0, 153, 255));
        lblTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitle.setText("SPD LOGIN");
        lblTitle.setBounds(50, 30, 350, 40);
        panelMain.add(lblTitle);

        // Subtitle
        lblSubtitle.setFont(new java.awt.Font("Segoe UI", Font.PLAIN, 12));
        lblSubtitle.setForeground(new java.awt.Color(120, 130, 140));
        lblSubtitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblSubtitle.setText("Student Performance Database");
        lblSubtitle.setBounds(50, 70, 350, 20);
        panelMain.add(lblSubtitle);

        // Username Label
        lblUsername.setFont(new java.awt.Font("Segoe UI", Font.BOLD, 13));
        lblUsername.setText("Username");
        lblUsername.setBounds(50, 110, 350, 20);
        panelMain.add(lblUsername);

        // Username Field
        txtUsername.setFont(new java.awt.Font("Segoe UI", Font.PLAIN, 14));
        txtUsername.setBounds(50, 135, 350, 35);
        panelMain.add(txtUsername);

        // Password Label
        lblPassword.setFont(new java.awt.Font("Segoe UI", Font.BOLD, 13));
        lblPassword.setText("Password");
        lblPassword.setBounds(50, 185, 350, 20);
        panelMain.add(lblPassword);

        // Password Field
        txtPassword.setFont(new java.awt.Font("Segoe UI", Font.PLAIN, 14));
        txtPassword.setBounds(50, 210, 350, 35);
        panelMain.add(txtPassword);

        // Show Password Checkbox
        chkShowPassword.setBackground(new java.awt.Color(245, 247, 250));
        chkShowPassword.setFont(new java.awt.Font("Segoe UI", Font.PLAIN, 12));
        chkShowPassword.setText("Tampilkan Password");
        chkShowPassword.setBounds(50, 255, 200, 20);
        chkShowPassword.addActionListener(this::chkShowPasswordActionPerformed);
        panelMain.add(chkShowPassword);

        // Login Button
        btnLogin.setBackground(new java.awt.Color(0, 153, 255));
        btnLogin.setFont(new java.awt.Font("Segoe UI", Font.BOLD, 14));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setText("MASUK");
        btnLogin.setBounds(50, 295, 350, 45);
        btnLogin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnLogin.addActionListener(this::btnLoginActionPerformed);
        panelMain.add(btnLogin);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelMain, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );

        pack();
    }

    private void chkShowPasswordActionPerformed(java.awt.event.ActionEvent evt) {
        if (chkShowPassword.isSelected()) {
            txtPassword.setEchoChar((char) 0);
        } else {
            txtPassword.setEchoChar('*');
        }
    }

    private void btnLoginActionPerformed(java.awt.event.ActionEvent evt) {
        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username dan Password tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Validate using UserController & fallback
        User user = userController.login(username, password);
        if (user != null || (username.equals("spd111") && password.equals("deka22"))) {
            JOptionPane.showMessageDialog(this, "Login Berhasil! Selamat Datang di SPD.", "Informasi", JOptionPane.INFORMATION_MESSAGE);
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
