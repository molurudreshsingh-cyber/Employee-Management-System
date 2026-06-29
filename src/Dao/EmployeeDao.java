package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import emp_management.Dbconnection;
import model.Employee;

public class EmployeeDao {
	
	public boolean addEmployee(Employee emp) {
		Connection con = null;
	    PreparedStatement ps = null;

	    String sql = "INSERT INTO employee VALUES(?,?,?,?,?,?)";
	    try {
	    	con = Dbconnection.getConnnection();
	    	ps = con.prepareStatement(sql);
	    	
	    	 ps.setInt(1, emp.getId());
	         ps.setString(2, emp.getName());
	         ps.setString(3, emp.getGender());
	         ps.setInt(4, emp.getAge());
	         ps.setString(5, emp.getDepartment());
	         ps.setDouble(6, emp.getSalary());

	         // Execute Query
	         int rows = ps.executeUpdate();
	         if (rows > 0) {
	        	 return true;
	         }
	    } catch (SQLException e) {
	    	e.printStackTrace();
	    } finally {
	    	try {
	    		if(ps != null)
	    			ps.close();
	    		if(con != null)
	    			con.close();
	    	} catch(SQLException e) {
	    		e.printStackTrace();
	    	}
	    }
	    
	    return false;
	}
	public Employee fetchEmployee(int id) {

	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    String sql = "SELECT * FROM employee WHERE id = ?";

	    try {

	        // Get Connection
	        con = Dbconnection.getConnnection();

	        // Prepare SQL Statement
	        ps = con.prepareStatement(sql);

	        // Set ID
	        ps.setInt(1, id);

	        // Execute Query
	        rs = ps.executeQuery();

	        // Check if record exists
	        if (rs.next()) {

	            Employee emp = new Employee();

	            emp.setId(rs.getInt("id"));
	            emp.setName(rs.getString("name"));
	            emp.setGender(rs.getString("gender"));
	            emp.setAge(rs.getInt("age"));
	            emp.setDepartment(rs.getString("department"));
	            emp.setSalary(rs.getDouble("salary"));

	            return emp;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {

	        try {

	            if (rs != null)
	                rs.close();

	            if (ps != null)
	                ps.close();

	            if (con != null)
	                con.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return null;
	}
	public List<Employee> fetchAllEmployees() {

	    Connection con = null;
	    PreparedStatement ps = null;
	    ResultSet rs = null;

	    List<Employee> employees = new ArrayList<>();

	    String sql = "SELECT * FROM employee";

	    try {

	        // Get database connection
	        con = Dbconnection.getConnnection();

	        // Prepare SQL query
	        ps = con.prepareStatement(sql);

	        // Execute query
	        rs = ps.executeQuery();

	        // Read all records
	        while (rs.next()) {

	            Employee emp = new Employee();

	            emp.setId(rs.getInt("id"));
	            emp.setName(rs.getString("name"));
	            emp.setGender(rs.getString("gender"));
	            emp.setAge(rs.getInt("age"));
	            emp.setDepartment(rs.getString("department"));
	            emp.setSalary(rs.getDouble("salary"));

	            // Add employee object to list
	            employees.add(emp);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();

	    } finally {

	        try {

	            if (rs != null)
	                rs.close();

	            if (ps != null)
	                ps.close();

	            if (con != null)
	                con.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return employees;
	}
	
	public boolean updateEmployee(Employee emp) {

	    Connection con = null;
	    PreparedStatement ps = null;

	    String sql = "UPDATE employee SET name=?, gender=?, age=?, department=?, salary=? WHERE id=?";

	    try {

	        con = Dbconnection.getConnnection();

	        ps = con.prepareStatement(sql);

	        ps.setString(1, emp.getName());
	        ps.setString(2, emp.getGender());
	        ps.setInt(3, emp.getAge());
	        ps.setString(4, emp.getDepartment());
	        ps.setDouble(5, emp.getSalary());
	        ps.setInt(6, emp.getId());

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            return true;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {

	        try {

	            if (ps != null)
	                ps.close();

	            if (con != null)
	                con.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return false;
	}
	
	public boolean deleteEmployee(int id) {

	    Connection con = null;
	    PreparedStatement ps = null;

	    String sql = "DELETE FROM employee WHERE id = ?";

	    try {

	        con = Dbconnection.getConnnection();

	        ps = con.prepareStatement(sql);

	        ps.setInt(1, id);

	        int rows = ps.executeUpdate();

	        if (rows > 0) {
	            return true;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    } finally {

	        try {

	            if (ps != null)
	                ps.close();

	            if (con != null)
	                con.close();

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return false;
	}
}
