package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.tap.dao.EmployeeDAO;
import com.tap.model.Employee;

public class EmployeeDAOImpl implements EmployeeDAO {

	private static final String URL = "jdbc:mysql://localhost:3306/register";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "bhoomi123";
	private static final String INSERT_EMPLOYEE = "INSERT INTO employee(name, email, address, phonenumber, age)"
			+ "VALUES(?,?,?,?,?) ";

	@Override
	public int addEmployee(Employee employee) {
		
		int res = 0;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			
			PreparedStatement preparedStatement = connection.prepareStatement(INSERT_EMPLOYEE);
			
			preparedStatement.setString(1, employee.getName());
			preparedStatement.setString(2, employee.getEmail());
			preparedStatement.setString(3, employee.getAddress());
			preparedStatement.setString(4, employee.getPhonenumber());
			preparedStatement.setInt(5, employee.getAge());
			
			res = preparedStatement.executeUpdate();
			
		} 
		catch (ClassNotFoundException e) {
			e.printStackTrace();
		} 
		catch (SQLException e) {
			e.printStackTrace();
		}		
		
		return res;
	}

}
