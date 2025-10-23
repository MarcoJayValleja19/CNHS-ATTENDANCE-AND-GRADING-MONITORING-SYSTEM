/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherReportDAO {

    public List<String[]> getTeacherReport() {
        List<String[]> list = new ArrayList<>();

        String sql = """
            SELECT DISTINCT 
                CONCAT(t.FirstName, ' ', t.LastName) AS TeacherName,
                subj.SubjectName,
                sec.SectionName
            FROM teacher_table t
            INNER JOIN grade_quarter_table gqt ON t.TeacherID = gqt.TeacherID
            INNER JOIN subject_table subj ON gqt.SubjectID = subj.SubjectID
            INNER JOIN section_table sec ON gqt.SectionID = sec.SectionID
            ORDER BY TeacherName, subj.SubjectName, sec.SectionName
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new String[]{
                    rs.getString("TeacherName"),
                    rs.getString("SubjectName"),
                    rs.getString("SectionName")
                });
            }

        } catch (SQLException e) {
            System.out.println("❌ Error fetching teacher report: " + e.getMessage());
        }

        return list;
    }
}

