package main;

import java.util.Scanner;

import dao.ApplicationDAO;
import dao.CompanyDAO;
import dao.JobDAO;
import dao.StudentDAO;

import model.Company;
import model.Job;
import model.Student;

import util.Menu;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO studentDAO = new StudentDAO();
        CompanyDAO companyDAO = new CompanyDAO();
        JobDAO jobDAO = new JobDAO();
        ApplicationDAO applicationDAO = new ApplicationDAO();

        int choice;

        do {

            Menu.showMenu();

            choice = sc.nextInt();

            switch(choice) {

            case 1:

                System.out.print("Student ID : ");
                int sid = sc.nextInt();
                sc.nextLine();

                System.out.print("Name : ");
                String sname = sc.nextLine();

                System.out.print("Branch : ");
                String branch = sc.nextLine();

                System.out.print("GPA : ");
                double gpa = sc.nextDouble();
                sc.nextLine();

                System.out.print("Skills : ");
                String skill = sc.nextLine();

                Student s = new Student(sid,sname,branch,gpa,skill);

                studentDAO.addStudent(s);

                break;

            case 2:

                studentDAO.viewStudents();

                break;

            case 3:

                System.out.print("Company ID : ");
                int cid = sc.nextInt();
                sc.nextLine();

                System.out.print("Company Name : ");
                String cname = sc.nextLine();

                System.out.print("Location : ");
                String location = sc.nextLine();

                Company c = new Company(cid,cname,location);

                companyDAO.addCompany(c);

                break;

            case 4:

                companyDAO.viewCompanies();

                break;

            case 5:

                System.out.print("Job ID : ");
                int jid = sc.nextInt();

                System.out.print("Company ID : ");
                int companyId = sc.nextInt();
                sc.nextLine();

                System.out.print("Job Role : ");
                String role = sc.nextLine();

                System.out.print("Minimum GPA : ");
                double minGpa = sc.nextDouble();
                sc.nextLine();

                System.out.print("Required Skill : ");
                String reqSkill = sc.nextLine();

                Job job = new Job(jid,companyId,role,minGpa,reqSkill);

                jobDAO.addJob(job);

                break;

            case 6:

                jobDAO.viewJobs();

                break;

            case 7:

                System.out.print("Application ID : ");
                int appId = sc.nextInt();

                System.out.print("Student ID : ");
                int stuId = sc.nextInt();

                System.out.print("Job ID : ");
                int jobId = sc.nextInt();

                applicationDAO.applyJob(appId, stuId, jobId);

                break;

            case 8:

                applicationDAO.viewApplications();

                break;

            case 9:

                System.out.println("Thank You!");

                break;

            default:

                System.out.println("Invalid Choice!");

            }

        } while(choice != 9);

        sc.close();

    }

}