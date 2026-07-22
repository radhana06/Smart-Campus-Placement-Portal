package dao;

import java.sql.*;

import db.DBConnection;

public class ApplicationDAO {

    Connection con = DBConnection.getConnection();

    // Apply for Job
    public void applyJob(int applicationId, int studentId, int jobId) {

        try {

            // Get Student Details
            String studentSql = "SELECT gpa, skills FROM Students WHERE student_id = ?";

            PreparedStatement ps1 = con.prepareStatement(studentSql);
            ps1.setInt(1, studentId);

            ResultSet rs1 = ps1.executeQuery();

            // Get Job Details
            String jobSql = "SELECT min_gpa, required_skill FROM JobPostings WHERE job_id = ?";

            PreparedStatement ps2 = con.prepareStatement(jobSql);
            ps2.setInt(1, jobId);

            ResultSet rs2 = ps2.executeQuery();

            if (rs1.next() && rs2.next()) {

                double studentGpa = rs1.getDouble("gpa");
                String studentSkills = rs1.getString("skills");

                double minGpa = rs2.getDouble("min_gpa");
                String requiredSkills = rs2.getString("required_skill");

                // Convert to lowercase
                studentSkills = studentSkills.toLowerCase();
                requiredSkills = requiredSkills.toLowerCase();

                // Split required skills
                String[] skills = requiredSkills.split(",");

                boolean skillMatched = true;

                for (String skill : skills) {

                    skill = skill.trim();

                    if (!studentSkills.contains(skill)) {
                        skillMatched = false;
                        break;
                    }
                }

                String status;

                if (studentGpa >= minGpa && skillMatched) {
                    status = "Eligible";
                } else {
                    status = "Not Eligible";
                }

                // Insert Application
                String insertSql = "INSERT INTO Applications VALUES(?,?,?,?)";

                PreparedStatement ps3 = con.prepareStatement(insertSql);

                ps3.setInt(1, applicationId);
                ps3.setInt(2, studentId);
                ps3.setInt(3, jobId);
                ps3.setString(4, status);

                int row = ps3.executeUpdate();

                if (row > 0) {
                    System.out.println("\nApplication Submitted Successfully!");
                    System.out.println("Application Status : " + status);
                }

            } else {

                System.out.println("Student ID or Job ID not found.");

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    // View Applications
    public void viewApplications() {

        try {

            String sql = "SELECT * FROM Applications";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== APPLICATIONS ==========");

            while (rs.next()) {

                System.out.println("Application ID : " + rs.getInt("application_id"));
                System.out.println("Student ID     : " + rs.getInt("student_id"));
                System.out.println("Job ID         : " + rs.getInt("job_id"));
                System.out.println("Status         : " + rs.getString("status"));

                System.out.println("-----------------------------------");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}