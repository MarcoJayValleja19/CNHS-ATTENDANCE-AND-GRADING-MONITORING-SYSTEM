
/*
     * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
     * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import model.AttendanceRecord;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceDAO {

    // ✅ Get all sections for the combo box
    public List<String[]> getAllSections() {
        List<String[]> sections = new ArrayList<>();
        String sql = "SELECT SectionID, SectionName FROM section_table ORDER BY SectionName ASC"; // adjust name if needed

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.err.println("❌ Connection failed. Cannot fetch sections.");
                return sections;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    sections.add(new String[]{
                        rs.getString("SectionID"),
                        rs.getString("SectionName")
                    });
                }

                System.out.println("✅ Loaded " + sections.size() + " sections.");

            }
        } catch (SQLException e) {
            System.err.println("❌ Error loading sections: " + e.getMessage());
        }
        return sections;
    }

    // ✅ Get subjects based on section
    public List<String[]> getSubjectsBySection(int sectionId) {
        List<String[]> subjects = new ArrayList<>();
        String sql = """
                SELECT st.SubjectID, st.SubjectName
                FROM section_subject_table sst
                JOIN subject_table st ON sst.SubjectID = st.SubjectID
                WHERE sst.SectionID = ?
                ORDER BY st.SubjectName ASC
            """;

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.err.println("❌ Connection failed. Cannot fetch subjects.");
                return subjects;
            }
            System.out.println("🔍 Loading subjects for SectionID: " + sectionId);
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, sectionId);
                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    subjects.add(new String[]{
                        rs.getString("SubjectID"),
                        rs.getString("SubjectName")
                    });
                }

                System.out.println("✅ Loaded " + subjects.size() + " subjects for section " + sectionId);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error loading subjects: " + e.getMessage());
        }
        return subjects;
    }

    // ✅ Get attendance list
    public List<AttendanceRecord> getAttendance(int sectionId, int subjectId, String date) {
        List<AttendanceRecord> attendanceList = new ArrayList<>();

        String sql = """
                SELECT 
                    s.StudentID,
                    CONCAT(s.FirstName, ' ', s.LastName) AS StudentName,
                    COALESCE(a.Status, 'Not Yet Checked') AS Status
                FROM student_table s
                LEFT JOIN attendance_table a 
                    ON a.StudentID = s.StudentID
                    AND a.SectionID = ?
                    AND a.SubjectID = ?
                    AND a.Date = ?
                WHERE s.SectionID = ?
                ORDER BY s.LastName, s.FirstName
            """;

        try (Connection conn = DBConnection.getConnection()) {
            if (conn == null) {
                System.err.println("❌ Connection failed. Cannot fetch attendance.");
                return attendanceList;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, sectionId);
                ps.setInt(2, subjectId);
                ps.setString(3, date);
                ps.setInt(4, sectionId);

                ResultSet rs = ps.executeQuery();

                while (rs.next()) {
                    attendanceList.add(new AttendanceRecord(
                            rs.getInt("StudentID"),
                            rs.getString("StudentName"),
                            rs.getString("Status")
                    ));
                }

                System.out.println("✅ Loaded " + attendanceList.size() + " attendance records.");
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching attendance: " + e.getMessage());
        }

        return attendanceList;
    }
    // ✅ Get attendance list FOR LOGGED-IN PARENT ONLY

    public List<AttendanceRecord> getAttendanceForParent(int parentUserID, String date) {
    List<AttendanceRecord> attendanceList = new ArrayList<>();

    String sql = """
        SELECT 
            sub.SubjectName,
            COALESCE(a.Status, 'Not Yet Checked') AS Status
        FROM student_table s
        JOIN section_table sec ON sec.SectionID = s.SectionID
        JOIN section_subject_table ss ON ss.SectionID = sec.SectionID
        JOIN subject_table sub ON sub.SubjectID = ss.SubjectID
        LEFT JOIN attendance_table a
             ON a.StudentID = s.StudentID
            AND a.SubjectID = sub.SubjectID
            AND a.Date = ?
        WHERE s.ParentUserID = ?
        ORDER BY sub.SubjectName ASC
    """;

    try (Connection conn = DBConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, date);
        ps.setInt(2, parentUserID);

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            attendanceList.add(new AttendanceRecord(
                    0,
                    rs.getString("SubjectName"),  // subject
                    rs.getString("Status")        // present/absent etc
            ));
        }

    } catch (SQLException e) {
        System.err.println("❌ Error fetching attendance for parent: " + e.getMessage());
    }
    return attendanceList;
}

}
