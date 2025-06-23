package Appointment;

import java.security.Timestamp;
import java.sql.Connection;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import ContactPackage.ContactModel;
import ContactPackage.DBConnection;

public class AppointmentController {
			//connect DB
			private static boolean isSuccess;
			private static Connection con = null;
			private static Statement stmt = null;
			private static ResultSet rs = null;
			
			//Insert data function
			public static boolean insertdata (String patientname, String age, String phone, String doctorname,String date) {
				
				boolean isSuccess = false;
				try {
					//DB CONNCTION CALL
					con = DBConnection.getConnection();
					stmt = con.createStatement();
					 
					//SQL QUERY
					String sql = "insert into appoinment values(0,'"+patientname+"','"+age+"','"+phone+"','"+doctorname+"','"+date+"')"; 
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
			public static List<AppointmentModel> getById(String Id){
				
				int convertedID = Integer.parseInt(Id);
				
				ArrayList <AppointmentModel> appoinment = new ArrayList<>();
				
				try {
					//DBConnection
					con=DBConnection.getConnection();
					stmt=con.createStatement();
					
					//Query
					String sql = "select * from appoinment where id '"+convertedID+"'";
					
					rs = stmt.executeQuery(sql);
					
					while(rs.next()) {
						int id = rs.getInt(1);
						String patientname = rs.getString(2);
						int age = rs.getInt(3);
						String phone = rs.getString(4);
						String doctorname = rs.getString(5);
						Date date = rs.getDate(6);	
						
						AppointmentModel bk = new AppointmentModel(id,patientname,age,phone,doctorname,date);
						appoinment.add(bk);
					}
				}
				catch(Exception e) {
					e.printStackTrace();
				}
				return appoinment;
				
			}
			
			
			//GetAll Data
			public static List<AppointmentModel> getAllAppoinment(){
				
				ArrayList <AppointmentModel> appoinment = new ArrayList<>();
				
				try {
					//DBConnection
					con=DBConnection.getConnection();
					stmt=con.createStatement();
					
					//Query
					String sql = "select * from appoinment";
					
					rs = stmt.executeQuery(sql);
					
					while(rs.next()) {
						int id = rs.getInt(1);
						String patientname = rs.getString(2);
						int age = rs.getInt(3);
						String phone = rs.getString(4);
						String doctorname = rs.getString(5);
						Date date = rs.getDate(6);	
						
						AppointmentModel bk = new AppointmentModel(id,patientname,age,phone,doctorname,date);
						appoinment.add(bk);
					}
				}
				catch(Exception e) {
					e.printStackTrace();
				}
				return appoinment;
			}
			
			//update data
			public static boolean updatedata(String id,String patientname,String age,String phone,String doctorname, String date) {
				try {
					//DBConnection
					con=DBConnection.getConnection();
					stmt=con.createStatement();
					
					//SQL query
					String sql = "update appoinment set patientname='"+patientname+"',age='"+age+"',phone='"+phone+"',doctorname='"+doctorname+"',date='"+date+"'" +"where id = '"+id+"'";
					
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
			
			//delete function
			//Delete data
			public static boolean deletedata(String id) {
				int convID = Integer.parseInt(id);
				try {
					//DB connection
					con=DBConnection.getConnection();
					stmt=con.createStatement();
					
					String sql = "delete from appoinment where id= '"+convID+"'";
					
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
