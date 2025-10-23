/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO for Teacher, Subject, Section, and Assignment data
 */
public class TeacherAssignmentDAO {

    private Connection conn;

    public TeacherAssignmentDAO() {
        conn = DBConnection.getConnection();
    }

    // 🔹 Get list of teachers (id + name)
    public List<String> getTeachers() {
        List<String> teachers = new ArrayList<>();
        String sql = "SELECT TeacherID, CONCAT(FirstName, ' ', LastName) AS FullName FROM Teacher_Table ORDER BY LastName ASC";
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                teachers.add(rs.getInt("TeacherID") + " - " + rs.getString("FullName"));
            }
        } catch (SQLException e) {
            System.err.println("Error loading teachers: " + e.getMessage());
        }
        return teachers;
    }

    // 🔹 Get list of subjects
    public List<String> getSubjects() {
        List<String> subjects = new ArrayList<>();
        String sql = "SELECT SubjectID, SubjectName FROM Subject_Table ORDER BY SubjectName ASC";
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                subjects.add(rs.getInt("SubjectID") + " - " + rs.getString("SubjectName"));
            }
        } catch (SQLException e) {
            System.err.println("Error loading subjects: " + e.getMessage());
        }
        return subjects;
    }

    // 🔹 Get list of sections
    public List<String> getSections() {
        List<String> sections = new ArrayList<>();
        String sql = "SELECT SectionID, SectionName FROM Section_Table ORDER BY SectionName ASC";
        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                sections.add(rs.getInt("SectionID") + " - " + rs.getString("SectionName"));
            }
        } catch (SQLException e) {
            System.err.println("Error loading sections: " + e.getMessage());
        }
        return sections;
    }

    // 🔹 Assign subject to teacher-section
    public boolean assignSubject(int teacherID, int subjectID, int sectionID) {
        try {
            // Check for duplicates
            String checkSql = "SELECT COUNT(*) AS cnt FROM teacher_assignment_table WHERE TeacherID=? AND SubjectID=? AND SectionID=?";
            try (PreparedStatement pst = conn.prepareStatement(checkSql)) {
                pst.setInt(1, teacherID);
                pst.setInt(2, subjectID);
                pst.setInt(3, sectionID);
                try (ResultSet rs = pst.executeQuery()) {
                    if (rs.next() && rs.getInt("cnt") > 0) {
                        return false; // already exists
                    }
                }
            }

            // Insert new record
            String insertSql = "INSERT INTO teacher_assignment_table (TeacherID, SubjectID, SectionID) VALUES (?, ?, ?)";
            try (PreparedStatement pst = conn.prepareStatement(insertSql)) {
                pst.setInt(1, teacherID);
                pst.setInt(2, subjectID);
                pst.setInt(3, sectionID);
                pst.executeUpdate();
            }
            return true;
        } catch (SQLException e) {
            System.err.println("Error assigning subject: " + e.getMessage());
            return false;
        }
    }

    // 🔹 Delete assignment by ID
    public boolean deleteAssignment(int assignmentID) {
        String sql = "DELETE FROM teacher_assignment_table WHERE AssignmentID = ?";
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, assignmentID);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting assignment: " + e.getMessage());
            return false;
        }
    }

    // 🔹 Load all assignments for table
    public List<String[]> getAllAssignments() {
        List<String[]> list = new ArrayList<>();
        String sql = """
            SELECT ta.AssignmentID,
                   CONCAT(t.FirstName, ' ', t.LastName) AS TeacherName,
                   s.SubjectName,
                   sec.SectionName
            FROM teacher_assignment_table ta
            LEFT JOIN Teacher_Table t ON ta.TeacherID = t.TeacherID
            LEFT JOIN Subject_Table s ON ta.SubjectID = s.SubjectID
            LEFT JOIN Section_Table sec ON ta.SectionID = sec.SectionID
            ORDER BY sec.SectionName, s.SubjectName
        """;

        try (PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                list.add(new String[]{
                    String.valueOf(rs.getInt("AssignmentID")),
                    rs.getString("TeacherName"),
                    rs.getString("SubjectName"),
                    rs.getString("SectionName")
                });
            }
        } catch (SQLException e) {
            System.err.println("Error loading assignments: " + e.getMessage());
        }
        return list;
    }
}
