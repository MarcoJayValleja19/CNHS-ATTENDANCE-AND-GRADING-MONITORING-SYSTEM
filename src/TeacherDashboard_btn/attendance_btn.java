package TeacherDashboard_btn;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import dbconnection.DBConnection;
import java.sql.*;
import dao.*;

public class attendance_btn extends javax.swing.JFrame {

    public attendance_btn() {
        initComponents();
        setLocationRelativeTo(null);
        loadDates();
        loadSections();
        loadSubjects();

    }

    private void loadSections() {
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT SectionID, SectionName FROM section_table")) {

            jsectioncombo.removeAllItems();
            while (rs.next()) {
                int id = rs.getInt("SectionID");
                String name = rs.getString("SectionName");
                jsectioncombo.addItem(new SectionItem(id, name));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadSubjects() {
        try (Connection conn = DBConnection.getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery("SELECT SubjectID, SubjectName FROM subject_table")) {

            jsubjectcombo.removeAllItems(); // ✅ Correct combo box name
            while (rs.next()) {
                int id = rs.getInt("SubjectID");
                String name = rs.getString("SubjectName");
                jsubjectcombo.addItem(new SubjectItem(id, name)); // ✅ Correct combo variable
            }
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading subjects: " + e.getMessage());
        }
    }

    private void loadStudents(int sectionID, int subjectID) {
        javax.swing.table.DefaultTableModel model
                = (javax.swing.table.DefaultTableModel) jtable.getModel();
        model.setRowCount(0); // clear table

        String query = "SELECT StudentID, CONCAT(FirstName, ' ', LastName) AS StudentName "
                + "FROM student_table WHERE SectionID = ?";

        try (Connection conn = DBConnection.getConnection(); PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, sectionID);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int studentID = rs.getInt("StudentID");
                String name = rs.getString("StudentName");
                model.addRow(new Object[]{studentID, name, "Present", ""});
            }

            if (model.getRowCount() == 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "No students found for this section.");
            }

            rs.close();
            ps.close();

        } catch (SQLException e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading students: " + e.getMessage());
        }
    }

    private void loadDates() {
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd");
        jdate.removeAllItems();
        for (int i = 0; i < 15; i++) { // today + next 14 days
            java.time.LocalDate date = today.plusDays(i);
            jdate.addItem(date.format(formatter));
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jdate = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jsectioncombo = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jsubjectcombo = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        save_btn = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jpresent = new javax.swing.JButton();
        jabsent = new javax.swing.JButton();
        back_btn = new javax.swing.JButton();
        jloadstudent = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtable = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();

        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(153, 204, 255));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("ATTENDANCE ");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(319, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(285, 285, 285))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(38, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(30, 30, 30))
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 770, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel2.setText("Date:");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 121, -1, -1));

        jdate.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jdate.setMaximumRowCount(5);
        jdate.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "2025-10-10", "2025-10-11", "2025-10-12", "2025-10-13", "2025-10-14", "2025-10-15", "2025-10-16", "2025-10-17", "2025-10-18", "2025-10-19", "2025-10-20", "2025-10-21", "2025-10-22", "2025-10-23", "2025-10-24", "2025-10-25", "2025-10-26", "2025-10-27", "2025-10-28", "2025-10-29", "2025-10-30", " " }));
        jdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdateActionPerformed(evt);
            }
        });
        getContentPane().add(jdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 118, 126, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Section :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(197, 121, -1, -1));

        jsectioncombo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jsectioncombo.setMaximumRowCount(5);
        jsectioncombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsectioncomboActionPerformed(evt);
            }
        });
        getContentPane().add(jsectioncombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(266, 118, 126, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Subject");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(398, 121, -1, -1));

        jsubjectcombo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jsubjectcombo.setMaximumRowCount(5);
        jsubjectcombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsubjectcomboActionPerformed(evt);
            }
        });
        getContentPane().add(jsubjectcombo, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 118, 126, -1));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));

        save_btn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        save_btn.setText("Save");
        save_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                save_btnActionPerformed(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(204, 255, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jpresent.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jpresent.setText("Present");
        jpresent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jpresentActionPerformed(evt);
            }
        });

        jabsent.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jabsent.setText("Absent");
        jabsent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jabsentActionPerformed(evt);
            }
        });

        back_btn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        back_btn.setText("Back");
        back_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                back_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(32, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(back_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jabsent, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jpresent, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jabsent)
                .addGap(43, 43, 43)
                .addComponent(jpresent)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 231, Short.MAX_VALUE)
                .addComponent(back_btn)
                .addGap(14, 14, 14))
        );

        jloadstudent.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jloadstudent.setText("Load Students");
        jloadstudent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jloadstudentActionPerformed(evt);
            }
        });

        jtable.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jtable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "No.", "Students Name", "Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jtable);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(save_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 565, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jloadstudent)))
                .addGap(21, 21, 21))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addComponent(jloadstudent)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(save_btn)))
                .addGap(32, 32, 32))
        );

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 100, 770, 490));

        jPanel4.setBackground(new java.awt.Color(255, 255, 153));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 548, Short.MAX_VALUE)
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 368, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 550, 370));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jloadstudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jloadstudentActionPerformed
        SectionItem selectedSection = (SectionItem) jsectioncombo.getSelectedItem();
        SubjectItem selectedSubject = (SubjectItem) jsubjectcombo.getSelectedItem();

        if (selectedSection == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a section first!");
            return;
        }
        if (selectedSubject == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a subject first!");
            return;
        }

        int sectionID = selectedSection.getId();
        int subjectID = selectedSubject.getId(); // still used later for attendance saving

        loadStudents(sectionID, subjectID);
    }//GEN-LAST:event_jloadstudentActionPerformed

    private void jdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jdateActionPerformed
        jdate.removeAllItems();
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        for (int i = 0; i < 10; i++) {
            LocalDate nextDate = today.plusDays(i);
            jdate.addItem(nextDate.format(formatter));
        }

    }//GEN-LAST:event_jdateActionPerformed

    private void save_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_save_btnActionPerformed

        try (Connection conn = DBConnection.getConnection()) {
        String date = (String) jdate.getSelectedItem();
        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) jtable.getModel();

        SectionItem selectedSection = (SectionItem) jsectioncombo.getSelectedItem();
        SubjectItem selectedSubject = (SubjectItem) jsubjectcombo.getSelectedItem();

        if (selectedSection == null || selectedSubject == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select Section and Subject before saving.");
            return;
        }

        int sectionID = selectedSection.getId();
        int subjectID = selectedSubject.getId();

        // ✅ This handles both INSERT and UPDATE
        String insertQuery = "INSERT INTO attendance_table (StudentID, Date, SectionID, SubjectID, Status) "
                + "VALUES (?, ?, ?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE Status = VALUES(Status)";

        PreparedStatement ps = conn.prepareStatement(insertQuery);

        for (int i = 0; i < model.getRowCount(); i++) {
            int studentID = Integer.parseInt(model.getValueAt(i, 0).toString());
            String status = model.getValueAt(i, 2).toString();

            ps.setInt(1, studentID);
            ps.setString(2, date);
            ps.setInt(3, sectionID);
            ps.setInt(4, subjectID);
            ps.setString(5, status);

            ps.addBatch();
        }

        ps.executeBatch();
        javax.swing.JOptionPane.showMessageDialog(this, "Attendance saved successfully!");
    } catch (Exception e) {
        e.printStackTrace();
        javax.swing.JOptionPane.showMessageDialog(this, "Error saving attendance: " + e.getMessage());
    }
    }//GEN-LAST:event_save_btnActionPerformed

    private void back_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_back_btnActionPerformed

        int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                "Are you sure you want to go back?",
                "Confirm",
                javax.swing.JOptionPane.YES_NO_OPTION);

        if (confirm == javax.swing.JOptionPane.YES_OPTION) {
            new Jframe.TeacherDashboard().setVisible(true);
            this.dispose();
        }


    }//GEN-LAST:event_back_btnActionPerformed

    private void jsectioncomboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsectioncomboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jsectioncomboActionPerformed

    private void jsubjectcomboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsubjectcomboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jsubjectcomboActionPerformed

    private void jabsentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jabsentActionPerformed
        int selectedRow = jtable.getSelectedRow();
        if (selectedRow != -1) {
            jtable.setValueAt("Absent", selectedRow, 2); // column 2 = Status
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a student first.");
        }
    }//GEN-LAST:event_jabsentActionPerformed

    private void jpresentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jpresentActionPerformed
        int selectedRow = jtable.getSelectedRow();
        if (selectedRow != -1) {
            jtable.setValueAt("Present", selectedRow, 2); // column 2 = Status
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a student first.");
        }
    }//GEN-LAST:event_jpresentActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton back_btn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton jabsent;
    private javax.swing.JComboBox<String> jdate;
    private javax.swing.JButton jloadstudent;
    private javax.swing.JButton jpresent;
    private javax.swing.JComboBox<SectionItem> jsectioncombo;
    private javax.swing.JComboBox<SubjectItem> jsubjectcombo;
    private javax.swing.JTable jtable;
    private javax.swing.JButton save_btn;
    // End of variables declaration//GEN-END:variables

}
