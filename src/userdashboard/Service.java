
package userdashboard;

import config.session;
import javax.swing.JOptionPane;  
import userdashboard.PetOwner;
import userdashboard.Service;
import userdashboard.Plot;
import userdashboard.UserProfile;

public class Service extends javax.swing.JFrame {

    
    public Service() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Home2 = new javax.swing.JButton();
        Pet2 = new javax.swing.JButton();
        Service2 = new javax.swing.JButton();
        Plot2 = new javax.swing.JButton();
        Settings2 = new javax.swing.JButton();
        Acoount3 = new javax.swing.JButton();
        Petowner3 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        PET3 = new javax.swing.JLabel();
        ADD1 = new javax.swing.JButton();
        UPDATE2 = new javax.swing.JButton();
        DELETE3 = new javax.swing.JButton();
        SEARCHBAR1 = new javax.swing.JTextField();
        SEARCH1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        serviceid = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        service_id = new javax.swing.JTextField();
        name = new javax.swing.JLabel();
        dateservice = new javax.swing.JLabel();
        cost = new javax.swing.JTextField();
        Petidowner2 = new javax.swing.JLabel();
        cost12 = new javax.swing.JLabel();
        pet_id = new javax.swing.JTextField();
        complete2 = new javax.swing.JButton();
        cancel3 = new javax.swing.JButton();
        service_type = new javax.swing.JComboBox<>();
        petid5 = new javax.swing.JLabel();
        date_of_service = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/small logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 90));

        Home2.setBackground(new java.awt.Color(102, 51, 0));
        Home2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Home2.setForeground(new java.awt.Color(255, 255, 255));
        Home2.setText("HOME");
        Home2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home2ActionPerformed(evt);
            }
        });
        jPanel2.add(Home2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 210, 50));

        Pet2.setBackground(new java.awt.Color(102, 51, 0));
        Pet2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Pet2.setForeground(new java.awt.Color(255, 255, 255));
        Pet2.setText("PET");
        Pet2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Pet2ActionPerformed(evt);
            }
        });
        jPanel2.add(Pet2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, 210, 50));

        Service2.setBackground(new java.awt.Color(102, 51, 0));
        Service2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Service2.setForeground(new java.awt.Color(255, 255, 255));
        Service2.setText("SERVICE");
        Service2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Service2ActionPerformed(evt);
            }
        });
        jPanel2.add(Service2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 210, 50));

        Plot2.setBackground(new java.awt.Color(102, 51, 0));
        Plot2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Plot2.setForeground(new java.awt.Color(255, 255, 255));
        Plot2.setText("PLOT");
        Plot2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Plot2ActionPerformed(evt);
            }
        });
        jPanel2.add(Plot2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 510, 210, 50));

        Settings2.setBackground(new java.awt.Color(102, 51, 0));
        Settings2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Settings2.setForeground(new java.awt.Color(255, 255, 255));
        Settings2.setText("SETTINGS");
        Settings2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Settings2ActionPerformed(evt);
            }
        });
        jPanel2.add(Settings2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 580, 210, 50));

        Acoount3.setBackground(new java.awt.Color(102, 51, 0));
        Acoount3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Acoount3.setForeground(new java.awt.Color(255, 255, 255));
        Acoount3.setText("ACCOUNT");
        Acoount3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Acoount3ActionPerformed(evt);
            }
        });
        jPanel2.add(Acoount3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 210, 50));

        Petowner3.setBackground(new java.awt.Color(102, 51, 0));
        Petowner3.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Petowner3.setForeground(new java.awt.Color(255, 255, 255));
        Petowner3.setText("PET OWNER");
        Petowner3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Petowner3ActionPerformed(evt);
            }
        });
        jPanel2.add(Petowner3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 210, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 750));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PET3.setBackground(new java.awt.Color(102, 51, 0));
        PET3.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        PET3.setForeground(new java.awt.Color(255, 255, 255));
        PET3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PET3.setText(" SERVICE");
        jPanel4.add(PET3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 60, 300, 40));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 170));

        ADD1.setBackground(new java.awt.Color(102, 51, 0));
        ADD1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        ADD1.setForeground(new java.awt.Color(255, 255, 255));
        ADD1.setText("ADD");
        ADD1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ADD1ActionPerformed(evt);
            }
        });
        jPanel1.add(ADD1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 180, 130, 40));

        UPDATE2.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UPDATE2.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE2.setText("UPDATE");
        UPDATE2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE2ActionPerformed(evt);
            }
        });
        jPanel1.add(UPDATE2, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, 130, 40));

        DELETE3.setBackground(new java.awt.Color(102, 51, 0));
        DELETE3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        DELETE3.setForeground(new java.awt.Color(255, 255, 255));
        DELETE3.setText("DELETE");
        DELETE3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE3ActionPerformed(evt);
            }
        });
        jPanel1.add(DELETE3, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 120, 40));
        jPanel1.add(SEARCHBAR1, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 180, 260, 40));

        SEARCH1.setBackground(new java.awt.Color(102, 51, 0));
        SEARCH1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        SEARCH1.setForeground(new java.awt.Color(255, 255, 255));
        SEARCH1.setText("SEARCH");
        SEARCH1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCH1ActionPerformed(evt);
            }
        });
        jPanel1.add(SEARCH1, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 180, 150, 40));

        jPanel3.setBackground(new java.awt.Color(102, 51, 0));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        serviceid.setBackground(new java.awt.Color(102, 51, 0));
        serviceid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        serviceid.setForeground(new java.awt.Color(255, 255, 255));
        serviceid.setText("Service ID :");
        jPanel3.add(serviceid, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, -1, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 360, 270, 40));

        service_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                service_idActionPerformed(evt);
            }
        });
        jPanel3.add(service_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 60, 270, 40));

        name.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        name.setForeground(new java.awt.Color(255, 255, 255));
        name.setText("Service Type:");
        jPanel3.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 120, -1, 40));

        dateservice.setBackground(new java.awt.Color(102, 51, 0));
        dateservice.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        dateservice.setForeground(new java.awt.Color(255, 255, 255));
        dateservice.setText("Date of Service :");
        jPanel3.add(dateservice, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 180, 140, 40));

        cost.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                costActionPerformed(evt);
            }
        });
        jPanel3.add(cost, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, 270, 40));

        Petidowner2.setBackground(new java.awt.Color(102, 51, 0));
        Petidowner2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Petidowner2.setForeground(new java.awt.Color(255, 255, 255));
        Petidowner2.setText("Pet ID Owner :");
        jPanel3.add(Petidowner2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, 130, 40));

        cost12.setBackground(new java.awt.Color(102, 51, 0));
        cost12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cost12.setForeground(new java.awt.Color(255, 255, 255));
        cost12.setText("Cost :");
        jPanel3.add(cost12, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 240, 50, 40));

        pet_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 300, 270, 40));

        complete2.setBackground(new java.awt.Color(102, 51, 0));
        complete2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete2.setForeground(new java.awt.Color(255, 255, 255));
        complete2.setText("Complete");
        complete2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                complete2ActionPerformed(evt);
            }
        });
        jPanel3.add(complete2, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 440, 150, 40));

        cancel3.setBackground(new java.awt.Color(102, 51, 0));
        cancel3.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel3.setForeground(new java.awt.Color(255, 255, 255));
        cancel3.setText("Cancel");
        cancel3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel3ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 440, 150, 40));

        service_type.setBackground(new java.awt.Color(102, 51, 0));
        service_type.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        service_type.setForeground(new java.awt.Color(255, 255, 255));
        service_type.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " BURIAL ( ₱2,500 )", " CREMATION ( ₱1,000 )" }));
        jPanel3.add(service_type, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, 270, 40));

        petid5.setBackground(new java.awt.Color(102, 51, 0));
        petid5.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        petid5.setForeground(new java.awt.Color(255, 255, 255));
        petid5.setText("Pet ID :");
        jPanel3.add(petid5, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 300, -1, 40));

        date_of_service.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date_of_serviceActionPerformed(evt);
            }
        });
        jPanel3.add(date_of_service, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, 270, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 230, 830, 510));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1100, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 750, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Home2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home2ActionPerformed
    JOptionPane.showMessageDialog(this, "Navigating to Home...");
    }//GEN-LAST:event_Home2ActionPerformed

    private void Pet2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Pet2ActionPerformed
      JOptionPane.showMessageDialog(this, "Navigating to Pet...");
    }//GEN-LAST:event_Pet2ActionPerformed

    private void Service2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Service2ActionPerformed
       JOptionPane.showMessageDialog(this, "You are already in Service.");
    }//GEN-LAST:event_Service2ActionPerformed

    private void Settings2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Settings2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Settings2ActionPerformed

    private void Acoount3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Acoount3ActionPerformed
        System.out.println("Current user: " + session.username);

        if (session.username == null || session.username.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No user session found. Please log in again.",
                "Session Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        UserProfile profile = new UserProfile();
        profile.setVisible(true);
        profile.setLocationRelativeTo(null);

        this.dispose();
    }//GEN-LAST:event_Acoount3ActionPerformed

    private void ADD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ADD1ActionPerformed

    private void UPDATE2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_UPDATE2ActionPerformed

    private void DELETE3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_DELETE3ActionPerformed

    private void SEARCH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCH1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_SEARCH1ActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void service_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_service_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_service_idActionPerformed

    private void costActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_costActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_costActionPerformed

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_idActionPerformed

    private void complete2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_complete2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_complete2ActionPerformed

    private void cancel3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cancel3ActionPerformed

    private void Petowner3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Petowner3ActionPerformed

    }//GEN-LAST:event_Petowner3ActionPerformed

    private void date_of_serviceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date_of_serviceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_date_of_serviceActionPerformed

    private void Plot2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Plot2ActionPerformed
       JOptionPane.showMessageDialog(this, "Navigating to Plot...");
    Plot plot = new Plot();
    plot.setVisible(true);
    plot.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Plot2ActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Service.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Service().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD1;
    private javax.swing.JButton Acoount3;
    private javax.swing.JButton DELETE3;
    private javax.swing.JButton Home2;
    private javax.swing.JLabel PET3;
    private javax.swing.JButton Pet2;
    private javax.swing.JLabel Petidowner2;
    private javax.swing.JButton Petowner3;
    private javax.swing.JButton Plot2;
    private javax.swing.JButton SEARCH1;
    private javax.swing.JTextField SEARCHBAR1;
    private javax.swing.JButton Service2;
    private javax.swing.JButton Settings2;
    private javax.swing.JButton UPDATE2;
    private javax.swing.JButton cancel3;
    private javax.swing.JButton complete2;
    private javax.swing.JTextField cost;
    private javax.swing.JLabel cost12;
    private javax.swing.JTextField date_of_service;
    private javax.swing.JLabel dateservice;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JLabel name;
    private javax.swing.JTextField pet_id;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JLabel petid5;
    private javax.swing.JTextField service_id;
    private javax.swing.JComboBox<String> service_type;
    private javax.swing.JLabel serviceid;
    // End of variables declaration//GEN-END:variables
}
