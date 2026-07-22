package dao;

import java.sql.*;

import db.DBConnection;
import model.Company;

public class CompanyDAO {

    Connection con = DBConnection.getConnection();

    // Add Company
    public void addCompany(Company c) {

        try {

            String sql = "INSERT INTO Companies VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, c.getCompanyId());
            ps.setString(2, c.getCompanyName());
            ps.setString(3, c.getLocation());

            int row = ps.executeUpdate();

            if(row > 0)
                System.out.println("Company Added Successfully!");

        }

        catch(Exception e) {
            e.printStackTrace();
        }

    }

    // View Companies
    public void viewCompanies() {

        try {

            String sql = "SELECT * FROM Companies";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n-------------------------------");

            while(rs.next()) {

                System.out.println("Company ID : " + rs.getInt(1));
                System.out.println("Company Name : " + rs.getString(2));
                System.out.println("Location : " + rs.getString(3));

                System.out.println("-------------------------------");

            }

        }

        catch(Exception e) {
            e.printStackTrace();
        }

    }

}