import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CountEmployeesByDepartment {
	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_management?user=root&password=admin";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url);

            String sql = "SELECT d.dept_name, COUNT(e.emp_id) AS total_employees FROM department d LEFT JOIN employee e ON d.dept_id = e.dept_id GROUP BY d.dept_id, d.dept_name";

            pstmt = con.prepareStatement(sql);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                System.out.println("Department Name: " + rs.getString("dept_name"));
                System.out.println("Total Employees: " + rs.getInt("total_employees"));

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
