package com.cjc.ims.app.serviceimpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.cjc.ims.app.model.Batch;
import com.cjc.ims.app.model.Course;
import com.cjc.ims.app.model.Faculty;
import com.cjc.ims.app.model.Student;
import com.cjc.ims.app.servicei.Cjc;

public class Karvenagar implements Cjc{
	

		List<Course> clist=new ArrayList<>();
		List<Faculty> flist=new ArrayList<>();
		List<Batch> blist=new ArrayList<>();
		List<Student> slist=new ArrayList<>();
		
		Scanner sc = new Scanner(System.in);
		
		
		Batch b = new Batch();
		Student s = new Student ();
		  public void addCourse() {
		        System.out.println("Enter Course ID: ");
		        int cid = sc.nextInt();
		        System.out.println("Enter Course Name: ");
		        String cname = sc.next();

		        try {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

		            String sql = "INSERT INTO course (cid, cname) VALUES (?, ?)";
		            PreparedStatement ps = con.prepareStatement(sql);
		            ps.setInt(1, cid);
		            ps.setString(2, cname);
		            ps.executeUpdate();

		            System.out.println("✅ Course added successfully!");
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    public void addFaculty() {
		        System.out.println("Enter Faculty ID: ");
		        int fid = sc.nextInt();
		        System.out.println("Enter Faculty Name: ");
		        String fname = sc.next();
		        System.out.println("Enter Course ID: ");
		        int cid = sc.nextInt();

		        try {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

		            String sql = "INSERT INTO faculty (fid, fname, cid) VALUES (?, ?, ?)";
		            PreparedStatement ps = con.prepareStatement(sql);
		            ps.setInt(1, fid);
		            ps.setString(2, fname);
		            ps.setInt(3, cid);
		            ps.executeUpdate();

		            System.out.println("✅ Faculty added successfully!");
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    public void addBatch() {
		        System.out.println("Enter Batch ID: ");
		        int bid = sc.nextInt();
		        System.out.println("Enter Batch Name: ");
		        String bname = sc.next();
		        System.out.println("Enter Faculty ID: ");
		        int fid = sc.nextInt();

		        try {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
		            String sql = "INSERT INTO batch (bid, bname, fid) VALUES (?, ?, ?)";
		            PreparedStatement ps = con.prepareStatement(sql);
		            ps.setInt(1, bid);
		            ps.setString(2, bname);
		            ps.setInt(3, fid);
		            ps.executeUpdate();

		            System.out.println("✅ Batch added successfully!");
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    public void addStudent() {
		        System.out.println("Enter Student ID: ");
		        int sid = sc.nextInt();
		        System.out.println("Enter Student Name: ");
		        String sname = sc.next();
		        System.out.println("Enter Batch ID: ");
		        int bid = sc.nextInt();

		        try {
		            Class.forName("com.mysql.cj.jdbc.Driver");
		            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

		            String sql = "INSERT INTO student (sid, sname, bid) VALUES (?, ?, ?)";
		            PreparedStatement ps = con.prepareStatement(sql);
		            ps.setInt(1, sid);
		            ps.setString(2, sname);
		            ps.setInt(3, bid);
		            ps.executeUpdate();

		            System.out.println("✅ Student added successfully!");
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    // ========================= VIEW METHODS ==========================

		    public void viewCourse() {
		        try {
		        	 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
		            String sql = "SELECT * FROM course";
		            Statement st = con.createStatement();
		            ResultSet rs = st.executeQuery(sql);

		            System.out.println("\n===== COURSE LIST =====");
		            while (rs.next()) {
		                System.out.println("Course ID   : " + rs.getInt("cid"));
		                System.out.println("Course Name : " + rs.getString("cname"));
		                System.out.println("------------------------");
		            }
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    public void viewFaculty() {
		        try {
		        	 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
		            String sql = "SELECT f.fid, f.fname, c.cname FROM faculty f JOIN course c ON f.cid = c.cid";
		            Statement st = con.createStatement();
		            ResultSet rs = st.executeQuery(sql);

		            System.out.println("\n===== FACULTY LIST =====");
		            while (rs.next()) {
		                System.out.println("Faculty ID   : " + rs.getInt("fid"));
		                System.out.println("Faculty Name : " + rs.getString("fname"));
		                System.out.println("Course Name  : " + rs.getString("cname"));
		                System.out.println("------------------------");
		            }
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    public void viewBatch() {
		        try {
		        	 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");		            String sql = """
		                SELECT b.bid, b.bname, f.fname, c.cname 
		                FROM batch b 
		                JOIN faculty f ON b.fid = f.fid 
		                JOIN course c ON f.cid = c.cid
		                """;
		            Statement st = con.createStatement();
		            ResultSet rs = st.executeQuery(sql);

		            System.out.println("\n===== BATCH LIST =====");
		            while (rs.next()) {
		                System.out.println("Batch ID     : " + rs.getInt("bid"));
		                System.out.println("Batch Name   : " + rs.getString("bname"));
		                System.out.println("Faculty Name : " + rs.getString("fname"));
		                System.out.println("Course Name  : " + rs.getString("cname"));
		                System.out.println("------------------------");
		            }
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }

		    public void viewStudent() {
		        try {
		        	 Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
		            String sql = """
		                SELECT s.sid, s.sname, b.bname, f.fname, c.cname
		                FROM student s
		                JOIN batch b ON s.bid = b.bid
		                JOIN faculty f ON b.fid = f.fid
		                JOIN course c ON f.cid = c.cid
		                """;
		            Statement st = con.createStatement();
		            ResultSet rs = st.executeQuery(sql);

		            System.out.println("\n===== STUDENT LIST =====");
		            while (rs.next()) {
		                System.out.println("Student ID   : " + rs.getInt("sid"));
		                System.out.println("Student Name : " + rs.getString("sname"));
		                System.out.println("Batch Name   : " + rs.getString("bname"));
		                System.out.println("Faculty Name : " + rs.getString("fname"));
		                System.out.println("Course Name  : " + rs.getString("cname"));
		                System.out.println("------------------------");
		            }
		            con.close();
		        } catch (Exception e) {
		            e.printStackTrace();
		        }
		    }
	}