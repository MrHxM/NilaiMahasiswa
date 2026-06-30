/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nilaimahasiswa.dao;
import nilaimahasiswa.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import nilaimahasiswa.config.DBConnection;

/**
 *
 * @author Mirai
 */
public class StudentDAO {
    private Connection connection;
    public StudentDAO() {
        try {
            connection = DBConnection.getConnection();
        } catch (SQLException ex) {
            Logger.getLogger(StudentDAO.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    // create User
    public int create(Student student){
        try{
            String sql = "INSERT INTO students (cardID, NIM, name, studiProgram) VALUES(?,?,?,?)";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getNim());
            stmt.setString(3, student.getName());
            stmt.setString(4, student.getStudyProgram());
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              return 0;
        }
        
    }
     // Select/read Users
    public List<Student> getStudent(){
        List<Student> students = new ArrayList<>();
        
        try{
            String sql = "SELECT * FROM students";
            PreparedStatement stmt =connection.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            while(rs.next()){
                int id = rs.getInt("studentID");
                String cardID = rs.getString("cardID");
                String NIM = rs.getString("NIM");
                String name = rs.getString("name");
                String studiProgram = rs.getString("studiProgram");
                
                students.add(new Student(cardID,name,NIM,studiProgram));
                
            }
            
        }catch(SQLException e){
            e.printStackTrace();
        }
        return students;
    }
    // update student
    public int update(Student student){
        try{
            String sql = "UPDATE students SET cardID=?,  name=?, studiProgram=? WHERE NIM=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, student.getCardID());
            stmt.setString(2, student.getName());
            stmt.setString(3, student.getStudyProgram());
            stmt.setString(4, student.getNim());
            stmt.executeUpdate();
            return 1;            
        }catch(SQLException e){
              return 0;
        }
    }
     // Delete User
    public int delete(String nim){
        try{
            String sql = "DELETE FROM students  WHERE NIM=?";
            PreparedStatement stmt =connection.prepareStatement(sql);
            stmt.setString(1, nim);
            stmt.executeUpdate();
            return 1;
            
        }catch(SQLException e){
              //e.printStackTrace();
              return 0;
        }
    }

    public List<Student> findPaged(int halaman, int DATA_PER_HALAMAN) {
        List<Student> students = new ArrayList<>();
        try {
            String sql = "SELECT * FROM students ORDER BY NIM LIMIT ? OFFSET ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, DATA_PER_HALAMAN);
            stmt.setInt(2, (halaman - 1) * DATA_PER_HALAMAN);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                students.add(new Student(
                    rs.getString("cardID"),
                    rs.getString("name"),
                    rs.getString("NIM"),
                    rs.getString("studiProgram")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public List<Student> findAll() {
        return getStudent();
    }

    public List<Student> findByKeyword(String trim) {
        List<Student> students = new ArrayList<>();
        try {
            String sql = "SELECT * FROM students WHERE NIM LIKE ? OR name LIKE ? OR studiProgram LIKE ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            String key = "%" + trim + "%";
            stmt.setString(1, key);
            stmt.setString(2, key);
            stmt.setString(3, key);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                students.add(new Student(
                    rs.getString("cardID"),
                    rs.getString("name"),
                    rs.getString("NIM"),
                    rs.getString("studiProgram")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    public int count() {
        try {
            String sql = "SELECT COUNT(*) FROM students";
            PreparedStatement stmt = connection.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public boolean isNimExists(String nim) {
        try {
            String sql = "SELECT COUNT(*) FROM students WHERE NIM = ?";
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setString(1, nim);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void insert(Student student) {
        create(student);
    }
    
}
