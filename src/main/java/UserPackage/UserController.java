package UserPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class UserController {
    private static Connection con = null;
    private static PreparedStatement pstmt = null;
    private static ResultSet rs = null;

    // Insert User
    public static boolean insertUser(String name, String email, String password, String phone, String role) {
        boolean isSuccess = false;
        try {
            con = DBConnection.getConnection();
            String sql = "INSERT INTO user (name, email, password, phone, role) VALUES (?, ?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setString(4, phone);
            pstmt.setString(5, role);

            int rowsAffected = pstmt.executeUpdate();
            isSuccess = rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }

    // Validate Login
    public static List<UserModel> loginValidate(String email, String password) {
        List<UserModel> userList = new ArrayList<>();
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT * FROM user WHERE email = ? AND password = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, email);
            pstmt.setString(2, password);

            rs = pstmt.executeQuery();
            if (rs.next()) {
                UserModel user = new UserModel(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("phone"),
                    rs.getString("role")
                );
                userList.add(user);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return userList;
    }
    
 // Update User
    public static boolean updateUser(int id, String name, String email, String password, String phone) {
        boolean isSuccess = false;
        try {
            con = DBConnection.getConnection();
            String sql = "UPDATE user SET name = ?, email = ?, password = ?, phone = ? WHERE id = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, password);
            pstmt.setString(4, phone);
            pstmt.setInt(5, id);

            int rowsAffected = pstmt.executeUpdate();
            isSuccess = rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }

    // Delete User
    public static boolean deleteUser(int id) {
        boolean isSuccess = false;
        try {
            con = DBConnection.getConnection();
            String sql = "DELETE FROM user WHERE id = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();
            isSuccess = rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }
    
    //getUserby id function
    public static UserModel getUserById(int id) {
        UserModel user = null;
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT * FROM user WHERE id = ?";
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                user = new UserModel(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("phone"),
                    rs.getString("role")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return user;
    }
    
 // Add this new method to fetch all users (For Admin Profile)
    public static List<UserModel> getAllUsers() {
        List<UserModel> users = new ArrayList<>();
        try {
            con = DBConnection.getConnection();
            String sql = "SELECT * FROM user";
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String email = rs.getString("email");
                String password = rs.getString("password");
                String phone = rs.getString("phone");
                String role = rs.getString("role");

                users.add(new UserModel(id, name, email, password, phone, role));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return users;
    }
    
    //update user admin
    public static boolean updateUser(int id, String name, String email, String password, String phone, String role) {
        boolean isSuccess = false;
        try {
            con = DBConnection.getConnection();
            String sql;
            
            if (password == null || password.isEmpty()) {
                sql = "UPDATE user SET name = ?, email = ?, phone = ?, role = ? WHERE id = ?";
                pstmt = con.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, phone);
                pstmt.setString(4, role);
                pstmt.setInt(5, id);
            } else {
                sql = "UPDATE user SET name = ?, email = ?, password = ?, phone = ?, role = ? WHERE id = ?";
                pstmt = con.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, password);
                pstmt.setString(4, phone);
                pstmt.setString(5, role);
                pstmt.setInt(6, id);
            }

            int rowsAffected = pstmt.executeUpdate();
            isSuccess = rowsAffected > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return isSuccess;
    }

    
    
    
    

    
}
