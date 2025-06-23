package ContactPackage;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	private static String url ="jdbc:mysql://localhost:3306/hms"; //// MySQL database URL, database name is 'hms'
	private static String user ="root"; //username
	private static String pass ="123456"; //password
	private static Connection con;
	
	public static Connection getConnection() {
		try {
			// Load and register the JDBC driver for MySQL
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection(url, user, pass); //Establish the connection
			}
		catch(Exception e) {
			System.out.println("Database not Connect !");
		}
		return con;
	}
}
