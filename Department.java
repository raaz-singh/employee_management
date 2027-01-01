import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Department {
	public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/employee_management?user=root&password=admin";
        

        Connection con = null;
        PreparedStatement pstmt = null;

        try {
        	Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url);                         
            pstmt = con.prepareStatement("INSERT INTO department (dept_id, dept_name, dept_location) VALUES (?, ?, ?)");

            pstmt.setInt(1, 1);
            pstmt.setString(2, "HR");
            pstmt.setString(3, "Bangalore");
            pstmt.executeUpdate();

            // Step 5: Insert second department
            pstmt.setInt(1, 2);
            pstmt.setString(2, "IT");
            pstmt.setString(3, "Chennai");
            pstmt.executeUpdate();

            // Step 6: Insert third department
            pstmt.setInt(1, 3);
            pstmt.setString(2, "Finance");
            pstmt.setString(3, "Mumbai");
            pstmt.executeUpdate();

            // Step 7: Insert fourth department
            pstmt.setInt(1, 4);
            pstmt.setString(2, "Sales");
            pstmt.setString(3, "Pune");
            pstmt.executeUpdate();

            System.out.println("Department records inserted successfully!");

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
