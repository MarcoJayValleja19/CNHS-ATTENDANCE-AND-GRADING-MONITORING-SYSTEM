/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package AdminDashboard_btn;

import dao.TeacherDAO;
import model.Teacher;
import java.sql.*;
import java.util.List;
import javax.swing.*;

/**
 *
 * @author Lenovo
 */
public class teacherselection extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(teacherselection.class.getName());

    private int selectedTeacherId = 0;
    private String selectedTeacherName = "";

    // --- Inner class to hold teacher info for the JComboBox ---
    

         public teacherselection() {
        initComponents();
        loadTeachers();
        setLocationRelativeTo(null);
    }

    // --------------------- Load Teacher List -----------------
    private void loadTeachers() {
        try {
            TeacherDAO dao = new TeacherDAO();
            List<Teacher> teacherList = dao.getAllTeachers();

            jteacher.removeAllItems();

            for (Teacher t : teacherList) {
                jteacher.addItem(t); // toString() in model.Teacher shows full name
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading teachers: " + ex.getMessage(),
                    "Database Error", JOptionPane.ERROR_MESSAGE);
        }
    }



     public int getSelectedTeacherId() {
        return selectedTeacherId;
    }

    public String getSelectedTeacherName() {
        return selectedTeacherName;
    }
     
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jteacher = new javax.swing.JComboBox<>();
        jselect = new javax.swing.JButton();
        jexit = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Select Teacher :");

        jteacher.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jteacher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jteacherActionPerformed(evt);
            }
        });

        jselect.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jselect.setText("Select");
        jselect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jselectActionPerformed(evt);
            }
        });

        jexit.setBackground(new java.awt.Color(255, 0, 0));
        jexit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jexit.setText("Exit");
        jexit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jexitActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jteacher, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(jselect)))
                .addContainerGap(68, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jexit)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jexit, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jteacher, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 46, Short.MAX_VALUE)
                .addComponent(jselect)
                .addGap(18, 18, 18))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jexitActionPerformed
      this.setVisible(false); // Hides current frame
    this.dispose();
    }//GEN-LAST:event_jexitActionPerformed

    private void jselectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jselectActionPerformed
    Teacher selected = (Teacher) jteacher.getSelectedItem();
    if (selected != null) {
        selectedTeacherId = selected.getTeacherID();
        selectedTeacherName = selected.getFullName();

        // ✅ Save to session
        Helper.TeacherSession.setTeacherID(selectedTeacherId);

        JOptionPane.showMessageDialog(this, "Selected Teacher: " + selectedTeacherName);
        dispose();
    } else {
        JOptionPane.showMessageDialog(this, "Please select a teacher first!");
    }
    
    }//GEN-LAST:event_jselectActionPerformed
    
    
    
      
    private void jteacherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jteacherActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jteacherActionPerformed
      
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
        java.awt.EventQueue.invokeLater(() -> new teacherselection().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JButton jexit;
    private javax.swing.JButton jselect;
    private javax.swing.JComboBox<model.Teacher> jteacher;
    // End of variables declaration//GEN-END:variables
}
