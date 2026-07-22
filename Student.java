package model;

public class Student {

    private int studentId;
    private String name;
    private String branch;
    private double gpa;
    private String skills;

    public Student() {

    }

    public Student(int studentId, String name, String branch,
                   double gpa, String skills) {

        this.studentId = studentId;
        this.name = name;
        this.branch = branch;
        this.gpa = gpa;
        this.skills = skills;

    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

}