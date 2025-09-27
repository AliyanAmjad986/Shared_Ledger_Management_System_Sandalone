package ledger_expense_sharing_system;

import java.util.Scanner;

public class Main {
	
public static void main(String[] args) throws Exception {
	Scanner input = new Scanner(System.in);
	adminmanagemnt user = new adminmanagemnt();
	user.choice();
	
	

	

}

public void mainmenu(String name) throws Exception {
	jbdcconnection slg = new sharedledger(name);
	customer cust = new customer(name);
	UserManagement user = new UserManagement();
	Trasactions trans = new Trasactions(name); 
	jbdcconnection veiw = new veiwtotalbalance(name);
	Scanner input = new Scanner(System.in);
	int choicemenu = 0;
	boolean running = true;

    while (running) {
	 System.out.println("===================================");
     System.out.println("          === Ledger System ===     ");
     System.out.println("===================================");
     System.out.println(" [1] ➤ Customers");
     System.out.println(" [2] ➤ Transactions");
     System.out.println(" [3] ➤ View Shared Ledger");
     System.out.println(" [4] ➤ View Balance");
     System.out.println(" [5] ➤ Logout");
     System.out.println("===================================");
     System.out.print(" Enter your choice: ");
//	input.nextLine();
     choicemenu = input.nextInt();
     switch (choicemenu) {
	case 1: {
	
	cust.choice();
	break;
	}
	case 2:{
		trans.choice();
		break;
	}
	case 3 :{
		slg.database_connection();
	break;
		
	}
	case 4:{
		veiw.database_connection();
		
	}
	case 5:{
		user.choice();
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + choicemenu);
	}	
}}
}
