/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import model.Student;
import java.sql.*;
import java.util.*;

public class StudentDAO {

    // ✅ Search students by name (FirstName or LastName)
    public List<Student> searchStudentsByName(String keyword) {
        List<Student> students = new ArrayList<>();
        String sql = """
            SELECT StudentID, FirstName, LastName, SectionID
            FROM student_table
            WHERE FirstName LIKE ? OR LastName LIKE ?
            ORDER BY LastName ASC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Student s = new Student();
                s.setStudentID(rs.getInt("StudentID"));
                s.setFirstName(rs.getString("FirstName"));
                s.setLastName(rs.getString("LastName"));
                s.setSectionID(rs.getInt("SectionID"));
                students.add(s);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    // ✅ Get a single student by ID
    public Student getStudentById(int studentId) {
        Student s = null;
        String sql = "SELECT * FROM student_table WHERE StudentID = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                s = new Student();
                s.setStudentID(rs.getInt("StudentID"));
                s.setFirstName(rs.getString("FirstName"));
                s.setLastName(rs.getString("LastName"));
                s.setSectionID(rs.getInt("SectionID"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return s;
    }
    public Student getStudentByParentUserID(int parentUserID) {
    Student s = null;
    String sql = "SELECT * FROM student_table WHERE ParentUserID = ? LIMIT 1";

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setInt(1, parentUserID);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            s = new Student();
            s.setStudentID(rs.getInt("StudentID"));
            s.setFirstName(rs.getString("FirstName"));
            s.setLastName(rs.getString("LastName"));
            s.setSectionID(rs.getInt("SectionID"));
            s.setParentUserID(rs.getInt("ParentUserID")); // NEW FIELD
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
    return s;
}
}

