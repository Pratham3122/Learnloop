package dao;

import database.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.User;

public class UserDAO {

    Connection con;

    public UserDAO() {
        con = DBConnection.getConnection();
    }

    // Register User
    public boolean registerUser(String name, String email, String password, String role) {

        try {

            String sql = "INSERT INTO users(name,email,password,role) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, role);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Login User
    public boolean loginUser(String email, String password) {

        try {

            String sql = "SELECT * FROM users WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Get User Role
    public String getRole(String email) {

        try {

            String sql = "SELECT role FROM users WHERE email=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("role");
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }

    // View All Users
    public ArrayList<User> getAllUsers() {

        ArrayList<User> userList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM users";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));

                userList.add(user);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return userList;

    }

    // Update User
    public boolean updateUser(int id,
                              String name,
                              String email,
                              String password,
                              String role) {

        try {

            String sql = "UPDATE users SET name=?, email=?, password=?, role=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, password);
            ps.setString(4, role);
            ps.setInt(5, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Delete User
    public boolean deleteUser(int id) {

        try {

            String sql = "DELETE FROM users WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;

        }

    }

    // Search Users
    public ArrayList<User> searchUsers(String keyword) {

        ArrayList<User> userList = new ArrayList<>();

        try {

            String sql = "SELECT * FROM users WHERE name LIKE ? OR email LIKE ? OR role LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);

            String search = "%" + keyword + "%";

            ps.setString(1, search);
            ps.setString(2, search);
            ps.setString(3, search);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));

                userList.add(user);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return userList;

    }

    // Get User Name by Email
    public String getUserName(String email) {

        try {

            String sql = "SELECT name FROM users WHERE email=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("name");
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return null;

    }

}