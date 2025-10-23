/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Teacher;

public class TeacherDAO {

    public List<Teacher> getAllTeachers() {
        List<Teacher> teachers = new ArrayList<>();
        String sql = "SELECT TeacherID, CONCAT(FirstName, ' ', LastName) AS FullName FROM teacher_table ORDER BY LastName ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("TeacherID");
                String name = rs.getString("FullName");
                teachers.add(new Teacher(id, name));
            }

        } catch (SQLException e) {
            System.err.println("Error loading teachers: " + e.getMessage());
        }

        return teachers;
    }
}