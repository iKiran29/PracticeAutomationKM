package Utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;


public class DataBaseUtility {
	
	Connection con;
	
	public void connectDB(String Url, String Username, String Password) {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(Url, Username, Password);
		}catch(Exception e) {
		}
	}
	public void connectDb() {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			DriverManager.getConnection("jdbc:mysql://49.249.29.4:3307/ninza_hrm", "root@%", "root");
		}catch(Exception e) {
			}
	
		}
	public ResultSet executeSelectQuery(String Query) {
		ResultSet result = null;
		try {
			Statement stat = con.createStatement();
			result = stat.executeQuery(Query);	
		}catch(Exception e) {
			
		}
		return result;
	}
	public void closeDb() throws SQLException {
		try{
			con.close();
		
		}catch (Exception e) {
			
		}
	}
	

}
