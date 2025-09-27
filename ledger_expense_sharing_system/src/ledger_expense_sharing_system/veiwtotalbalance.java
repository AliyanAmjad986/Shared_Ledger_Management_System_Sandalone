package ledger_expense_sharing_system;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

public class veiwtotalbalance implements jbdcconnection {
String customername;
String username;
String URL = "jdbc:mysql://localhost:3306/customerdb?serverTimezone=UTC";
String USER = "root";
String PASS = "1234";

public veiwtotalbalance(String name) {
	this.username = name;
}

public void fileconnection() {
	
	try {
		
		FileInputStream fis = new FileInputStream("C:\\Users\\Dell\\eclipse-workspace\\ledger_expense_sharing_system\\src\\ledger_expense_sharing_system\\main\\resources\\customers.properties");
		 Properties props = new Properties();
            props.load(fis);
            
            
            
         	String URL = props.getProperty("db.url");
            String USER = props.getProperty("db.user");
            String PASS = props.getProperty("db.password");
            
            this.URL = URL;
            this.USER = USER;
            this.PASS = PASS;
	}catch(Exception  e){
	e.printStackTrace();
		
	}
}
	@Override
	public void database_connection() throws Exception {
		fileconnection();
		 Connection con = null;
		    PreparedStatement ps = null;
		    ResultSet rs = null;

		    double total_balance = 0.00;

		    try {
		        con = DriverManager.getConnection(URL, USER, PASS);
		        ps = con.prepareStatement("SELECT customerID, fullName, remainingbalance FROM customers");
		        rs = ps.executeQuery();

		        // Table header
		        System.out.printf("%-12s %-25s %-15s%n", "CustomerID", "CustomerName", "RemainingBalance");
		        System.out.println("---------------------------------------------------------------");

		        while (rs.next()) {
		            int customerid = rs.getInt("customerID");
		            String username = rs.getString("fullName"); // spelling fixed
		            double remainingbalance = rs.getDouble("remainingBalance");

		            // Print row
		            System.out.printf("%-12d %-25s %-15.2f%n", customerid, username, remainingbalance);

		            total_balance = total_balance + remainingbalance;
		        }

		        System.out.println("---------------------------------------------------------------");
		        System.out.printf("%-37s %-15.2f%n", "TOTAL BALANCE (All Customers):", total_balance);

		    } catch (Exception e) {
		        System.err.println("Error: " + e.getMessage());
		        e.printStackTrace();
		    } finally {
		        try {
		            if (rs != null) rs.close();
		            if (ps != null) ps.close();
		            if (con != null) con.close();
		        } catch (Exception ex) {
		            System.err.println("Error closing resources: " + ex.getMessage());
		        }
		    }
}}

