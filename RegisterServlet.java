package com.tap.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.dao.EmployeeDAO;
import com.tap.daoImpl.EmployeeDAOImpl;
import com.tap.model.Employee;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class RegisterServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String address = req.getParameter("address");
		String phonenumber = req.getParameter("phonenumber");
		int age = Integer.parseInt(req.getParameter("age"));
		
		Employee emp = new Employee(name, email, address, phonenumber, age);
		
		EmployeeDAO daoImpl = new EmployeeDAOImpl();
		
		int res = daoImpl.addEmployee(emp);
		
		PrintWriter out = resp.getWriter();
		
		if(res == 1)
		{
			out.println("Hi " + name + ", Registration is Successful");
		}
		else {
			out.println("Sorry..." + name + ", Your Registration was UnSuccessful");
		}

	}

}
