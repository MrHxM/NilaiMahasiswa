/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package nilaimahasiswa.model;

import nilaimahasiswa.model.Course;

/**
 *
 * @author RASSYA
 */
public class KRS {
    private Course  course;
    private double  score;
    private String  grade;

    private int     id;
    private String  nim;
    private int     semester;
    private String  tahunAjaran;
    private double  nilaiSikap;
    private double  nilaiUTS;
    private double  nilaiUAS;
    private String  nidnDosen;

    public KRS(Course course, double nilaiSikap) {
        this.course      = course;
        this.nilaiSikap  = nilaiSikap;
        this.score       = hitungScore(nilaiSikap, 0, 0);
        this.grade       = hitungGrade(this.score);
    }

    public static double hitungScore(double sikap, double uts, double uas) {
        return (sikap * 0.3) + (uts * 0.35) + (uas * 0.35);
    }

    public static String hitungGrade(double score) {
        if (score >= 85)      return "A";
        else if (score > 75)  return "B";
        else if (score >= 60) return "C";
        else                  return "D";
    }

    // Sesuai diagram dosen
    public String setGrade()       { 
        return hitungGrade(this.score); 
    }
    public Course getCourse()      { 
        return course; 
    }
    public double getScore()       { 
        return score; 
    }
    public String getGrade()       { 
        return grade; 
    }

    // Getter tambahan
    public int    getId()          {
        return id; 
    }
    public String getNim()         {
        return nim; 
    }
    public int    getSemester()    {
        return semester; 
    }
    public String getTahunAjaran() {
        return tahunAjaran; 
    }
    public double getNilaiSikap()  {
        return nilaiSikap; 
    }
    public double getNilaiUTS()    {
        return nilaiUTS; 
    }
    public double getNilaiUAS()    {
        return nilaiUAS; 
    }
    public String getNidnDosen()   {
        return nidnDosen; 
    }

    // Setter tambahan
    public void setId(int id) {
        this.id = id;
    }
    public void setNim(String nim) {
        this.nim = nim;
    }
    public void setCourse(Course course) {
        this.course = course;
    }
    public void setSemester(int semester) {
        this.semester = semester;
    }
    public void setTahunAjaran(String tahunAjaran) {
        this.tahunAjaran = tahunAjaran;
    }
    public void setNilaiSikap(double nilaiSikap) {
        this.nilaiSikap = nilaiSikap;
    }
    public void setNilaiUTS(double nilaiUTS) {
        this.nilaiUTS = nilaiUTS;
    }
    public void setNilaiUAS(double nilaiUAS) {
        this.nilaiUAS = nilaiUAS;
    }
    public void setScore(double score) {
        this.score = score;
    }
    public void setGrade(String grade) {
        this.grade = grade;
    }
    public void setNidnDosen(String nidnDosen) {
        this.nidnDosen = nidnDosen;
    }
}