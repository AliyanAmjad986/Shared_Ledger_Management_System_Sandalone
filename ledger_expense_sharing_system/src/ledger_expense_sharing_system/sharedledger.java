package ledger_expense_sharing_system;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;

public class sharedledger implements jbdcconnection{
	String URL = "jdbc:mysql://localhost:3306/customerdb?serverTimezone=UTC";
    String USER = "root";
    String PASS = "1234";
    String name;
	sharedledger(String name){
	this.name = name;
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
	public void database_connection() throws Exception {
		fileconnection();
		Connection con = DriverManager.getConnection(URL, USER, PASS);
    	PreparedStatement ps = con.prepareStatement( "SELECT transactionID, customerID, customerName, amount, balance, transactionType, description, addedBy, updatedBy, createdAt, updatedAt FROM ledger_transactions");
    	
    	ResultSet rs = ps.executeQuery();
    	

    
    	System.out.printf("%-15s %-15s %-20s %-10s %-10s %-20s %-25s %-15s %-15s %-20s %-20s%n",
    	        "TransactionID", "CustomerID", "CustomerName", "Amount", "Balance",
    	        "TransactionType", "Description", "AddedBy", "UpdatedBy", "CreatedAt", "UpdatedAt");

    	System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

    	while (rs.next()) {
    	

    	    int trasactionid = rs.getInt("transactionID");
    	    int customerid = rs.getInt("customerID");
    	    String customername = rs.getString("customerName");
    	    double amount = rs.getDouble("amount");
    	    double balance = rs.getDouble("balance");
    	    String type = rs.getString("transactionType");
    	    String desctiption = rs.getString("description");
    	    String addedby = rs.getString("addedBy");
    	    String updatedby = rs.getString("updatedBy");
    	    String createdat = rs.getString("createdAt");
    	    String updatedat = rs.getString("updatedAt");

    	    System.out.printf("%-15d %-15d %-20s %-10.2f %-10.2f %-20s %-25s %-15s %-15s %-20s %-20s%n",
    	            trasactionid, customerid, customername, amount, balance,
    	            type, desctiption, addedby, updatedby, createdat, updatedat);
    	}
    	
	
	}

}
