import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Salary {
	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_management?user=root&password=admin";

        Connection con = null;
        PreparedStatement pstmt = null;

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url);

            pstmt = con.prepareStatement("INSERT INTO salary (salary_id, emp_id, basic_salary, bonus, deductions) VALUES (?, ?, ?, ?, ?)");

            pstmt.setInt(1, 1);
            pstmt.setInt(2, 101);
            pstmt.setDouble(3, 35000);
            pstmt.setDouble(4, 5000);
            pstmt.setDouble(5, 1000);
            pstmt.executeUpdate();

            // Step 5: Insert second record
            pstmt.setInt(1, 2);
            pstmt.setInt(2, 102);
            pstmt.setDouble(3, 45000);
            pstmt.setDouble(4, 6000);
            pstmt.setDouble(5, 1500);
            pstmt.executeUpdate();

            // Step 6: Insert third record
            pstmt.setInt(1, 3);
            pstmt.setInt(2, 103);
            pstmt.setDouble(3, 50000);
            pstmt.setDouble(4, 7000);
            pstmt.setDouble(5, 2000);
            pstmt.executeUpdate();

            // Step 7: Insert fourth record
            pstmt.setInt(1, 4);
            pstmt.setInt(2, 104);
            pstmt.setDouble(3, 40000);
            pstmt.setDouble(4, 4000);
            pstmt.setDouble(5, 1000);
            pstmt.executeUpdate();

            System.out.println("Salary records inserted successfully!");

        } catch (ClassNotFoundException | SQLException e) {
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
