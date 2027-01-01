import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DisplayTotalSalaryOfEmployees {
	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_management?user=root&password=admin";

        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url);

            String sql = "SELECT e.emp_id, e.emp_name, (s.basic_salary + s.bonus - s.deductions) AS total_salary FROM employee e INNER JOIN salary s ON e.emp_id = s.emp_id";

            pstmt = con.prepareStatement(sql);

            rs = pstmt.executeQuery();

            while (rs.next()) {

                System.out.println("Employee ID: " + rs.getInt("emp_id"));
                System.out.println("Employee Name: " + rs.getString("emp_name"));
                System.out.println("Total Salary: " + rs.getDouble("total_salary"));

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
