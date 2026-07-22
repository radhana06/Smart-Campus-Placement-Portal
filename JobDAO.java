package dao;

import java.sql.*;
import db.DBConnection;
import model.Job;

public class JobDAO {

    Connection con = DBConnection.getConnection();

    // Add Job
    public void addJob(Job job) {

        try {

            String sql = "INSERT INTO JobPostings VALUES(?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, job.getJobId());
            ps.setInt(2, job.getCompanyId());
            ps.setString(3, job.getJobRole());
            ps.setDouble(4, job.getMinGpa());
            ps.setString(5, job.getRequiredSkill());

            int row = ps.executeUpdate();

            if(row > 0)
                System.out.println("Job Added Successfully!");

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

    // View Jobs
    public void viewJobs() {

        try {

            String sql = "SELECT * FROM JobPostings";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("---------------------------------------");

            while(rs.next()) {

                System.out.println("Job ID : " + rs.getInt(1));
                System.out.println("Company ID : " + rs.getInt(2));
                System.out.println("Role : " + rs.getString(3));
                System.out.println("Minimum GPA : " + rs.getDouble(4));
                System.out.println("Required Skill : " + rs.getString(5));

                System.out.println("---------------------------------------");

            }

        } catch(Exception e) {

            e.printStackTrace();

        }

    }

}