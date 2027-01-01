import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisplayDepartmentsWithEmployees {
	public static void main(String[] args) {

	    String url = "jdbc:mysql://localhost:3306/employee_management?user=root&password=admin";
		Connection con = null;
	    PreparedStatement pstmt = null;
	    ResultSet rs = null;

	        try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        con = DriverManager.getConnection(url);
	        String sql = "SELECT d.dept_id, d.dept_name, e.emp_name FROM department d LEFT JOIN employee e ON d.dept_id = e.dept_id";
	        pstmt = con.prepareStatement(sql);
	        rs = pstmt.executeQuery();

	        while (rs.next()) {
	            System.out.println("Department ID: " + rs.getInt("dept_id"));
	            System.out.println("Department Name: " + rs.getString("dept_name"));
	            System.out.println("Employee Name: " + rs.getString("emp_name"));
	            System.out.println("--------------------------------");
	            }

	        } catch (ClassNotFoundException | SQLException e) {
	            e.printStackTrace();
	        } finally {
	            try {
	                if (rs != null) rs.close();
	                if (pstmt != null) pstmt.close();
	                if (con != null) con.close();
	            } catch (SQLException e) {
	            	e.printStackTrace();
	            }
	        }
	    }
}
