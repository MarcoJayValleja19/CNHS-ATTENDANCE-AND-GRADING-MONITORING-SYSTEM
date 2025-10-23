/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentReportDAO {

    // ✅ Still works for your old Section Report JFrame
    public List<String[]> getAllSections() {
        List<String[]> sections = new ArrayList<>();
        String sql = "SELECT SectionID, SectionName FROM section_table ORDER BY SectionName ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                sections.add(new String[]{
                    rs.getString("SectionID"),
                    rs.getString("SectionName")
                });
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching sections: " + e.getMessage());
        }
        return sections;
    }

    // ✅ Still works for your old Section Student List
    public List<String[]> getStudentsBySection(int sectionId) {
        List<String[]> students = new ArrayList<>();

        String sql = """
            SELECT 
                CONCAT(s.FirstName, ' ', s.LastName) AS StudentName,
                sec.SectionName,
                s.YearLevel,
                s.Status
            FROM student_table s
            INNER JOIN section_table sec ON s.SectionID = sec.SectionID
            WHERE s.SectionID = ?
            ORDER BY s.LastName ASC
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, sectionId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                students.add(new String[]{
                    rs.getString("StudentName"),
                    rs.getString("SectionName"),
                    rs.getString("YearLevel"),
                    rs.getString("Status")
                });
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching students by section: " + e.getMessage());
        }

        return students;
    }

    // -------------------------------------------------------------------------
    // 🟩 NEW METHODS BELOW — FOR YOUR StudentReport (grades per subject)
    // -------------------------------------------------------------------------

    // ✅ Get subjects for combo box
    public List<String> getAllSubjects() {
        List<String> subjects = new ArrayList<>();
        String sql = "SELECT SubjectName FROM subject_table ORDER BY SubjectName ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                subjects.add(rs.getString("SubjectName"));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching subjects: " + e.getMessage());
        }

        return subjects;
    }

    // ✅ Get section names only (for convenience in your JComboBox)
    public List<String> getSectionNames() {
        List<String> sections = new ArrayList<>();
        String sql = "SELECT SectionName FROM section_table ORDER BY SectionName ASC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                sections.add(rs.getString("SectionName"));
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching section names: " + e.getMessage());
        }

        return sections;
    }

    // ✅ Get students and their grades per section + subject
    public List<String[]> getStudentsWithGrades(String sectionName, String subjectName) {
        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT 
                s.StudentID,
                CONCAT(s.FirstName, ' ', s.LastName) AS StudentName,
                ? AS Subject,
                MAX(CASE WHEN g.Quarter = '1st' THEN g.Grade END) AS Q1,
                MAX(CASE WHEN g.Quarter = '2nd' THEN g.Grade END) AS Q2,
                MAX(CASE WHEN g.Quarter = '3rd' THEN g.Grade END) AS Q3,
                MAX(CASE WHEN g.Quarter = '4th' THEN g.Grade END) AS Q4,
                ROUND(AVG(g.Grade), 2) AS Average,
                CASE 
                    WHEN AVG(g.Grade) >= 75 THEN 'Passed' 
                    WHEN AVG(g.Grade) IS NULL THEN '' 
                    ELSE 'Failed' 
                END AS Remarks
            FROM student_table s
            INNER JOIN section_table sec ON s.SectionID = sec.SectionID
            LEFT JOIN grade_quarter_table g 
                ON s.StudentID = g.StudentID 
                AND g.SubjectID = (SELECT SubjectID FROM subject_table WHERE SubjectName = ? LIMIT 1)
            WHERE sec.SectionName = ?
            GROUP BY s.StudentID, StudentName
            ORDER BY StudentName ASC;
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, subjectName);
            pst.setString(2, subjectName);
            pst.setString(3, sectionName);

            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                String studentId = rs.getString("StudentID");
                String name = rs.getString("StudentName");
                String subject = rs.getString("Subject");
                String q1 = rs.getString("Q1") == null ? "" : rs.getString("Q1");
                String q2 = rs.getString("Q2") == null ? "" : rs.getString("Q2");
                String q3 = rs.getString("Q3") == null ? "" : rs.getString("Q3");
                String q4 = rs.getString("Q4") == null ? "" : rs.getString("Q4");
                String average = rs.getString("Average") == null ? "" : rs.getString("Average");
                String remarks = rs.getString("Remarks") == null ? "" : rs.getString("Remarks");

                list.add(new String[]{
                    studentId, name, subject, q1, q2, q3, q4, average, remarks
                });
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching student grades: " + e.getMessage());
        }

        return list;
    }
}

