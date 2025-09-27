package ledger_expense_sharing_system;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Scanner;





public class UserManagement implements jbdcconnection, gettingchoice {
	String URL ;
    String USER ;
    String PASS ;
	
    Scanner input = new Scanner(System.in);
    
	String userName;
 String fullName;
 char[] password;
  String pwd;
   String pwdfromdb;
   
   
   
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
      System.out.println(" [1] ➤ Login");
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
        	  login();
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
	  
  }	  }
  

  
  
public void registration() throws Exception{
 

 
 System.out.println("⚠️  (Warning: Console not available — password will be visible while typing)");
 input.nextLine();
 System.out.print("Full name: ");

 fullName = input.nextLine().trim();
 
 if (fullName.isEmpty()) {
	    System.out.println("Full name cannot be empty!");
	    return;
	}
 System.out.print("Username: ");
 userName = input.nextLine().trim();
 if (userName.isEmpty()) {
     System.out.println("Username cannot be empty!");
     return;
 }
 String pwd = "";
 while (true) {
 System.out.print("Password (must be 4 words separated by spaces): ");
 pwd = input.nextLine().trim();
 if (pwd.isEmpty()) {
     System.out.println(" Password cannot be empty!");
     continue;
 }
 String[] words = pwd.trim().split("\\s+");
 if(words.length != 4) {
	 System.out.println("❌ Please enter exactly 4 words (separated by spaces). Try again!");
	 continue;
 }
 else {
     break; // valid password
 }
 }
 password = pwd.toCharArray();
 this.pwd = new String(password);
 try {
	    database_connection();  // connect & save user
	} catch (Exception e) {
	    System.out.println("Database error: " + e.getMessage());
	}
}


@Override
public void database_connection() throws Exception {
	fileconnection();
     Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(URL, USER, PASS);
    PreparedStatement ps = con.prepareStatement("INSERT INTO registration (full_name, user_name, password) VALUES (?, ?, ?)"); // for query user
    ps.setString(1, fullName);
    ps.setString(2, userName );
    ps.setString(3, pwd);
    int i = ps.executeUpdate();
    if(i > 0 ) {
    	System.out.println("Insert successfull");
    }else {
    	System.out.println("Failed");
    }
    



}


public void login() throws Exception {
	 
	System.out.println("(Warning: Console not available — password will be visible while typing)");
	 System.out.print("Username: ");
	input.nextLine(); 
	 this.userName = input.nextLine().trim();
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
	 database_connection_login();


	 if (pwdfromdb != null && this.pwd.equals(pwdfromdb)) {
	     Main mainn = new Main();
	     mainn.mainmenu(this.userName);
	 } else {
	     System.out.println("Error: invalid username or password");
	     
	 }
	
}
	

public void database_connection_login() throws Exception {
	fileconnection();
    Class.forName("com.mysql.cj.jdbc.Driver");
   Connection con = DriverManager.getConnection(URL, USER, PASS);
   PreparedStatement ps = con.prepareStatement("Select user_name, password from registration where user_name = ?"
		   ); // for query user
   ps.setString(1, userName);
   ResultSet rs = ps.executeQuery();
   ArrayList<String> info = new ArrayList<>();
   if (rs.next()) {  // move cursor to first row
	    info.add(rs.getString(1)); // or rs.getString("user_name")
	    info.add(rs.getString(2)); // or rs.getString("password")
	} else {
	    System.out.println("No user found with username: " + userName);
	    this.pwdfromdb = null; // make sure it's safe
	    return; // stop here
	}
   
   this.pwdfromdb = info.get(1);

}

public void showAllUsers() throws Exception {
	fileconnection();
    Class.forName("com.mysql.cj.jdbc.Driver");
    Connection con = DriverManager.getConnection(URL, USER, PASS);
    PreparedStatement ps = con.prepareStatement(
        "SELECT user_id, full_name, user_name, password FROM registration"
    );
    ResultSet rs = ps.executeQuery();

    // Print table header
    System.out.printf("%-10s %-20s %-20s %-20s%n", "User_ID", "Full Name", "Username", "Password");
    System.out.println("---------------------------------------------------------------------------");

    // Print all rows
    while (rs.next()) {
        int userId = rs.getInt("user_id");
        String fullName = rs.getString("full_name");
        String userName = rs.getString("user_name");
        String password = rs.getString("password");

        System.out.printf("%-10d %-20s %-20s %-20s%n", userId, fullName, userName, password);
    }

//    // Close resources
//    rs.close();
//    ps.close();
//    con.close();1
    
}

}
