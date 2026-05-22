package com.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.dao.StudentImp;
import com.model.Student;

/**
 * Servlet implementation class Registration
 */
@WebServlet("/Registration")
public class Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Default constructor.
	 */
	public Registration() {

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String name = request.getParameter("FullName");
		String userName = request.getParameter("Username");
		String email = request.getParameter("Email Address");
		String mobile = request.getParameter("Mobile Number");
		String age = request.getParameter("Age");

		System.out.println(name);
		System.out.println(userName);
		System.out.println(email);
		System.out.println(mobile);
		System.out.println(age);

		Student s = new Student();
		s.setName(name);
		s.setUserName(userName);
		s.setEmail(email);
		s.setMobile(mobile);
		s.setAge(Integer.parseInt(age));

		System.out.println(s);

		StudentImp sd = new StudentImp();
		String status = sd.insertStudent(s);

		if (status.equals("success")) {
			RequestDispatcher rd = request.getRequestDispatcher("login.html");
			rd.forward(request, response);

		} else {

			RequestDispatcher rd = request.getRequestDispatcher("index.html");
			rd.forward(request, response);

		}

	}

}
