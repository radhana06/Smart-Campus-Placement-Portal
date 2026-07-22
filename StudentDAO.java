package dao;

import java.sql.*;

import db.DBConnection;
import model.Student;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    // Add Student
    public void addStudent(Student s) {

        try {

            String sql = "INSERT INTO Students VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getBranch());
            ps.setDouble(4, s.getGpa());
            ps.setString(5, s.getSkills());

            int row = ps.executeUpdate();

            if(row > 0)
                System.out.println("Student Added Successfully!");

        }

        catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Students
    public void viewStudents() {

        try {

            String sql = "SELECT * FROM Students";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n-------------------------------");

            while(rs.next()) {

                System.out.println("ID : " + rs.getInt(1));
                System.out.println("Name : " + rs.getString(2));
                System.out.println("Branch : " + rs.getString(3));
                System.out.println("GPA : " + rs.getDouble(4));
                System.out.println("Skills : " + rs.getString(5));

                System.out.println("-------------------------------");

            }

        }

        catch(Exception e) {
            e.printStackTrace();
        }

    }

}