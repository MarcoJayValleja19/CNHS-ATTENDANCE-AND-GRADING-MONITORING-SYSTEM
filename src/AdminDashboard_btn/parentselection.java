/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package AdminDashboard_btn;

import dao.StudentDAO;
import model.Student;
import java.util.List;
import javax.swing.*;
import java.awt.event.*;



public class parentselection extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(parentselection.class.getName());    
    private int selectedStudentId = 0;
    private String selectedStudentName = "";
    private List<Student> studentResults;

  
    public parentselection() {
      initComponents();
      setLocationRelativeTo(null);
      setTitle("Select Student");

    jsearchstudent.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                searchStudents();
            }
        });

        // ✅ Double click = auto select & close
        jList1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    handleSelectionAndClose();
                }
            }
        });
    }
   
    
   
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jexit = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jselect = new javax.swing.JButton();
        jsearchstudent = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jList1 = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(153, 204, 255));

        jexit.setBackground(new java.awt.Color(255, 0, 0));
        jexit.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jexit.setText("Exit");
        jexit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jexitActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel1.setText("Select Student :");

        jselect.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jselect.setText("Select");
        jselect.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jselectActionPerformed(evt);
            }
        });

        jScrollPane1.setViewportView(jList1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(128, 128, 128)
                .addComponent(jselect)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(21, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jsearchstudent, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addComponent(jexit)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap(60, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jsearchstudent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(jexit, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jselect, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    
    
     // ✅ SEARCH FUNCTION
   
     private void searchStudents() {
        String keyword = jsearchstudent.getText().trim();

        if (keyword.isEmpty()) {
            jList1.setListData(new String[0]);
            studentResults = null;
            return;
        }

        StudentDAO dao = new StudentDAO();
        studentResults = dao.searchStudentsByName(keyword);

        if (studentResults.isEmpty()) {
            jList1.setListData(new String[]{"No results found."});
        } else {
            String[] names = studentResults.stream()
                    .map(s -> s.getStudentID() + " - " + s.getFullName())
                    .toArray(String[]::new);
            jList1.setListData(names);
        }
    }
   private void handleSelectionAndClose() {
        int index = jList1.getSelectedIndex();
        if (index < 0 || studentResults == null || studentResults.isEmpty() ||
            "No results found.".equals(jList1.getSelectedValue())) {
            JOptionPane.showMessageDialog(this, "Please select a valid student.", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Student selected = studentResults.get(index);
        selectedStudentId = selected.getStudentID();
        selectedStudentName = selected.getFullName();

        this.dispose(); // close window
    }

    public int getSelectedStudentId() {
        return selectedStudentId;
    }

    public String getSelectedStudentName() {
        return selectedStudentName;
    }
     


    
    private void jexitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jexitActionPerformed
        this.setVisible(false); // Hides current frame
        this.dispose();
    }//GEN-LAST:event_jexitActionPerformed

    private void jselectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jselectActionPerformed
          String selectedValue = jList1.getSelectedValue();

    if (selectedValue == null || selectedValue.equals("No results found.")) {
        JOptionPane.showMessageDialog(this, "Please select a valid student.");
        return;
    }

    // Example format: "23 - Juan Dela Cruz"
    String[] parts = selectedValue.split(" - ", 2);
    selectedStudentId = Integer.parseInt(parts[0]);
    selectedStudentName = parts[1];

    JOptionPane.showMessageDialog(this,
            "Student Selected:\n" + selectedStudentName,
            "Selection Complete",
            JOptionPane.INFORMATION_MESSAGE);

    this.dispose(); // ✅ CLOSE WINDOW AFTER SELECTING
    
    }//GEN-LAST:event_jselectActionPerformed

     
     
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
        java.awt.EventQueue.invokeLater(() -> new parentselection().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JList<String> jList1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton jexit;
    private javax.swing.JTextField jsearchstudent;
    private javax.swing.JButton jselect;
    // End of variables declaration//GEN-END:variables
}
