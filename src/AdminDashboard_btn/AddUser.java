/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package AdminDashboard_btn;

import javax.swing.plaf.basic.BasicInternalFrameUI;
import dbconnection.DBConnection;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

/**
 *
 * @author Lenovo
 */
public class AddUser extends javax.swing.JInternalFrame {

    private javax.swing.JTextField txtUsername;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JComboBox<String> comboRole;
    private javax.swing.JComboBox<String> comboStatus;
    private javax.swing.JButton btnSave;
    private int selectedTeacherID = 0;
    private int selectedStudentID = 0;
    private String selectedStudentName = "";

    /**
     * Creates new form AddUser
     */
    public AddUser() {
        initComponents();
        this.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        BasicInternalFrameUI ui = (BasicInternalFrameUI) this.getUI();

        // Make JInternalFrame unmovable
        ui.getNorthPane().removeMouseMotionListener(ui.getNorthPane().getMouseMotionListeners()[0]);
        ui.setNorthPane(null);

        // ✅ Add Action Listener for Save Button
        jsaveuser.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveUserToDatabase();
            }
        });

    }

    private void saveUserToDatabase() {
        String username = adduserusername.getText().trim();
        String password = new String(adduserpass.getPassword());
        String roleType = (String) jrole.getSelectedItem();
        String status = (String) jstatus.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int roleId = getRoleId(roleType); // ✅ Get RoleID from role_table
        if (roleId == 0) {
            JOptionPane.showMessageDialog(this, "Invalid role type.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ✅ Teacher validation
        if ("Teacher".equals(roleType) && selectedTeacherID == 0) {
            JOptionPane.showMessageDialog(this, "Please select a teacher for this user.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // ✅ Parent validation (must choose a student)
        if ("Parent".equals(roleType) && selectedStudentID == 0) {
            JOptionPane.showMessageDialog(this, "Please select a student to link with this parent.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO User_Account_Table (RoleID, Username, Password, Status, TeacherID) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, roleId);
            pstmt.setString(2, username);
            pstmt.setString(3, password);
            pstmt.setString(4, status);

            if ("Teacher".equals(roleType)) {
                pstmt.setInt(5, selectedTeacherID);
            } else {
                pstmt.setNull(5, java.sql.Types.INTEGER);
            }

            pstmt.executeUpdate();

            // ✅ If Parent role, retrieve UserID & link to student
            if ("Parent".equals(roleType)) {
                String getUserSql = "SELECT UserID FROM User_Account_Table WHERE Username = ?";
                PreparedStatement psUser = conn.prepareStatement(getUserSql);
                psUser.setString(1, username);
                ResultSet rsUser = psUser.executeQuery();

                if (rsUser.next()) {
                    int parentUserID = rsUser.getInt("UserID");

                    String updateSql = "UPDATE student_table SET ParentUserID = ? WHERE StudentID = ?";
                    PreparedStatement psUpdate = conn.prepareStatement(updateSql);
                    psUpdate.setInt(1, parentUserID);
                    psUpdate.setInt(2, selectedStudentID);
                    psUpdate.executeUpdate();
                }
            }

            JOptionPane.showMessageDialog(this, "User added successfully!");
            adduserusername.setText("");
            adduserpass.setText("");
            selectedTeacherID = 0;
            selectedStudentID = 0;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private int getRoleId(String roleType) {
        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT RoleID FROM role_table WHERE RoleType = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, roleType);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("RoleID");
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error retrieving RoleID: " + e.getMessage());
        }
        return 0;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        adduserpass = new javax.swing.JPasswordField();
        adduserusername = new javax.swing.JTextField();
        jshowpass = new javax.swing.JCheckBox();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jrole = new javax.swing.JComboBox<>();
        jstatus = new javax.swing.JComboBox<>();
        jsaveuser = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        setBackground(new java.awt.Color(240, 240, 240));
        setMaximumSize(new java.awt.Dimension(620, 451));
        setMinimumSize(new java.awt.Dimension(620, 451));
        setPreferredSize(new java.awt.Dimension(620, 451));

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel2.setMaximumSize(new java.awt.Dimension(621, 420));
        jPanel2.setMinimumSize(new java.awt.Dimension(621, 420));
        jPanel2.setPreferredSize(new java.awt.Dimension(621, 420));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("ADD USER");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Username :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Password :");

        adduserpass.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        adduserpass.setPreferredSize(new java.awt.Dimension(220, 40));

        adduserusername.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        adduserusername.setPreferredSize(new java.awt.Dimension(220, 40));

        jshowpass.setText("Show password");
        jshowpass.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jshowpassActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Status :");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Role :");

        jrole.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jrole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Registrar", "Teacher", "Parent" }));
        jrole.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jroleActionPerformed(evt);
            }
        });

        jstatus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jstatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Active", "Inactive" }));

        jsaveuser.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jsaveuser.setText("Save");
        jsaveuser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsaveuserActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(120, 120, 120)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jshowpass)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel3)
                                    .addGap(12, 12, 12)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(adduserusername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addGap(20, 20, 20)
                                            .addComponent(jLabel1))))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addGap(5, 5, 5)
                                    .addComponent(jLabel2)
                                    .addGap(12, 12, 12)
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jsaveuser, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(adduserpass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jrole, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(64, 64, 64)
                        .addComponent(jLabel5)
                        .addGap(12, 12, 12)
                        .addComponent(jstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addComponent(jLabel1)
                .addGap(28, 28, 28)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(adduserusername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(adduserpass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jshowpass)
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jrole, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jsaveuser, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 596, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jshowpassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jshowpassActionPerformed
        if (jshowpass.isSelected()) {
            adduserpass.setEchoChar((char) 0);
        } else {
            adduserpass.setEchoChar('•');
        }
    }//GEN-LAST:event_jshowpassActionPerformed

    private void jsaveuserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsaveuserActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jsaveuserActionPerformed

    private void jroleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jroleActionPerformed
        String selectedRole = (String) jrole.getSelectedItem();

        if ("Teacher".equals(selectedRole)) {
            teacherselection ts = new teacherselection();
            ts.setVisible(true);

            // Add a listener so when teacherselection closes, we can get the teacher info
            ts.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    int teacherId = ts.getSelectedTeacherId();
                    String teacherName = ts.getSelectedTeacherName();

                    if (teacherId > 0) {
                        JOptionPane.showMessageDialog(null,
                                "Selected Teacher: " + teacherName + " (ID: " + teacherId + ")");
                        selectedTeacherID = teacherId;
                    } else {
                        JOptionPane.showMessageDialog(null, "No teacher selected.");
                    }
                }
            });
        }
        if ("Parent".equals(selectedRole)) {
            parentselection ps = new parentselection();
            ps.setVisible(true);

            ps.addWindowListener(new java.awt.event.WindowAdapter() {
                @Override
                public void windowClosed(java.awt.event.WindowEvent e) {
                    int studentId = ps.getSelectedStudentId();
                    String studentName = ps.getSelectedStudentName();

                    if (studentId > 0) {
                        JOptionPane.showMessageDialog(null,
                                "Linked to student: " + studentName + " (ID: " + studentId + ")");
                        selectedStudentID = studentId;
                    } else {
                        JOptionPane.showMessageDialog(null, "No student selected.");
                    }
                }
            });
        }


    }//GEN-LAST:event_jroleActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField adduserpass;
    private javax.swing.JTextField adduserusername;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JComboBox<String> jrole;
    private javax.swing.JButton jsaveuser;
    private javax.swing.JCheckBox jshowpass;
    private javax.swing.JComboBox<String> jstatus;
    // End of variables declaration//GEN-END:variables
}
