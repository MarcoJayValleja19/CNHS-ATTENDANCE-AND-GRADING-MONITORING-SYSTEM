/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JInternalFrame.java to edit this template
 */
package AdminDashboard_btn;

import dbconnection.DBConnection;
import javax.swing.*;
import javax.swing.plaf.basic.BasicInternalFrameUI;
import java.sql.*;

public class EditUser extends javax.swing.JInternalFrame {

    private int userId; // stores the ID of the user being edited

    public EditUser(int userId, String username, String password, String roleName, String status) {
        this.userId = userId;
        initComponents();

        // remove top bar
        this.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        BasicInternalFrameUI ui = (BasicInternalFrameUI) this.getUI();
        ui.setNorthPane(null);

        // populate form fields
        adduserusername.setText(username);
        adduserpass.setText(password);
        jrole.setSelectedItem(roleName);
        jstatus.setSelectedItem(status);

        // add save button functionality
        jsavechanges.addActionListener(evt -> saveUser());
        jshowpass.addActionListener(evt -> togglePasswordVisibility());
    }

    private void togglePasswordVisibility() {
        if (jshowpass.isSelected()) {
            adduserpass.setEchoChar((char) 0); // show password
        } else {
            adduserpass.setEchoChar('*'); // hide password
        }
    }

    private void saveUser() {
        String username = adduserusername.getText().trim();
        String password = new String(adduserpass.getPassword()).trim();
        String roleName = jrole.getSelectedItem().toString();
        String status = jstatus.getSelectedItem().toString();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Username and Password cannot be empty.");
            return;
        }

        int roleId = getRoleIdByName(roleName);

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(
                "UPDATE user_account_table SET Username=?, Password=?, RoleId=?, Status=? WHERE UserID=?")) {

            pst.setString(1, username);
            pst.setString(2, password);
            pst.setInt(3, roleId);
            pst.setString(4, status);
            pst.setInt(5, userId); // Make sure userId is stored when opening EditUser

            int updated = pst.executeUpdate();

            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "User updated successfully!");
                dispose(); // Close the edit window

                // ✅ Step 5: Refresh the AdminDashboard table automatically
                java.awt.Container parent = getParent();
                while (parent != null && !(parent instanceof Jframe.AdminDashboard)) {
                    parent = parent.getParent();
                }

                if (parent instanceof Jframe.AdminDashboard dashboard) {
                    dashboard.loadUserData(); // reload user list
                }

            } else {
                JOptionPane.showMessageDialog(this, "Failed to update user.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating user: " + ex.getMessage());
        }
    }

    private int getRoleIdByName(String roleName) {
        int roleId = 0;
        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement("SELECT RoleID FROM role_table WHERE RoleType = ?");
) {
            pst.setString(1, roleName);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                roleId = rs.getInt("RoleID");
            }
        } catch (SQLException e) {
            System.out.println("Error getting role ID: " + e.getMessage());
        }
        return roleId;
    }

    // ✅ Save Button Action
    private void jsaveuserActionPerformed(java.awt.event.ActionEvent evt) {
        String username = adduserusername.getText();
        String password = new String(adduserpass.getPassword());
        String roleName = jrole.getSelectedItem().toString();
        String status = jstatus.getSelectedItem().toString();

        int roleId = getRoleIdByName(roleName);

        try (Connection conn = DBConnection.getConnection(); PreparedStatement pst = conn.prepareStatement(
                "UPDATE user_account_table SET Username=?, Password=?, RoleId=?, Status=? WHERE UserID=?")) {

            pst.setString(1, username);
            pst.setString(2, password);
            pst.setInt(3, roleId);
            pst.setString(4, status);
            pst.setInt(5, userId);

            int updated = pst.executeUpdate();

            if (updated > 0) {
                JOptionPane.showMessageDialog(this, "User updated successfully!");
                dispose(); // closes this frame
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update user.");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error updating user: " + ex.getMessage());
        }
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
        jsavechanges = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jrole = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        jshowpass = new javax.swing.JCheckBox();
        jLabel3 = new javax.swing.JLabel();
        adduserusername = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        adduserpass = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        jstatus = new javax.swing.JComboBox<>();

        setMaximumSize(new java.awt.Dimension(620, 451));
        setMinimumSize(new java.awt.Dimension(620, 451));
        setPreferredSize(new java.awt.Dimension(620, 451));

        jPanel1.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jPanel1.setMaximumSize(new java.awt.Dimension(621, 420));
        jPanel1.setMinimumSize(new java.awt.Dimension(621, 420));

        jsavechanges.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jsavechanges.setText("Save Changes");
        jsavechanges.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsavechangesActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("EDIT USER");

        jrole.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jrole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Admin", "Registrar", "Teacher", "Parent" }));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("Role :");

        jshowpass.setText("Show password");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("Username :");

        adduserusername.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        adduserusername.setPreferredSize(new java.awt.Dimension(220, 40));
        adduserusername.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adduserusernameActionPerformed(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Password :");

        adduserpass.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        adduserpass.setPreferredSize(new java.awt.Dimension(220, 40));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("Status :");

        jstatus.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jstatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Active", "Inactive" }));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jsavechanges, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(210, 210, 210))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(230, 230, 230))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(117, 117, 117)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel4)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jrole, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(226, 226, 226))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel5)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                            .addComponent(jstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel3)
                            .addGap(12, 12, 12)
                            .addComponent(adduserusername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addGap(12, 12, 12)
                            .addComponent(adduserpass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jshowpass)))
                .addContainerGap(121, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(69, 69, 69)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(adduserusername, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(adduserpass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jshowpass)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jstatus, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jrole, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jsavechanges, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(62, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void adduserusernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adduserusernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_adduserusernameActionPerformed

    private void jsavechangesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsavechangesActionPerformed
        saveUser();


    }//GEN-LAST:event_jsavechangesActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField adduserpass;
    private javax.swing.JTextField adduserusername;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JComboBox<String> jrole;
    private javax.swing.JButton jsavechanges;
    private javax.swing.JCheckBox jshowpass;
    private javax.swing.JComboBox<String> jstatus;
    // End of variables declaration//GEN-END:variables

}
