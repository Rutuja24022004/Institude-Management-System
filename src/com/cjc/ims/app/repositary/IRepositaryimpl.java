package com.cjc.ims.app.repositary;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.cjc.ims.app.model.Batch;
import com.cjc.ims.app.model.Course;
import com.cjc.ims.app.model.Faculty;
import com.cjc.ims.app.model.Student;

public class IRepositaryimpl implements IRepositary {

	@Override
	public void saveCourse(Course c) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
			
				String sql= "insert into course values(?,?)";
				PreparedStatement pr=con.prepareStatement(sql);
				pr.setInt(1, c.getCid());
				pr.setString(2, c.getCname());

				
				pr.executeUpdate();
				System.out.println("course added succesfully");
				pr.close();
				
				con.close();
			}
			catch (Exception e) {
				// TODO: handle exception
			}	
	}

	@Override
	public List<com.cjc.ims.app.model.Course> getAllCourse() {
		List<Course>list= new ArrayList<>();
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
			
				
	        String sql = "select * from course";
				PreparedStatement pr=	con.prepareStatement(sql);
				
				
			ResultSet rs= 	pr.executeQuery();
				while(rs.next()) {
					Course c = new Course();
					c.setCid(rs.getInt("cid"));
					c.setCname(rs.getString("cname"));
					list.add(c);
					System.out.println("course added succesfully in db ");
				
				}
				
				pr.close();
			
				con.close();
			}
			catch (Exception e) {
				// TODO: handle exception
			}

		return null;
	}

	@Override
	public void saveFaculty(com.cjc.ims.app.model.Faculty f) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
			String sql = "insert into faculty values(?,?,?)";
			
		PreparedStatement ps=	con.prepareStatement(sql);
		 ps.setInt(1, f.getFid());                  
	        ps.setString(2, f.getFname());             
	        ps.setInt(3, f.getCourse().getCid());
		
		ps.executeUpdate();
		System.out.println("Faculty added successfully to DB!");
		ps.close();
		con.close();
        
		}catch (Exception e) {
			// TODO: handle exception
		}

	}

	@Override
	public List<com.cjc.ims.app.model.Faculty> getAllFaculty() {
		// TODO Auto-generated method stub
		List<Faculty>list = new ArrayList<Faculty>();
		try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
		String sql = "select * from faculty";
		  
		
PreparedStatement ps  =con.prepareStatement(sql);

ResultSet rs = 	ps.executeQuery();
while(rs.next()) {
	 Course c = new Course();
     c.setCid(rs.getInt("cid"));
     c.setCname(rs.getString("cname"));
     
     Faculty f = new Faculty();
     f.setFid(rs.getInt("fid"));
     f.setFname(rs.getString("fname"));
     f.setCourse(c);
     
     list.add(f);
	
}	}
		catch (Exception e) {
			// TODO: handle exception
		}
		

		return null;
	}

	@Override
	public void saveBatch(com.cjc.ims.app.model.Batch b) {
		// TODO Auto-generated method stub
		String sql = "INSERT INTO batch VALUES (?, ?, ?)"; 
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
		
             PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, b.getBid());
            ps.setString(2, b.getBname());
            ps.setInt(3, b.getFaculty().getFid());
            ps.executeUpdate();
        }
             catch (Exception e) {
            e.printStackTrace();
        }

	}

	@Override
	public List<com.cjc.ims.app.model.Batch> getAllBatch() {
		// TODO Auto-generated method stub
		List<Batch> list = new ArrayList<>();
        String sql = "SELECT b.bid, b.bname, f.fid, f.fname, c.cid, c.cname "
                   + "FROM batch b "
                   + "JOIN faculty f ON b.fid = f.fid "
                   + "JOIN course c ON f.cid = c.cid";
        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
             

            while (rs.next()) {
                Course c = new Course();
                c.setCid(rs.getInt("cid"));
                c.setCname(rs.getString("cname"));

                Faculty f = new Faculty();
                f.setFid(rs.getInt("fid"));
                f.setFname(rs.getString("fname"));
                f.setCourse(c);
                 
                Batch b = new Batch();
                b.setBid(rs.getInt("bid"));
                b.setBname(rs.getString("bname"));
                b.setFaculty(f);

                list.add(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

		return null;
	}

	@Override
	public void saveStudent(com.cjc.ims.app.model.Student s) {
		// TODO Auto-generated method stub
		 String sql = "INSERT INTO student (sid, sname, bid) VALUES (?, ?, ?)";
	        try {
	        	Class.forName("com.mysql.cj.jdbc.Driver");
				Connection con =	DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

	        
	             PreparedStatement ps = con.prepareStatement(sql);
	            ps.setInt(1, s.getSid());
	            ps.setString(2, s.getSname());
	            ps.setInt(3, s.getBatch().getBid());
	            ps.executeUpdate();
	        } catch (Exception e) {
	         
	        	e.printStackTrace();
	        }

	}

	@Override
	public List<com.cjc.ims.app.model.Student> getAllStudents() {
		// TODO Auto-generated method stub
		List<Student> list = new ArrayList<>();
	    String sql = "SELECT s.sid, s.sname, b.bid, b.bname, f.fid, f.fname, c.cid, c.cname "
	               + "FROM student s "
	               + "JOIN batch b ON s.bid = b.bid "
	               + "JOIN faculty f ON b.fid = f.fid "
	               + "JOIN course c ON f.cid = c.cid";

	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/ims", "root", "root");

	        PreparedStatement ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Course c = new Course();
	            c.setCid(rs.getInt("cid"));

	            c.setCname(rs.getString("cname"));

	            Faculty f = new Faculty();
	            f.setFid(rs.getInt("fid"));
	            f.setFname(rs.getString("fname"));
	            f.setCourse(c);

	            Batch b = new Batch();
	            b.setBid(rs.getInt("bid"));
	            b.setBname(rs.getString("bname"));
	            b.setFaculty(f);

	            Student s = new Student();
	            s.setSid(rs.getInt("sid"));
	            s.setSname(rs.getString("sname"));
	            s.setBatch(b);

	            list.add(s);
	        }

	        // Close connections
	        rs.close();
	        ps.close();
	        con.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }


		return null;
	}

}

