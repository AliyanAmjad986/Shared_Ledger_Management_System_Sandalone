package ledger_expense_sharing_system;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Scanner;

public class adminmanagemnt implements jbdcconnection, gettingchoice {
	String URL  ;
    String USER ;
    String PASS ;
	
	
	public String adminusername ;
	public  char[] password;
	 public String pwd;
	   public String pwdfromdb;
	String temp = "";
	Scanner input = new Scanner(System.in);
	UserManagement user = new UserManagement();
	sharedledger share = new sharedledger(temp);
	customer cust = new customer(temp);

	public void fileconnection() {
		
		try {
			
			FileInputStream fis = new FileInputStream("C:\\Users\\Dell\\eclipse-workspace\\ledger_expense_sharing_system\\src\\ledger_expense_sharing_system\\main\\resources\\user_management.properties");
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
	
	
	public void choice() {
	 while (true) {
	      System.out.println("===================================");
	      System.out.println("         WELCOME TO THE APP        ");
	      System.out.println("===================================");
	      System.out.println(" [1] ➤ Admin");
	      System.out.println(" [2] ➤ User");
	      System.out.println(" [0] ➤ Exit");
	      System.out.println("===================================");
	      System.out.print(" Please enter your choice: ");
	      try {
	          // input mismatch handling
	          if (!input.hasNextInt()) {
	              System.out.println("❌ Invalid input! Please enter a number only.");
	              input.next(); // clear wrong input
	              continue; // back to menu
	          }
	      int choice = input.nextInt();
	      switch (choice) {
	      case 1:
	          try {
	              admin();
	          } catch (Exception e) {
	              System.out.println("⚠️ Error during registration: " + e.getMessage());
	          }
	          break;

	      case 2:
	          try {
	              user.choice();
	          } catch (Exception e) {
	              System.out.println("⚠️ Error during login: " + e.getMessage());
	          }
	          break;

	      case 0:
	          System.out.println(" Exiting the application. Goodbye!");
	          return; // exit loop

	      default:
	          System.out.println(" Invalid choice! Please select 0, 1, or 2.");
	  }  } catch (Exception e) {
	      System.out.println("⚠️ Unexpected error: " + e.getMessage());
	      
	  }
}
}

public void admin() throws Exception {
	System.out.println("Enter username");
	input.nextLine();
	adminusername = input.nextLine();
	 while (true) { 
		 System.out.print("Password (must be 4 words separated by spaces): ");
	this.pwd = input.nextLine().trim();
	 if (this.pwd.isEmpty()) {
	        System.out.println(" Password cannot be empty!");
	        continue;
	    }
	    String[] words = this.pwd.split("\\s+");
	 if(words.length != 4) {
	     System.out.println("Please enter exactly 4 words. Try again!");
//	     continue;
	     return; 
	 }
	 break;
	 }
	 this.password = this.pwd.toCharArray();
//	 this.pwd = new String(password);
	 database_connection();


	 if (pwdfromdb != null && this.pwd.equals(pwdfromdb)) {
		 menu();
	 } else {
	     System.out.println("Error: invalid username or password");
	     
	 }
	
}
@Override
public void database_connection() throws Exception {
	fileconnection();
	 Class.forName("com.mysql.cj.jdbc.Driver");
	   Connection con = DriverManager.getConnection(URL, USER, PASS);
	   PreparedStatement ps = con.prepareStatement("Select adminusername, password from admin where adminusername = ?" );
	   ps.setString(1, adminusername);
	   ResultSet rs = ps.executeQuery();
	   ArrayList<String> info = new ArrayList<>();
	   if (rs.next()) { 
		    info.add(rs.getString(1)); 
		    info.add(rs.getString(2));
		} else {
		    System.out.println("No user found with Admin username: " + adminusername);
		    this.pwdfromdb = null; // make sure it's safe
		    return; // stop here
		}
	   
	   this.pwdfromdb = info.get(1);

	}
	



public void menu() {
	 while (true) {
	      System.out.println("===================================");
	      System.out.println("         WELCOME TO THE APP        ");
	      System.out.println("===================================");
	      System.out.println(" [1] ➤ Register User");
	      System.out.println(" [2] ➤ Veiw All User");
	      System.out.println(" [3] ➤ Veiw All Customers");
	      System.out.println(" [4] ➤ Shared Legder");
	      System.out.println(" [0] ➤ Exit");
	      System.out.println("===================================");
	      System.out.print(" Please enter your choice: ");
	      try {
	          // input mismatch handling
	          if (!input.hasNextInt()) {
	              System.out.println("❌ Invalid input! Please enter a number only.");
	              input.next(); // clear wrong input
	              continue; // back to menu
	          }
	      int choice = input.nextInt();
	      switch (choice) {
	      case 1:
	          try {
	             user.registration();
	          } catch (Exception e) {
	              System.out.println("⚠️ Error during registration: " + e.getMessage());
	          }
	          break;

	      case 2:
	          try {
	              user.showAllUsers();
	          } catch (Exception e) {
	              System.out.println("⚠️ Error during login: " + e.getMessage());
	          }
	          break;
	      case 3:{
	    	  cust.database_connection_showcust();
	    	  break;
	      }
	      case 4 :{
	    	  share.database_connection();
	    	  break;
	      }
	    	  
	          
	      case 0:
	          System.out.println(" Exiting the application. Goodbye!");
	          return; // exit loop

	      default:
	          System.out.println(" Invalid choice! Please select 0, 1, or 2.");
	  }  } catch (Exception e) {
	      System.out.println("⚠️ Unexpected error: " + e.getMessage());
	      
	  }
}
}
}
