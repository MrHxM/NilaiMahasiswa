/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nilaimahasiswa.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Mirai
 */
public class DBConnection {
    
    private static final String URL = "jdbc:mysql://localhost:3306/db_nilai_mahasiswa";
    private static final String USER = "root"; 
    private static final String PASSWORD = "Kilohekta@1_";
    private static Connection connection;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("Koneksi Database Berhasil!");
            } catch (ClassNotFoundException e) {
                System.err.println("Driver MySQL tidak ditemukan: " + e.getMessage());
            }
        }
        return connection;
    }
}
