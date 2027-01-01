import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Display_all_employees {
public static void main(String[] args) {
	String url="jdbc:mysql://localhost:3306/employee_management?user=root&password=admin";
	Connection con = null;
	PreparedStatement pstmt = null;
	ResultSet rs=null;
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		con = DriverManager.getConnection(url);
		pstmt=con.prepareStatement("select * from employee");
		rs=pstmt.executeQuery();
		while(rs.next()) {
			int empid=rs.getInt(1);
			String empname=rs.getString("emp_name");
			String empemail=rs.getString("emp_email");
			double emp_salary=rs.getDouble(4);
			int dept_id=rs.getInt(5);
			System.out.println(empid+"\t"+empname+"\t"+empemail+"\t"+emp_salary+"\t"+dept_id);
		}
		}catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
	} finally {
        try {
        	if(rs!=null) rs.close();
            if (pstmt != null) pstmt.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
}
