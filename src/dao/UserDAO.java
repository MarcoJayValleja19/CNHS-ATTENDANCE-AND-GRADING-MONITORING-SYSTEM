/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import model.UserAccount;
import java.sql.*;

/**
 * DAO for user authentication and account management.
 */
public class UserDAO {

    private String roleType;
    private int teacherID;

    // 🔹 LOGIN USER
    public UserAccount loginUser(String username, String password) {
        UserAccount user = null;

        String sql = """
            SELECT u.UserID, u.Username, u.Password, u.RoleID, u.Status, 
                   r.RoleType, u.TeacherID
            FROM user_account_table u
            JOIN role_table r ON u.RoleID = r.RoleID
            WHERE u.Username = ? AND u.Password = ?;
        """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                user = new UserAccount(
                        rs.getInt("UserID"),
                        rs.getString("Username"),
                        rs.getString("Password"),
                        rs.getInt("RoleID"),
                        rs.getString("Status")
                );

                this.roleType = rs.getString("RoleType");
                this.teacherID = rs.getInt("TeacherID");
            }

        } catch (SQLException e) {
            System.err.println("❌ Login error: " + e.getMessage());
        }

        return user;
    }

    public String getUserRoleType() {
        return roleType;
    }

    public int getTeacherID() {
        return teacherID;
    }

    // 🔹 ADD NEW USER (used in AddUser form)
    public boolean addUser(UserAccount user, String roleType, Integer teacherID) {
        try (Connection con = DBConnection.getConnection()) {

            // 1️⃣ Get role ID from role type
            int roleID = getRoleId(roleType, con);
            if (roleID == 0) {
                System.err.println("❌ Invalid role type: " + roleType);
                return false;
            }

            // 2️⃣ Check if username already exists
            String checkSql = "SELECT COUNT(*) FROM user_account_table WHERE Username = ?";
            try (PreparedStatement checkStmt = con.prepareStatement(checkSql)) {
                checkStmt.setString(1, user.getUsername());
                ResultSet rs = checkStmt.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    System.out.println("⚠️ Username already exists: " + user.getUsername());
                    return false;
                }
            }

            // 3️⃣ Insert new user
            String insertSql = """
                INSERT INTO user_account_table (RoleID, Username, Password, Status, TeacherID)
                VALUES (?, ?, ?, ?, ?)
            """;

            try (PreparedStatement pst = con.prepareStatement(insertSql)) {
                pst.setInt(1, roleID);
                pst.setString(2, user.getUsername());
                pst.setString(3, user.getPassword());
                pst.setString(4, user.getStatus());

                if ("Teacher".equalsIgnoreCase(roleType) && teacherID != null) {
                    pst.setInt(5, teacherID);
                } else {
                    pst.setNull(5, Types.INTEGER);
                }

                int rowsInserted = pst.executeUpdate();
                return rowsInserted > 0;
            }

        } catch (SQLException e) {
            System.err.println("❌ Error adding user: " + e.getMessage());
            return false;
        }
    }

    // 🔹 GET ROLE ID
    private int getRoleId(String roleType, Connection con) {
        String sql = "SELECT RoleID FROM role_table WHERE RoleType = ?";
        try (PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setString(1, roleType);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt("RoleID");
            }
        } catch (SQLException e) {
            System.err.println("❌ Error fetching RoleID: " + e.getMessage());
        }
        return 0;
    }

    // 🔹 DELETE USER (optional, for later)
    public boolean deleteUser(int userID) {
        String sql = "DELETE FROM user_account_table WHERE UserID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, userID);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("❌ Error deleting user: " + e.getMessage());
            return false;
        }
    }
}

