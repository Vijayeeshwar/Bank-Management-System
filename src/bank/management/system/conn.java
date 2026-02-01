package bank.management.system;
import java.sql.*;

public class conn {
	Connection c;
	Statement s;
public conn() {
	
	try {
		c=DriverManager.getConnection("jdbc:mysql:///bankmanagementsystem","root","VIJAY@4299");
	    s=c.createStatement();
	}catch(Exception e) {
		System.out.println(e);
	}
}
}
