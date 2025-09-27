package ledger_expense_sharing_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public interface jbdcconnection {
 void  database_connection() throws Exception;
}
