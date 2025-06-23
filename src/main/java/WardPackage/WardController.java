package WardPackage;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import WardPackage.WardModel;
import WardPackage.DBConnection;

public class WardController {
	

		//connect DB
		private static boolean isSuccess;
		private static Connection con = null;
		private static Statement stmt = null;
		private static ResultSet rs = null;
		
		//Insert data function
		public static boolean insertdata (String wardname, String roomnumber, String type, String capacity, String status) {
			
			boolean isSuccess = false;
			try {
				//DB CONNCTION CALL
				con = DBConnection.getConnection();
				stmt = con.createStatement();
				 
				//SQL QUERY
				String sql = "insert into ward values(0,'"+wardname+"','"+roomnumber+"','"+type+"','"+capacity+"','"+status+"')"; 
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
				public static List<WardModel> getById(String Id){
					
					int convertedID = Integer.parseInt(Id);
					
					ArrayList <WardModel> ward = new ArrayList<>();
					
					try {
						//DBConnection
						con=DBConnection.getConnection();
						stmt=con.createStatement();
						
						//Query
						String sql = "select * from ward where id '"+convertedID+"'";
						
						rs = stmt.executeQuery(sql);
						
						while(rs.next()) {
							int wardid = rs.getInt(1);
							String wardname = rs.getString(2);
							String roomnumber = rs.getString(3);
							String type = rs.getString(4);
							String capacity = rs.getString(5);
							String status = rs.getString(6);

							
							WardModel bk = new WardModel(wardid,wardname,roomnumber,type,capacity,status);
							ward.add(bk);
						}
					}
					catch(Exception e) {
						e.printStackTrace();
					}
					return ward;
					
				}
				
				//GetAll Data
				public static List<WardModel> getAllWard(){
					ArrayList <WardModel> wards = new ArrayList<>();
					
					try {
						//DBConnection
						con=DBConnection.getConnection();
						stmt=con.createStatement();
						
						//Query
						String sql = "select * from ward";
						
						rs = stmt.executeQuery(sql);
						
						while(rs.next()) {
							int wardid = rs.getInt(1);
							String wardname = rs.getString(2);
							String roomnumber = rs.getString(3);
							String type = rs.getString(4);
							String capacity = rs.getString(5);
							String status = rs.getString(6);
							
							WardModel bk = new WardModel(wardid,wardname,roomnumber,type,capacity,status);
							wards.add(bk);
						}
					}
					catch(Exception e) {
						e.printStackTrace();
					}
					return wards;
				}
				
				//update data
				public static boolean updatedata(String wardid,String wardname,String roomnumber,String type,String capacity, String status) {
					try {
						//DBConnection
						con=DBConnection.getConnection();
						stmt=con.createStatement();
						
						//SQL query
						String sql = "update ward set wardname='"+wardname+"',roomnumber='"+roomnumber+"',type='"+type+"',capacity='"+capacity+"',status='"+status+"'"+"where wardid = '"+wardid+"'";
						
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
				public static boolean deletedata(String wardid) {
					int convID = Integer.parseInt(wardid);
					try {
						//DB connection
						con=DBConnection.getConnection();
						stmt=con.createStatement();
						
						String sql = "delete from ward where wardid= '"+convID+"'";
						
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
