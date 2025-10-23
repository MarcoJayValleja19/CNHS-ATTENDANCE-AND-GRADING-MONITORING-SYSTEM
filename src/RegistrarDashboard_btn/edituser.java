/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package RegistrarDashboard_btn;

import java.sql.*;
import javax.swing.JOptionPane;
import dbconnection.DBConnection; // <-- Make sure this is your connection class
import RegistrarDashboard_btn.StudentManagement;

/**
 *
 * @author Lenovo
 */
public class edituser extends javax.swing.JFrame {

    private int studentId;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(edituser.class.getName());

    public edituser() {
        initComponents();
        setLocationRelativeTo(null);
    }

    public edituser(int studentId) {
        initComponents();
        setLocationRelativeTo(null);
        this.studentId = studentId;
        loadStudentData();
        loadSections();
    }

    private void loadStudentData() {
        String query = "SELECT * FROM student_table WHERE StudentID = ?";
        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(query)) {

            pst.setInt(1, studentId);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                jfirstname.setText(rs.getString("FirstName"));
                jlastname.setText(rs.getString("LastName"));
                jdateofbirth.setText(rs.getString("DateOfBirth"));
                jemail.setText(rs.getString("Email"));
                jaddress.setText(rs.getString("Address"));
                jgender.setSelectedItem(rs.getString("Gender"));
            } else {
                JOptionPane.showMessageDialog(this, "Student not found!");
            }

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
            JOptionPane.showMessageDialog(this, "Error loading student data: " + e.getMessage());
        }
    }

    private void loadSections() {
        jsection.removeAllItems();
        String query = "SELECT SectionID, SectionName FROM section_table";
        try (Connection con = DBConnection.getConnection(); PreparedStatement pst = con.prepareStatement(query); ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                jsection.addItem(rs.getString("SectionName"));
            }

        } catch (SQLException e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }
    private int getSectionIdByName(String sectionName) {
    if (sectionName == null || sectionName.equals("No Section Assigned")) {
        return 0; // or NULL if needed
    }

    String sql = "SELECT SectionID FROM section_table WHERE SectionName = ?";
    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(sql)) {

        pst.setString(1, sectionName);
        ResultSet rs = pst.executeQuery();
        if (rs.next()) {
            return rs.getInt("SectionID");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return 0; // fallback if not found
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jfirstname = new javax.swing.JTextField();
        jlastname = new javax.swing.JTextField();
        jdateofbirth = new javax.swing.JTextField();
        jemail = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jgender = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jaddress = new javax.swing.JTextArea();
        jLabel7 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jsection = new javax.swing.JComboBox<>();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jstatus = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jsave = new javax.swing.JToggleButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("DateOfBirth :");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 230, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Email :");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 310, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Gender :");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(14, 450, -1, -1));

        jfirstname.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(jfirstname, new org.netbeans.lib.awtextra.AbsoluteConstraints(201, 100, 192, 36));

        jlastname.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jlastname.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jlastnameActionPerformed(evt);
            }
        });
        getContentPane().add(jlastname, new org.netbeans.lib.awtextra.AbsoluteConstraints(201, 160, 192, 36));

        jdateofbirth.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jdateofbirth.setText("YY/MM/DD");
        jdateofbirth.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jdateofbirthActionPerformed(evt);
            }
        });
        getContentPane().add(jdateofbirth, new org.netbeans.lib.awtextra.AbsoluteConstraints(203, 230, 192, 36));

        jemail.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        getContentPane().add(jemail, new org.netbeans.lib.awtextra.AbsoluteConstraints(201, 300, 192, 36));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setText("First Name :");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 108, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Last Name :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, -1, -1));

        jgender.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jgender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        jgender.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jgenderActionPerformed(evt);
            }
        });
        getContentPane().add(jgender, new org.netbeans.lib.awtextra.AbsoluteConstraints(85, 450, -1, -1));

        jaddress.setColumns(20);
        jaddress.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jaddress.setRows(5);
        jScrollPane1.setViewportView(jaddress);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 350, -1, 73));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Address :");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 370, -1, -1));

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("EDIT STUDENT");

        jsection.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jsection.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        jsection.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsectionActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Section:");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Status:");

        jstatus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jstatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Active", "Archived" }));
        jstatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jstatusActionPerformed(evt);
            }
        });

        jButton1.setBackground(new java.awt.Color(255, 0, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Exit");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jsave.setBackground(new java.awt.Color(204, 255, 204));
        jsave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jsave.setText("Save Changes");
        jsave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsaveActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap(196, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jstatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31)
                        .addComponent(jLabel8)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jsection, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(50, 50, 50))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(196, 196, 196))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 19, 19))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jsave)
                        .addGap(223, 223, 223))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 371, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jsection, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jstatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(jsave, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(61, 61, 61))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 580, 610));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jlastnameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jlastnameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jlastnameActionPerformed

    private void jdateofbirthActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jdateofbirthActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jdateofbirthActionPerformed

    private void jsaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsaveActionPerformed
        String firstName = jfirstname.getText().trim();
    String lastName = jlastname.getText().trim();
    String dob = jdateofbirth.getText().trim();
    String email = jemail.getText().trim();
    String address = jaddress.getText().trim();
    String gender = (String) jgender.getSelectedItem();
    String status = (String) jstatus.getSelectedItem();
    String sectionName = (String) jsection.getSelectedItem();

    if (firstName.isEmpty() || lastName.isEmpty() || dob.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please fill in all required fields!");
        return;
    }

    // ✅ Convert section name to section ID
    int sectionId = getSectionIdByName(sectionName);

    // ✅ FIXED COLUMN NAMES + StudentID spelling
    String updateQuery = "UPDATE student_table SET FirstName=?, LastName=?, DateOfBirth=?, Email=?, Address=?, Gender=?, Status=?, SectionID=? WHERE StudentID=?";

    try (Connection con = DBConnection.getConnection();
         PreparedStatement pst = con.prepareStatement(updateQuery)) {

        pst.setString(1, firstName);
        pst.setString(2, lastName);
        pst.setString(3, dob);
        pst.setString(4, email);
        pst.setString(5, address);
        pst.setString(6, gender);
        pst.setString(7, status);
        pst.setInt(8, sectionId);
        pst.setInt(9, studentId);  // ✅ Correct ID name

        int rowsUpdated = pst.executeUpdate();

        if (rowsUpdated > 0) {
            JOptionPane.showMessageDialog(this, "Student updated successfully!");
            new StudentManagement().setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "No student updated!");
        }

    } catch (SQLException e) {
        logger.log(java.util.logging.Level.SEVERE, null, e);
        JOptionPane.showMessageDialog(this, "Error updating student: " + e.getMessage());
    }


    }//GEN-LAST:event_jsaveActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        StudentManagement sm = new StudentManagement();
        sm.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jgenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jgenderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jgenderActionPerformed

    private void jstatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jstatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jstatusActionPerformed

    private void jsectionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsectionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jsectionActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new edituser().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea jaddress;
    private javax.swing.JTextField jdateofbirth;
    private javax.swing.JTextField jemail;
    private javax.swing.JTextField jfirstname;
    private javax.swing.JComboBox<String> jgender;
    private javax.swing.JTextField jlastname;
    private javax.swing.JToggleButton jsave;
    private javax.swing.JComboBox<String> jsection;
    private javax.swing.JComboBox<String> jstatus;
    // End of variables declaration//GEN-END:variables
}
