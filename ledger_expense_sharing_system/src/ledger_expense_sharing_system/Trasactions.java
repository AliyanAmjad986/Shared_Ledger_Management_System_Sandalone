package ledger_expense_sharing_system;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import java.util.Scanner;

public class Trasactions implements jbdcconnection, gettingchoice {
Scanner input = new Scanner(System.in);
	



String URL ;
    String USER ;
    String PASS;
    String discription;
	double amount;
	String name;
	String transaction_type;
	String updator_adname;
	String get_balance_from_customerdb;
	double remaing_balance;
	double pervious_balance;
	double getopening_balance;
	int customerID;
    String getname;
	public Trasactions(String updator_adname) {
		this.updator_adname = updator_adname;///yahan
		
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
	public void choice() throws Exception {
		// TODO Auto-generated method stub
		int choice;
	    System.out.println("===================================");
        System.out.println("         === Transaction Menu ===      ");
        System.out.println("===================================");
        System.out.println(" [1] ➤ Add Trasaction");
        System.out.println(" [2] ➤ Show Trasaction");
        System.out.println(" [3] ➤ Back to Main Menu");
        System.out.println("===================================");
        System.out.print(" Enter your choice: ");
        choice = input.nextInt();
        input.nextLine();
      switch (choice) {
	case 1: {
		
		addtransaction(updator_adname);
	}
	case 2 :{
		show_transby(updator_adname);
	}
	case 3:{
		Main menu = new Main();
    	menu.mainmenu(name);
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + choice);
	}  
	}

	
	
public 	void addtransaction(String updator_addedby_name) throws Exception {
	
	int choice;
    System.out.println("===================================");
    System.out.println("         === Trasaction Menu ===      ");
    System.out.println("===================================");
    System.out.println(" [1] ➤ Add Transaction");
    System.out.println(" [2] ➤ Back to Menu ");
    System.out.println("===================================");
    System.out.print(" Enter your choice: ");
    choice = input.nextInt();
    input.nextLine();
  switch (choice) {
case 1: {
	 creditamount(updator_addedby_name);
	
}
case 2:{
	choice();
}

default:
	throw new IllegalArgumentException("Unexpected value: " + choice);
}  
	}

public void creditamount(String updator_addedby_name) throws Exception {
	
	System.out.println("Enter the Name of the Customer: ");
	this.name = input.nextLine().trim();
	System.out.println("Enter the Credit amount: ");
	this.amount = input.nextDouble();
	input.nextLine(); 
	System.out.println("Enter the Description: ");
	this.discription = input.nextLine().trim();
	System.out.println("Enter the transaction type: ");
	this.transaction_type = input.nextLine().trim();
	this.updator_adname = updator_addedby_name;
	database_connection();

	
	
	
}
	@Override
	public void database_connection() throws Exception {
		fileconnection();
	    Class.forName("com.mysql.cj.jdbc.Driver");
	    try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {

	        try (PreparedStatement ps = con.prepareStatement(
	                "SELECT customerID, fullName, openingBalance FROM customers WHERE fullName = ?")) {
	            ps.setString(1, this.name);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    this.customerID = rs.getInt("customerID");
	                    this.getopening_balance = rs.getDouble("openingBalance");
	                    System.out.println("Customer found: " + rs.getString("fullName"));
	                } else {
	                    System.out.println("Customer not found in customers table!");
	                    return; // stop here if customer not found
	                }
	            }
	        }

	        double currentBalance = 0.0;
	        try (PreparedStatement ps2 = con.prepareStatement(
	                "SELECT balance FROM ledger_transactions WHERE customerID = ? ORDER BY transactionID DESC LIMIT 1")) {
	            ps2.setInt(1, this.customerID);
	            try (ResultSet rs2 = ps2.executeQuery()) {
	                if (rs2.next()) {
	                    currentBalance = rs2.getDouble("balance");
	                    System.out.println("Old balance (from ledger): " + currentBalance);
	                } else {
	                    currentBalance = this.getopening_balance;
	                    System.out.println("Opening balance (new customer): " + currentBalance);
	                }
	                
	            }
	        }

	        double newBalance;
	        if (transaction_type.equalsIgnoreCase("credit")) {
	            newBalance = currentBalance + amount;
	        } else if (transaction_type.equalsIgnoreCase("debit")) {
	            newBalance = currentBalance - amount;
	        } else {
	            throw new IllegalArgumentException("Invalid transaction type: " + transaction_type);
	        }
	        this.remaing_balance = newBalance;

	        try (PreparedStatement ws = con.prepareStatement(
	                "INSERT INTO ledger_transactions " +
	                        "(customerID, customerName, amount, balance, transactionType, description, addedBy, updatedBy) " +
	                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {
	            ws.setInt(1, customerID);
	            ws.setString(2, name);
	            ws.setDouble(3, amount);
	            ws.setDouble(4, remaing_balance);
	            ws.setString(5, transaction_type);
	            ws.setString(6, discription);
	            ws.setString(7, this.updator_adname);
	            ws.setString(8, this.updator_adname);

	            int i = ws.executeUpdate();
	            if (i > 0) {
	                System.out.println("Insert successful");
	            } else {
	                System.out.println("Insert failed");
	            }
	            
	        }
	        
	        try (PreparedStatement updateCustomer = con.prepareStatement(
	                "UPDATE customers SET remainingBalance = ? WHERE customerID = ?"))
	        {
	            updateCustomer.setDouble(1, remaing_balance);
	            updateCustomer.setInt(2, customerID);

	            int j = updateCustomer.executeUpdate();
	            if (j > 0) {
	                System.out.println("Customer remaining balance updated: " + remaing_balance);
	            } else {
	                System.out.println("Failed to update customer balance");
	            } } }}
	
	
	
	public void show_transby(String updator_addedby_name) throws Exception {
		
		int choice;
	    System.out.println("===================================");
	    System.out.println("         === Trasaction Menu ===      ");
	    System.out.println("===================================");
	    System.out.println(" [1] ➤ Trasaction of Customer");
	    System.out.println(" [2] ➤ Trasaction by User");
	    System.out.println(" [3] ➤ Back to Menu ");
	    System.out.println("===================================");
	    System.out.print(" Enter your choice: ");
	    choice = input.nextInt();
	    input.nextLine();
	  switch (choice) {
	case 1: {
		 show_transbycutomer();
		 break;
		
	}
	case 2:{
		show_transbyuser();
		break;
	}
	case 3:{
		addtransaction(updator_addedby_name);
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + choice);
	}  
	}
	
	public void show_transbycutomer() throws Exception{
		fileconnection();
		System.out.println("Enter the Name of the Customer: ");
		this.name = input.nextLine().trim();
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection con = DriverManager.getConnection(URL, USER, PASS);
	    	PreparedStatement ps = con.prepareStatement( "SELECT transactionID, customerID, customerName, amount, balance, transactionType, description, addedBy, updatedBy, createdAt, updatedAt FROM ledger_transactions WHERE customerName = ?");
	    	ps.setString(1, this.name);
	    	ResultSet rs = ps.executeQuery();
	    	boolean hasRecords = false;

	  
	    	System.out.printf("%-15s %-15s %-20s %-10s %-10s %-20s %-25s %-15s %-15s %-20s %-20s%n",
	    	        "TransactionID", "CustomerID", "CustomerName", "Amount", "Balance",
	    	        "TransactionType", "Description", "AddedBy", "UpdatedBy", "CreatedAt", "UpdatedAt");

	    	System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

	    	while (rs.next()) {
	    	    hasRecords = true;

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

	    	if (!hasRecords) {
	    	    System.out.println("No customer found with this name.");
	    	}
	    	
	    	
	    }
	
	
	public void show_transbyuser() throws Exception{
		fileconnection();
		System.out.println("Enter the Name of the User: ");
		this.name = input.nextLine().trim();
		Class.forName("com.mysql.cj.jdbc.Driver");
	    Connection con = DriverManager.getConnection(URL, USER, PASS);
	    	PreparedStatement ps = con.prepareStatement( "SELECT transactionID, customerID, customerName, amount, balance, transactionType, description, addedBy, updatedBy, createdAt, updatedAt FROM ledger_transactions WHERE addedBy = ? OR updatedBy = ?");
	    	ps.setString(1, this.name);
	    	ps.setString(2, this.name);
	    	ResultSet rs = ps.executeQuery();
	    	boolean hasRecords = false;

	    
	    	System.out.printf("%-15s %-15s %-20s %-10s %-10s %-20s %-25s %-15s %-15s %-20s %-20s%n",
	    	        "TransactionID", "CustomerID", "CustomerName", "Amount", "Balance",
	    	        "TransactionType", "Description", "AddedBy", "UpdatedBy", "CreatedAt", "UpdatedAt");

	    	System.out.println("-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

	    	while (rs.next()) {
	    	    hasRecords = true;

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

	    	if (!hasRecords) {
	    	    System.out.println("No customer found with this name.");
	    	}
	    	
	    	
	    }
	



}
