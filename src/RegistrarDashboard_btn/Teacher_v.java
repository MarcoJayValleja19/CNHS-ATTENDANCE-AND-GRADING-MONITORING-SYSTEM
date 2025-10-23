/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package RegistrarDashboard_btn;

import dao.TeacherAssignmentDAO;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.util.List;
import Jframe.RegistrarDashboard;
/**
 *
 * @author Lenovo
 */
public class Teacher_v extends javax.swing.JFrame {
     
    private TeacherAssignmentDAO dao = new TeacherAssignmentDAO();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Teacher_v.class.getName());

    /**
     * Creates new form Teacher_v
     */
    public Teacher_v() {
        initComponents();
        setLocationRelativeTo(null);
        loadDropdowns();
        loadAssignments();
    }
      private void loadDropdowns() {
        jselectteacher.removeAllItems();
        dao.getTeachers().forEach(jselectteacher::addItem);

        jselectsubject.removeAllItems();
        dao.getSubjects().forEach(jselectsubject::addItem);

        jselectsection.removeAllItems();
        dao.getSections().forEach(jselectsection::addItem);
    }
    
        private void loadAssignments() {
        DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Teacher", "Subject", "Section"}, 0);
        List<String[]> data = dao.getAllAssignments();
        for (String[] row : data) {
            model.addRow(row);
        }
        jTable1.setModel(model);

        // Hide ID column
        TableColumnModel tcm = jTable1.getColumnModel();
        tcm.getColumn(0).setMinWidth(0);
        tcm.getColumn(0).setMaxWidth(0);
        tcm.getColumn(0).setPreferredWidth(0);
    }
      


        
    
    
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jselectteacher = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jselectsubject = new javax.swing.JComboBox<>();
        jselectsection = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        jButton2 = new javax.swing.JButton();
        jassignment = new javax.swing.JButton();
        jreturn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(810, 120));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel2.setText("TEACHER ASSIGNMENT PANEL");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(189, 189, 189)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 336, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(295, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 378, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(205, 205, 205))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel1)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 820, -1));

        jselectteacher.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TeCHE 1", "Item 2", "Item 3", "Item 4" }));
        jselectteacher.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentHidden(java.awt.event.ComponentEvent evt) {
                jselectteacherComponentHidden(evt);
            }
        });
        jselectteacher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jselectteacherActionPerformed(evt);
            }
        });
        getContentPane().add(jselectteacher, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 150, 137, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Select Teacher :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(62, 150, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Select Subject :");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(66, 211, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setText("Select Section :");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 280, -1, -1));

        jselectsubject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TeCHE 1", "Item 2", "Item 3", "Item 4" }));
        jselectsubject.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentHidden(java.awt.event.ComponentEvent evt) {
                jselectsubjectComponentHidden(evt);
            }
        });
        jselectsubject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jselectsubjectActionPerformed(evt);
            }
        });
        getContentPane().add(jselectsubject, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 211, 137, -1));

        jselectsection.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TeCHE 1", "Item 2", "Item 3", "Item 4" }));
        jselectsection.addComponentListener(new java.awt.event.ComponentAdapter() {
            public void componentHidden(java.awt.event.ComponentEvent evt) {
                jselectsectionComponentHidden(evt);
            }
        });
        getContentPane().add(jselectsection, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 280, 137, -1));

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Teacher", "Subject", "Section"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(jTable1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 456, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 376, Short.MAX_VALUE)
                .addContainerGap())
        );

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 130, 470, 390));

        jPanel3.setBackground(new java.awt.Color(204, 255, 204));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton2.setText("Remove Assignment");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jassignment.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jassignment.setText("Assign Subject");
        jassignment.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jassignmentActionPerformed(evt);
            }
        });

        jreturn.setBackground(new java.awt.Color(255, 51, 51));
        jreturn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jreturn.setText("Return");
        jreturn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jreturnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jassignment)
                .addGap(21, 21, 21)
                .addComponent(jButton2, javax.swing.GroupLayout.DEFAULT_SIZE, 149, Short.MAX_VALUE)
                .addGap(30, 30, 30))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jreturn)
                .addGap(42, 42, 42))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(196, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jassignment, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(85, 85, 85)
                .addComponent(jreturn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        getContentPane().add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 320, 380));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jselectteacherComponentHidden(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jselectteacherComponentHidden
        // TODO add your handling code here:
    }//GEN-LAST:event_jselectteacherComponentHidden

    private void jselectsubjectComponentHidden(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jselectsubjectComponentHidden
        // TODO add your handling code here:
    }//GEN-LAST:event_jselectsubjectComponentHidden

    private void jselectsectionComponentHidden(java.awt.event.ComponentEvent evt) {//GEN-FIRST:event_jselectsectionComponentHidden
        // TODO add your handling code here:
    }//GEN-LAST:event_jselectsectionComponentHidden

    private void jassignmentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jassignmentActionPerformed
        try {
            if (jselectteacher.getSelectedItem() == null ||
                jselectsubject.getSelectedItem() == null ||
                jselectsection.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Please select all fields.");
                return;
            }

            int teacherID = Integer.parseInt(jselectteacher.getSelectedItem().toString().split(" - ")[0]);
            int subjectID = Integer.parseInt(jselectsubject.getSelectedItem().toString().split(" - ")[0]);
            int sectionID = Integer.parseInt(jselectsection.getSelectedItem().toString().split(" - ")[0]);

            boolean success = dao.assignSubject(teacherID, subjectID, sectionID);
            if (success) {
                JOptionPane.showMessageDialog(this, "✅ Subject assigned successfully!");
                loadAssignments();
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Assignment already exists or failed.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
        
    }//GEN-LAST:event_jassignmentActionPerformed

     
    
    
    
    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select an assignment to delete.");
            return;
        }

        int assignmentID = Integer.parseInt(jTable1.getValueAt(selectedRow, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this assignment?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.deleteAssignment(assignmentID)) {
                JOptionPane.showMessageDialog(this, "Assignment deleted successfully!");
                loadAssignments();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete assignment.");
            }
        }
    

       
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jselectteacherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jselectteacherActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jselectteacherActionPerformed

    private void jreturnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jreturnActionPerformed
     RegistrarDashboard rd = new RegistrarDashboard();
        rd.setVisible(true); // Hides current frame
    this.dispose();   
    }//GEN-LAST:event_jreturnActionPerformed

    private void jselectsubjectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jselectsubjectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jselectsubjectActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new Teacher_v().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JButton jassignment;
    private javax.swing.JButton jreturn;
    private javax.swing.JComboBox<String> jselectsection;
    private javax.swing.JComboBox<String> jselectsubject;
    private javax.swing.JComboBox<String> jselectteacher;
    // End of variables declaration//GEN-END:variables
}
