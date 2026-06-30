package nilaimahasiswa;

import java.sql.Connection;
import java.sql.Statement;
import nilaimahasiswa.config.DBConnection;

public class DBCreator {
    public static void main(String[] args) {
        try {
            Connection conn = DBConnection.getConnection();
            if (conn == null) {
                System.out.println("Gagal terhubung ke database!");
                return;
            }
            Statement stmt = conn.createStatement();
            
            // Drop existing tables in reverse dependency order
            System.out.println("Dropping existing tables to ensure clean schema...");
            stmt.executeUpdate("DROP TABLE IF EXISTS krs");
            stmt.executeUpdate("DROP TABLE IF EXISTS students");
            stmt.executeUpdate("DROP TABLE IF EXISTS dosen");
            stmt.executeUpdate("DROP TABLE IF EXISTS mata_kuliah");
            stmt.executeUpdate("DROP TABLE IF EXISTS users");
            
            // 1. Create students table
            System.out.println("Creating table 'students'...");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS students (" +
                    "studentID INT AUTO_INCREMENT PRIMARY KEY, " +
                    "cardID VARCHAR(50), " +
                    "NIM VARCHAR(50) UNIQUE NOT NULL, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "studiProgram VARCHAR(100) NOT NULL" +
                    ")");
            
            // 2. Create view or table 'mahasiswa' to maintain compatibility with KRSDAO
            System.out.println("Creating view 'mahasiswa'...");
            stmt.executeUpdate("DROP VIEW IF EXISTS mahasiswa");
            stmt.executeUpdate("CREATE VIEW mahasiswa AS SELECT * FROM students");

            // 3. Create dosen table
            System.out.println("Creating table 'dosen'...");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS dosen (" +
                    "nidn VARCHAR(50) PRIMARY KEY, " +
                    "nama VARCHAR(100) NOT NULL, " +
                    "keahlian VARCHAR(100), " +
                    "no_hp VARCHAR(20)" +
                    ")");

            // 4. Create mata_kuliah table
            System.out.println("Creating table 'mata_kuliah'...");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS mata_kuliah (" +
                    "kode VARCHAR(50) PRIMARY KEY, " +
                    "nama VARCHAR(100) NOT NULL, " +
                    "sks INT NOT NULL, " +
                    "semester INT NOT NULL" +
                    ")");

            // 5. Create krs table
            System.out.println("Creating table 'krs'...");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS krs (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "nim VARCHAR(50) NOT NULL, " +
                    "kode_mk VARCHAR(50) NOT NULL, " +
                    "nilai_sikap DOUBLE DEFAULT 0.0, " +
                    "nilai_uts DOUBLE DEFAULT 0.0, " +
                    "nilai_uas DOUBLE DEFAULT 0.0, " +
                    "score DOUBLE DEFAULT 0.0, " +
                    "grade VARCHAR(5), " +
                    "semester INT, " +
                    "tahun_ajaran VARCHAR(20), " +
                    "nidn_dosen VARCHAR(50), " +
                    "FOREIGN KEY (nim) REFERENCES students(NIM) ON DELETE CASCADE, " +
                    "FOREIGN KEY (kode_mk) REFERENCES mata_kuliah(kode) ON DELETE CASCADE, " +
                    "FOREIGN KEY (nidn_dosen) REFERENCES dosen(nidn) ON DELETE SET NULL" +
                    ")");

            // 6. Create users table
            System.out.println("Creating table 'users'...");
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY, " +
                    "username VARCHAR(50) UNIQUE NOT NULL, " +
                    "password VARCHAR(50) NOT NULL, " +
                    "role VARCHAR(50) NOT NULL" +
                    ")");

            // 7. Insert default admin and custom user
            System.out.println("Inserting default users...");
            stmt.executeUpdate("INSERT IGNORE INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin')");
            stmt.executeUpdate("INSERT IGNORE INTO users (username, password, role) VALUES ('dosen', 'dosen123', 'dosen')");
            stmt.executeUpdate("INSERT IGNORE INTO users (username, password, role) VALUES ('spd111', 'deka22', 'admin')");
            
            // 8. Insert default lecturers
            System.out.println("Inserting default lecturers...");
            stmt.executeUpdate("INSERT IGNORE INTO dosen (nidn, nama, keahlian, no_hp) VALUES " +
                    "('D001', 'Dr. Deka', 'Pemrograman Berorientasi Objek', '081234567890'), " +
                    "('D002', 'Ir. Rassya', 'Rekayasa Perangkat Lunak', '089876543210')");

            // 9. Insert default students
            System.out.println("Inserting default students...");
            stmt.executeUpdate("INSERT IGNORE INTO students (cardID, NIM, name, studiProgram) VALUES " +
                    "('2023', '23001', 'Ahmad Dani', 'Ilmu Komputer'), " +
                    "('2023', '23002', 'Budi Santoso', 'Teknik Rekayasa Perangkat Lunak'), " +
                    "('2023', '23003', 'Citra Lestari', 'Sistem Informasi')");
            
            // 10. Insert default courses (semester 2 and 3)
            System.out.println("Inserting default courses...");
            stmt.executeUpdate("INSERT IGNORE INTO mata_kuliah (kode, nama, sks, semester) VALUES " +
                    "('A100', 'Agama', 2, 2), " +
                    "('A101', 'Web', 3, 3), " +
                    "('A102', 'English', 2, 2)");
            
            System.out.println("Database tables created and initialized successfully!");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
