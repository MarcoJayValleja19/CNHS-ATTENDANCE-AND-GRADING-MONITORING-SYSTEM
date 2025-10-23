/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import dbconnection.DBConnection;
import model.GradeView;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GradesDAO {

    // ✅ Load ALL subjects with all quarters for ONE student
    public List<GradeView> getGradesForStudent(int studentId) {
        List<GradeView> gradeList = new ArrayList<>();

        String sql = """
            SELECT 
                sub.SubjectID,
                sub.SubjectName,
                MAX(CASE WHEN g.Quarter = '1st' THEN g.Grade END) AS firstQ,
                MAX(CASE WHEN g.Quarter = '2nd' THEN g.Grade END) AS secondQ,
                MAX(CASE WHEN g.Quarter = '3rd' THEN g.Grade END) AS thirdQ,
                MAX(CASE WHEN g.Quarter = '4th' THEN g.Grade END) AS fourthQ,
                MAX(g.Remarks) AS Remarks
            FROM subject_table sub
            LEFT JOIN grade_quarter_table g
                ON g.SubjectID = sub.SubjectID
                AND g.StudentID = ?
            GROUP BY sub.SubjectID, sub.SubjectName
            ORDER BY sub.SubjectName ASC;
        """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Double q1 = rs.getDouble("firstQ");
                if (rs.wasNull()) q1 = null;

                Double q2 = rs.getDouble("secondQ");
                if (rs.wasNull()) q2 = null;

                Double q3 = rs.getDouble("thirdQ");
                if (rs.wasNull()) q3 = null;

                Double q4 = rs.getDouble("fourthQ");
                if (rs.wasNull()) q4 = null;

                // ✅ compute average if present
                double sum = 0;
                int count = 0;
                if (q1 != null) { sum += q1; count++; }
                if (q2 != null) { sum += q2; count++; }
                if (q3 != null) { sum += q3; count++; }
                if (q4 != null) { sum += q4; count++; }
                Double avg = count > 0 ? (sum / count) : null;

                gradeList.add(new GradeView(
                    rs.getInt("SubjectID"),
                    rs.getString("SubjectName"),
                    q1, q2, q3, q4,
                    avg,
                    rs.getString("Remarks")
                ));
            }

        } catch (SQLException e) {
            System.err.println("❌ Error fetching grades for parent: " + e.getMessage());
        }

        return gradeList;
    }
}
