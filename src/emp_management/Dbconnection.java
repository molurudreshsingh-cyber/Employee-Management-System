package emp_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException; // Ensure this is present

public class Dbconnection {
    
    private static final String driver = "com.mysql.cj.jdbc.Driver";
    private static final String url = "jdbc:mysql://localhost:3306/employee_management";
    private static final String user = "root";
    private static final String password = "password";
    
    public static Connection getConnnection() {
        Connection con = null;
        
        try {
        	// load driver
            Class.forName(driver);
            // create connection
            con = DriverManager.getConnection(url, user, password);
            System.out.println("database connection established");
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        
        return con;
    }
}
