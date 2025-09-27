package ledger_expense_sharing_system;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import java.util.Scanner;


public class customer implements jbdcconnection, gettingchoice  {
	
	 

	
	
	String name;
	int customerID;      
     String fullName;      
     String phoneNumber;  
      String addedBy;; 
      double openingBalance;
      String updatedBy;;
      String address;  
     String createdAt;     
     String updatedAt;
     String getname;
     customer(String name){
    	 this.name = name;
     }
     
     
  	String URL ;
     String USER ;
     String PASS ;
    
     
 	
Scanner input = new Scanner(System.in);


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
int choice;
	    System.out.println("===================================");
        System.out.println("         === Customer Info Menu ===      ");
        System.out.println("===================================");
        System.out.println(" [1] ➤ Add Customer");
        System.out.println(" [2] ➤ Update Customer");
        System.out.println(" [3] ➤ Show All Customer");
        System.out.println(" [4] ➤ Back to Main Menu");
        System.out.println("===================================");
        System.out.print(" Enter your choice: ");
        choice = input.nextInt();
        input.nextLine();
        switch(choice) {
        case 1:
            add_customer(name);
            break;
        case 2:
        	update_customer(name);
            break;
        case 3:
        	database_connection_showcust();
            break;
        case 4:
        	Main menu = new Main();
        	menu.mainmenu(name);
        default:
            System.out.println("Invalid choice! Please try again.");
        }
        }
        
   
   
   public void add_customer(String addname) throws Exception {
	this.addedBy = addname; 
	this.updatedBy = addname;
	   System.out.println("Enter Customer Name:");
	   fullName = input.nextLine().trim();
	   if (fullName.isEmpty()) {
		     System.out.println("Username cannot be empty!");
		     return;
		 }
	   System.out.println("Enter Customer Phone Number");
	   phoneNumber = input.nextLine().trim();
	   if (phoneNumber.isEmpty()) {
		     System.out.println("Username cannot be empty!");
		     return;
		 }
	   System.out.println("Enter OpeningBalance");
	   openingBalance = input.nextDouble();
	   if (openingBalance < 0) {
		     System.out.println("OpeningBalance cannot be empty!");
		     return;
		 }
	   System.out.println("Enter Cutomer Address");
	   input.nextLine();
	   address = input.nextLine().trim();
	   if (address.isEmpty()) {
		     System.out.println("Address cannot be empty!");
		     return;
		 }
	   database_connection();
	   
	   
   }
  public void database_connection() throws Exception{
	  fileconnection();
	  try {
          Class.forName("com.mysql.cj.jdbc.Driver");

          try (Connection con = DriverManager.getConnection(URL, USER, PASS);
               PreparedStatement ps = con.prepareStatement(
                   "INSERT INTO customers (fullName, phoneNumber, addedBy, openingBalance, updatedBy, address) VALUES (?, ?, ?, ?, ?, ?)"))
          {
              ps.setString(1, fullName);
              ps.setString(2, phoneNumber);
              ps.setString(3, addedBy);
              ps.setDouble(4, openingBalance);
              ps.setString(5, updatedBy);
              ps.setString(6, address);
        

              int i = ps.executeUpdate();
              if (i > 0) {
                  System.out.println("Customer added successfully");
                  choice();
                  
              } else {
                  System.out.println("Failed to add customer");
              }
          }
      } catch (Exception e) {
          System.out.println("Database Error: " + e.getMessage());
      }
  }
  
  public void update_customer(String updatorname) throws Exception {
	  fileconnection();
	  this.updatedBy = updatorname;
	  Class.forName("com.mysql.cj.jdbc.Driver");
      Connection con = DriverManager.getConnection(URL, USER, PASS);
      PreparedStatement ps = con.prepareStatement("Select fullName from customers");
     
	  System.out.println("Enter the name of the customer which you want to edit: ");
	  this.getname =input.nextLine().trim();
	
	  ResultSet rs = ps.executeQuery();
        while(rs.next()) {
        	String confirm_name = rs.getString("fullname");
        	if(confirm_name.equals(getname)) {
        		System.out.println("username found");
        		break;
        	}else {
        		System.out.println("username not found");
        	}
        }
          
          
        	  
        	 
        	  
	  int choice;
	  
	  while(true) {
		  System.out.println(updatedBy);
		  System.out.println("\n===== Customer Information Menu =====");
	      System.out.println("1. Change Full Name");
	      System.out.println("2. Change Phone Number");
	      System.out.println("3. Change Address");
	      System.out.println("0. Exit to Customer Menu");
	      System.out.print("Enter your choice: ");
	    
	      
	      choice = input.nextInt();
//	      if (!input.hasNextInt()) {  // validate input
//	            System.out.println("⚠️ Invalid input! Please enter a number.");
//	            input.nextLine(); // clear buffer
//	            continue;
//	        }
	      
		  switch (choice) {
		case 1: {
			System.out.println("Enter the new name:");
			 input.nextLine();
			this.fullName = input.nextLine();
			database_connection_update(choice);
			break;
		
		}
		case 2:{
			System.out.println("Enter the new Phone Number:");
			input.nextLine();
			this.phoneNumber = input.nextLine();
			database_connection_update(choice);
			break;
		}
		case 3:{
			System.out.println("Enter the new name:");
			input.nextLine();
			this.address = input.nextLine();
			database_connection_update(choice);
			break;
		}
		case 0:{
			choice();
		}
		default:
			throw new IllegalArgumentException("Invalid choice! Please select 0-3.");
		}

	  }
  }
  
  public void database_connection_update(int user_choice) throws Exception{
	  fileconnection();
	  try {
          Class.forName("com.mysql.cj.jdbc.Driver");

          if(user_choice == 1) {
        	  try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                      PreparedStatement ps = con.prepareStatement(
                          "UPDATE customers SET fullName = ? where fullName = ?"))
                 {
                     ps.setString(1, this.fullName);
                     ps.setString(2, this.getname);
                    
               

                     int i = ps.executeUpdate();
                     if (i > 0) {
                         System.out.println("Customer Name updated successfully");
                     } else {
                         System.out.println("Failed to Update customer");
                     }
                 }
             } 
          if(user_choice == 2) {
        	  try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                      PreparedStatement ps = con.prepareStatement(
                          "UPDATE customers SET phoneNumber = ? where fullName = ?"))
                 {
                     ps.setString(1, this.phoneNumber);
                     ps.setString(2, this.getname);
                    
               

                     int i = ps.executeUpdate();
                     if (i > 0) {
                         System.out.println("Customer Phone Update successfully");
                     } else {
                         System.out.println("Failed to update customer");
                     }
                 }
          }
     if(user_choice == 3) {
         try (Connection con = DriverManager.getConnection(URL, USER, PASS);
                 PreparedStatement ps = con.prepareStatement(
                     "UPDATE customers SET address = ? where fullName = ?"))
            {
                ps.setString(1, this.address);
                ps.setString(2, this.getname);
               
          

                int i = ps.executeUpdate();
                if (i > 0) {
                    System.out.println("Customer Address Update successfully");
                } else {
                    System.out.println("Failed to update customer");
                }
            }
     }
      } catch (Exception e) {
          System.out.println("Database Error: " + e.getMessage());
      }
  }
  
  
  public void database_connection_showcust() throws Exception{
	  fileconnection();
	  
	  try {
          Class.forName("com.mysql.cj.jdbc.Driver");

          try (Connection con = DriverManager.getConnection(URL, USER, PASS);
               PreparedStatement ps = con.prepareStatement("Select customerID, fullName, phoneNumber, addedBy, openingBalance, createdAt, updatedAt, updatedBy, address from customers"))
         
          {
        	  
        	  ResultSet rs = ps.executeQuery();
        	  
        	// Print table header
        	  System.out.printf("%-10s %-20s %-15s %-15s %-15s %-20s %-20s %-15s %-30s%n",
        	          "ID", "Full Name", "Phone", "Added By", "Opening Bal", "Created At", "Updated At", "Updated By", "Address");

        	  System.out.println("---------------------------------------------------------------------------------------------------------------"
        	          + "-----------------------------------------------------"); 
        	  
        	  
        	  
        	  while(rs.next()) {
        		  int id = rs.getInt("customerID");
        		    String name = rs.getString("fullName");
        		    String number = rs.getString("phoneNumber");
        		    String added = rs.getString("addedBy");
        		    double opening = rs.getDouble("openingBalance");
        		    String createtime = rs.getString("createdAt");
        		    String updatetime = rs.getString("updatedAt");
        		    String updateby = rs.getString("updatedby"); 
        		    String address = rs.getString("address");
        		    System.out.printf("%-10d %-20s %-15s %-15s %-15.2f %-20s %-20s %-15s %-30s%n", id, name, number, added, opening, createtime, updatetime, updateby, address);
        	  }
        
     	   
        

          
          }
      } catch (Exception e) {
          System.out.println("Database Error: " + e.getMessage());
      }
  }
  
 
  
  
}