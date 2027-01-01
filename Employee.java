import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Employee {
	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_management?user=root&password=admin";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url);
            pstmt = con.prepareStatement("INSERT INTO employee (emp_id, emp_name, emp_email, emp_salary, dept_id) VALUES (?, ?, ?, ?, ?)");

            // Step 4: Insert first employee
            pstmt.setInt(1, 101);
            pstmt.setString(2, "Rahul");
            pstmt.setString(3, "rahul@gmail.com");
            pstmt.setDouble(4, 35000);
            pstmt.setInt(5, 1);
            pstmt.executeUpdate();

            // Step 5: Insert second employee
            pstmt.setInt(1, 102);
            pstmt.setString(2, "Priya");
            pstmt.setString(3, "priya@gmail.com");
            pstmt.setDouble(4, 45000);
            pstmt.setInt(5, 2);
            pstmt.executeUpdate();

            // Step 6: Insert third employee
            pstmt.setInt(1, 103);
            pstmt.setString(2, "Amit");
            pstmt.setString(3, "amit@gmail.com");
            pstmt.setDouble(4, 50000);
            pstmt.setInt(5, 3);
            pstmt.executeUpdate();

            // Step 7: Insert fourth employee
            pstmt.setInt(1, 104);
            pstmt.setString(2, "Sneha");
            pstmt.setString(3, "sneha@gmail.com");
            pstmt.setDouble(4, 40000);
            pstmt.setInt(5, 4);
            pstmt.executeUpdate();

            System.out.println("Employee records inserted successfully!");

        } catch (ClassNotFoundException |SQLException e) {
            e.printStackTrace();

        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
