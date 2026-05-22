package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import com.model.Student;
import com.utility.DBConnection;

public class StudentImp implements StudentInterface {

	Connection con = null;
	
	String status = "fail";

	@Override
	public String insertStudent(Student s) {
		try {

			DBConnection db = new DBConnection();
			con = db.getConnection();

			PreparedStatement ps = con.prepareStatement(
					"INSERT INTO student(full_name, username, email, mobile_number, age) VALUES(?,?,?,?,?)");
			ps.setString(1, s.getName());
			ps.setString(2, s.getUserName());
			ps.setString(3, s.getEmail());
			ps.setString(4, s.getMobile());
			ps.setInt(5, s.getAge());

			int n = ps.executeUpdate();

			if (n > 0) {
//				System.out.println(n + "Row Effected");
				status = "success";
			} 
			con.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return status;

	}

}
