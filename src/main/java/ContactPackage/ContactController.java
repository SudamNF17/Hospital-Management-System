package ContactPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ContactPackage.ContactModel;
import ContactPackage.ContactModel;
import ContactPackage.DBConnection;


public class ContactController {

		//connect DB
		private static boolean isSuccess;
		private static Connection con = null;
		private static Statement stmt = null;
		private static ResultSet rs = null;
		
		//Insert data function
		public static boolean insertdata (String name, String email, String subject, String message) {
			
			boolean isSuccess = false;
			try {
				//DB CONNCTION CALL
				con = DBConnection.getConnection();
				stmt = con.createStatement();
				 
				//SQL QUERY
				String sql = "insert into contact values(0,'"+name+"','"+email+"','"+subject+"','"+message+"')"; 
				int rs = stmt.executeUpdate(sql);
				if(rs>0) {
					isSuccess = true;
				}
				else {
					isSuccess = false;
				}
			}catch(Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
			
		}
		
		
		//GetById function
		public static List<ContactModel> getById(String Id){
			
			int convertedID = Integer.parseInt(Id);
			
			ArrayList <ContactModel> contact = new ArrayList<>();
			
			try {
				//DBConnection
				con=DBConnection.getConnection();
				stmt=con.createStatement();
				
				//Query
				String sql = "select * from contact where id '"+convertedID+"'";
				
				rs = stmt.executeQuery(sql);
				
				while(rs.next()) {
					int id = rs.getInt(1);
					String name = rs.getString(2);
					String email = rs.getString(3);
					String subject = rs.getString(4);
					String messsage = rs.getString(5);
					
					ContactModel bk = new ContactModel(id,name,email,subject,messsage);
					contact.add(bk);
				}
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return contact;
			
		}
		
		//Fetches all records from the contact table and returns them in a list of ContactModel.
		//GetAll Data
		public static List<ContactModel> getAllContact(){
			ArrayList <ContactModel> contact = new ArrayList<>();
			
			try {
				//DBConnection
				con=DBConnection.getConnection();
				stmt=con.createStatement();
				
				//Query
				String sql = "select * from contact";
				
				rs = stmt.executeQuery(sql);
				
				while(rs.next()) {
					int id = rs.getInt(1);
					String name = rs.getString(2);
					String email = rs.getString(3);
					String subject = rs.getString(4);
					String message = rs.getString(5);
					
					ContactModel bk = new ContactModel(id,name,email,subject,message);
					contact.add(bk);
				}
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return contact;
		}
		
		
		
		//update data
		public static boolean updatedata(String id,String name,String email,String subject,String message) {
			try {
				//DBConnection
				con=DBConnection.getConnection();
				stmt=con.createStatement();
				
				//SQL query
				String sql = "update contact set name='"+name+"',email='"+email+"',subject='"+subject+"',message='"+message+"'" +"where id = '"+id+"'";
				
				int rs = stmt.executeUpdate(sql);
				
				if(rs>0) {
					isSuccess = true;
				}
				else {
					isSuccess = false;
				}
				
				
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
		}
		
		//Delete data
		public static boolean deletedata(String id) {
			int convID = Integer.parseInt(id);
			try {
				//DB connection
				con=DBConnection.getConnection();
				stmt=con.createStatement();
				
				String sql = "delete from contact where id= '"+convID+"'";
				
				int rs = stmt.executeUpdate(sql);
				if(rs>0) {
					isSuccess = true;
				}
				else {
					isSuccess = false;
				}
			}
			catch(Exception e) {
				e.printStackTrace();
			}
			return isSuccess;
		}
		
		
		
		
					
}
