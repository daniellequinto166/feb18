
package userdashboard;

import config.config;
import config.session;
import javax.swing.JOptionPane;  
import userdashboard.PetOwner;
import userdashboard.Service;
import userdashboard.Plot;
import userdashboard.UserProfile;




public class Pet extends javax.swing.JFrame {

    private void clearFields() {
    pet_id.setText("");
    name.setText("");
    species.setText("");
    breed.setText("");
    date_of_death.setText("");
    pet_owner_id.setText("");
    
    
}
 private void setFieldsEditable(boolean editable) {
   name.setEditable(editable);
    species.setEditable(editable);
    breed.setEditable(editable);
    date_of_death.setEditable(editable);

    // IDs are never editable
    pet_id.setEditable(false);
    pet_owner_id.setEditable(false);
}


    public Pet() {
         
        initComponents();
    pet_id.setEditable(false);        // Auto-generated
    pet_owner_id.setEditable(false);  // Auto-filled from PetOwner selection

    // Main fields editable for new Pet
    name.setEditable(true);
    species.setEditable(true);
    breed.setEditable(true);
    date_of_death.setEditable(true);

    complete1.setEnabled(false);
    
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        Home1 = new javax.swing.JButton();
        Pet1 = new javax.swing.JButton();
        Service1 = new javax.swing.JButton();
        Plot1 = new javax.swing.JButton();
        Settings1 = new javax.swing.JButton();
        Acoount2 = new javax.swing.JButton();
        Petowner2 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        PET3 = new javax.swing.JLabel();
        UPDATE1 = new javax.swing.JButton();
        DELETE2 = new javax.swing.JButton();
        SEARCHBAR1 = new javax.swing.JTextField();
        SEARCH1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        petid = new javax.swing.JLabel();
        pet_owner_id = new javax.swing.JTextField();
        pet_id = new javax.swing.JTextField();
        name1 = new javax.swing.JLabel();
        name = new javax.swing.JTextField();
        species12 = new javax.swing.JLabel();
        species = new javax.swing.JTextField();
        Petidowner = new javax.swing.JLabel();
        breed1 = new javax.swing.JLabel();
        breed = new javax.swing.JTextField();
        dateofdeath2 = new javax.swing.JLabel();
        date_of_death = new javax.swing.JTextField();
        complete1 = new javax.swing.JButton();
        cancel2 = new javax.swing.JButton();
        ADD1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(102, 51, 0));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/small logo.png"))); // NOI18N
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 60, 90));

        Home1.setBackground(new java.awt.Color(102, 51, 0));
        Home1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Home1.setForeground(new java.awt.Color(255, 255, 255));
        Home1.setText("HOME");
        Home1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Home1ActionPerformed(evt);
            }
        });
        jPanel2.add(Home1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 210, 50));

        Pet1.setBackground(new java.awt.Color(102, 51, 0));
        Pet1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Pet1.setForeground(new java.awt.Color(255, 255, 255));
        Pet1.setText("PET");
        Pet1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Pet1ActionPerformed(evt);
            }
        });
        jPanel2.add(Pet1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 370, 210, 50));

        Service1.setBackground(new java.awt.Color(102, 51, 0));
        Service1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Service1.setForeground(new java.awt.Color(255, 255, 255));
        Service1.setText("SERVICE");
        Service1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Service1ActionPerformed(evt);
            }
        });
        jPanel2.add(Service1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 210, 50));

        Plot1.setBackground(new java.awt.Color(102, 51, 0));
        Plot1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Plot1.setForeground(new java.awt.Color(255, 255, 255));
        Plot1.setText("PLOT");
        Plot1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Plot1ActionPerformed(evt);
            }
        });
        jPanel2.add(Plot1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 510, 210, 50));

        Settings1.setBackground(new java.awt.Color(102, 51, 0));
        Settings1.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Settings1.setForeground(new java.awt.Color(255, 255, 255));
        Settings1.setText("SETTINGS");
        Settings1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Settings1ActionPerformed(evt);
            }
        });
        jPanel2.add(Settings1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 580, 210, 50));

        Acoount2.setBackground(new java.awt.Color(102, 51, 0));
        Acoount2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Acoount2.setForeground(new java.awt.Color(255, 255, 255));
        Acoount2.setText("ACCOUNT");
        Acoount2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Acoount2ActionPerformed(evt);
            }
        });
        jPanel2.add(Acoount2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 210, 50));

        Petowner2.setBackground(new java.awt.Color(102, 51, 0));
        Petowner2.setFont(new java.awt.Font("Trebuchet MS", 1, 24)); // NOI18N
        Petowner2.setForeground(new java.awt.Color(255, 255, 255));
        Petowner2.setText("PET OWNER");
        Petowner2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Petowner2ActionPerformed(evt);
            }
        });
        jPanel2.add(Petowner2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 210, 50));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 250, 750));

        jPanel4.setBackground(new java.awt.Color(102, 51, 0));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        PET3.setBackground(new java.awt.Color(102, 51, 0));
        PET3.setFont(new java.awt.Font("Trebuchet MS", 1, 48)); // NOI18N
        PET3.setForeground(new java.awt.Color(255, 255, 255));
        PET3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PET3.setText(" PET");
        jPanel4.add(PET3, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 50, 210, 40));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1100, 170));

        UPDATE1.setBackground(new java.awt.Color(102, 51, 0));
        UPDATE1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        UPDATE1.setForeground(new java.awt.Color(255, 255, 255));
        UPDATE1.setText("UPDATE");
        UPDATE1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UPDATE1ActionPerformed(evt);
            }
        });
        jPanel1.add(UPDATE1, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 180, 130, 40));

        DELETE2.setBackground(new java.awt.Color(102, 51, 0));
        DELETE2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        DELETE2.setForeground(new java.awt.Color(255, 255, 255));
        DELETE2.setText("DELETE");
        DELETE2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DELETE2ActionPerformed(evt);
            }
        });
        jPanel1.add(DELETE2, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 180, 120, 40));

        SEARCHBAR1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                SEARCHBAR1ActionPerformed(evt);
            }
        });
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

        petid.setBackground(new java.awt.Color(102, 51, 0));
        petid.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        petid.setForeground(new java.awt.Color(255, 255, 255));
        petid.setText("Pet ID :");
        jPanel3.add(petid, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 60, -1, 40));

        pet_owner_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_owner_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_owner_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 360, 270, 40));

        pet_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pet_idActionPerformed(evt);
            }
        });
        jPanel3.add(pet_id, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 60, 270, 40));

        name1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        name1.setForeground(new java.awt.Color(255, 255, 255));
        name1.setText("Name :");
        jPanel3.add(name1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 120, 60, 40));

        name.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nameActionPerformed(evt);
            }
        });
        jPanel3.add(name, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, 270, 40));

        species12.setBackground(new java.awt.Color(102, 51, 0));
        species12.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        species12.setForeground(new java.awt.Color(255, 255, 255));
        species12.setText("Species :");
        jPanel3.add(species12, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 180, 80, 40));

        species.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                speciesActionPerformed(evt);
            }
        });
        jPanel3.add(species, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 180, 270, 40));

        Petidowner.setBackground(new java.awt.Color(102, 51, 0));
        Petidowner.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        Petidowner.setForeground(new java.awt.Color(255, 255, 255));
        Petidowner.setText("Pet Owner ID :");
        jPanel3.add(Petidowner, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 360, 130, 40));

        breed1.setBackground(new java.awt.Color(102, 51, 0));
        breed1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        breed1.setForeground(new java.awt.Color(255, 255, 255));
        breed1.setText("Breed :");
        jPanel3.add(breed1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 240, -1, 40));

        breed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                breedActionPerformed(evt);
            }
        });
        jPanel3.add(breed, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 240, 270, 40));

        dateofdeath2.setBackground(new java.awt.Color(102, 51, 0));
        dateofdeath2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        dateofdeath2.setForeground(new java.awt.Color(255, 255, 255));
        dateofdeath2.setText("Date of death :");
        jPanel3.add(dateofdeath2, new org.netbeans.lib.awtextra.AbsoluteConstraints(196, 300, 130, 40));

        date_of_death.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                date_of_deathActionPerformed(evt);
            }
        });
        jPanel3.add(date_of_death, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 300, 270, 40));

        complete1.setBackground(new java.awt.Color(102, 51, 0));
        complete1.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        complete1.setForeground(new java.awt.Color(255, 255, 255));
        complete1.setText("Complete");
        complete1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                complete1ActionPerformed(evt);
            }
        });
        jPanel3.add(complete1, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 440, 160, 40));

        cancel2.setBackground(new java.awt.Color(102, 51, 0));
        cancel2.setFont(new java.awt.Font("Trebuchet MS", 1, 18)); // NOI18N
        cancel2.setForeground(new java.awt.Color(255, 255, 255));
        cancel2.setText("Cancel");
        cancel2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cancel2ActionPerformed(evt);
            }
        });
        jPanel3.add(cancel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 440, 160, 40));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 230, 830, 510));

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

    private void Home1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Home1ActionPerformed
    Home h = new Home();
    h.setVisible(true);
    h.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Home1ActionPerformed

    private void Pet1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Pet1ActionPerformed
        Pet pet = new Pet(); // This is the current class, so just refresh if needed
    pet.setVisible(true);
    pet.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Pet1ActionPerformed

    private void Service1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Service1ActionPerformed
       Service service = new Service(); // Replace with your Service class
    service.setVisible(true);
    service.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Service1ActionPerformed

    private void Settings1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Settings1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_Settings1ActionPerformed

    private void Acoount2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Acoount2ActionPerformed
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

    }//GEN-LAST:event_Acoount2ActionPerformed

    private void complete1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_complete1ActionPerformed
  String nameText = name.getText();
    String speciesText = species.getText();
    String breedText = breed.getText();
    String dateOfDeath = date_of_death.getText();
    String ownerId = pet_owner_id.getText();

    // ✅ Check required fields
    if(nameText.isEmpty() || speciesText.isEmpty() || breedText.isEmpty() || ownerId.isEmpty()){
        JOptionPane.showMessageDialog(this, "Please fill all required fields!");
        return;
    }

    try {
        java.sql.Connection conn = config.getConnection();

        // INSERT NEW PET
        String sql = "INSERT INTO pet (name, species, breed, date_of_death, pet_owner_id) VALUES (?,?,?,?,?)";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);

        pst.setString(1, nameText);
        pst.setString(2, speciesText);
        pst.setString(3, breedText);
        pst.setString(4, dateOfDeath);
        pst.setInt(5, Integer.parseInt(ownerId));

        pst.executeUpdate();

        // GET AUTO-GENERATED PET ID
        java.sql.ResultSet rs = pst.getGeneratedKeys();
        if(rs.next()) {
            pet_id.setText(String.valueOf(rs.getInt(1))); // auto-fill Pet ID
        }

        rs.close();
        pst.close();
        conn.close();

        JOptionPane.showMessageDialog(this, "Pet added successfully!");
        clearFields(); // Optional: clear after add

    } catch(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error adding pet.");
    }
    
    }//GEN-LAST:event_complete1ActionPerformed

    
    
    private void UPDATE1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UPDATE1ActionPerformed
       if(pet_id.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please search a pet first.");
        return;
    }

    setFieldsEditable(true); // allow editing name, species, breed, date_of_death only

    int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to update this pet?", "Confirm Update", JOptionPane.YES_NO_OPTION);

    if(confirm == JOptionPane.YES_OPTION) {
        try {
            java.sql.Connection conn = config.getConnection();
            String sql = "UPDATE pet SET name=?, species=?, breed=?, date_of_death=? WHERE pet_id=?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);

            // ONLY editable fields are updated
            pst.setString(1, name.getText());
            pst.setString(2, species.getText());
            pst.setString(3, breed.getText());
            pst.setString(4, date_of_death.getText());
            pst.setInt(5, Integer.parseInt(pet_id.getText())); // Pet ID comes from auto-filled textfield

            int rows = pst.executeUpdate();
            if(rows > 0) {
                JOptionPane.showMessageDialog(this, "Pet updated successfully!");
                setFieldsEditable(false); // lock fields again
            } else {
                JOptionPane.showMessageDialog(this, "Update failed.");
            }

            pst.close();
            conn.close();

        } catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error updating pet.");
        }
    }
    
    }//GEN-LAST:event_UPDATE1ActionPerformed

    private void DELETE2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DELETE2ActionPerformed
          if (pet_id.getText().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please select a pet to delete.");
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this,
        "Are you sure you want to delete this Pet?", "Confirm Delete",
        JOptionPane.YES_NO_OPTION);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            java.sql.Connection conn = config.getConnection();
            String sql = "DELETE FROM Pet WHERE pet_id=?";
            java.sql.PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, Integer.parseInt(pet_id.getText()));

            int rows = pst.executeUpdate();
            if(rows > 0) JOptionPane.showMessageDialog(this, "Pet deleted successfully!");
            else JOptionPane.showMessageDialog(this, "Pet not found.");

            pst.close();
            conn.close();
            clearFields();

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error deleting pet.");
        }
    }
    
    }//GEN-LAST:event_DELETE2ActionPerformed

    private void SEARCH1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCH1ActionPerformed
        String searchId = SEARCHBAR1.getText();
    if(searchId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter Pet ID to search.");
        return;
    }

    try {
        java.sql.Connection conn = config.getConnection();
        String sql = "SELECT * FROM pet WHERE pet_id=?";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, Integer.parseInt(searchId));
        java.sql.ResultSet rs = pst.executeQuery();

        if(rs.next()) {
            pet_id.setText(rs.getString("pet_id"));
            name.setText(rs.getString("name"));
            species.setText(rs.getString("species"));
            breed.setText(rs.getString("breed"));
            date_of_death.setText(rs.getString("date_of_death"));
            pet_owner_id.setText(rs.getString("pet_owner_id"));
        } else {
            JOptionPane.showMessageDialog(this, "Pet not found.");
        }

        rs.close();
        pst.close();
        conn.close();

    } catch(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error searching pet.");
    }
    
    }//GEN-LAST:event_SEARCH1ActionPerformed

    private void pet_owner_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_owner_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_owner_idActionPerformed

    private void pet_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pet_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pet_idActionPerformed

    private void nameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nameActionPerformed

    private void speciesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_speciesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_speciesActionPerformed

    private void breedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_breedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_breedActionPerformed

    private void date_of_deathActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_date_of_deathActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_date_of_deathActionPerformed

    private void ADD1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ADD1ActionPerformed
      String ownerId = pet_owner_id.getText();

    if(name.getText().isEmpty() || species.getText().isEmpty() || breed.getText().isEmpty() || ownerId.isEmpty()){
        JOptionPane.showMessageDialog(this, "Please fill all required fields!");
        return;
    }

    try {
        java.sql.Connection conn = config.getConnection();

        // INSERT NEW PET
        String sql = "INSERT INTO pet (name, species, breed, date_of_death, pet_owner_id) VALUES (?,?,?,?,?)";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);

        // Use text fields directly like your PetOwner example
        pst.setString(1, name.getText());
        pst.setString(2, species.getText());
        pst.setString(3, breed.getText());
        pst.setString(4, date_of_death.getText());
        pst.setInt(5, Integer.parseInt(ownerId));

        pst.executeUpdate();

        // GET AUTO-GENERATED PET ID
        java.sql.ResultSet rs = pst.getGeneratedKeys();
        if(rs.next()) {
            pet_id.setText(String.valueOf(rs.getInt(1)));  // auto-fill Pet ID
        }

        rs.close();
        pst.close();
        conn.close();

        JOptionPane.showMessageDialog(this, "Pet added successfully!");

        clearFields();      // Optional: clear all except IDs if you want
        name.requestFocus(); // Optional: focus on name field

    } catch(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error adding pet.");
    }
    
    }//GEN-LAST:event_ADD1ActionPerformed

    private void cancel2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cancel2ActionPerformed
      clearFields();
    complete1.setEnabled(false);
    }//GEN-LAST:event_cancel2ActionPerformed

    private void Petowner2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Petowner2ActionPerformed
 PetOwner petOwner = new PetOwner(); // Replace with your PetOwner class
    petOwner.setVisible(true);
    petOwner.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Petowner2ActionPerformed

    private void Plot1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Plot1ActionPerformed
       Plot plot = new Plot(); // Replace with your Plot class
    plot.setVisible(true);
    plot.setLocationRelativeTo(null);
    this.dispose();
    }//GEN-LAST:event_Plot1ActionPerformed

    private void SEARCHBAR1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SEARCHBAR1ActionPerformed
        String searchId = SEARCHBAR1.getText();

    if(searchId.isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please enter Pet ID to search.");
        return;
    }

    try {
        java.sql.Connection conn = config.getConnection();
        String sql = "SELECT * FROM pet WHERE pet_id=?";
        java.sql.PreparedStatement pst = conn.prepareStatement(sql);
        pst.setInt(1, Integer.parseInt(searchId));

        java.sql.ResultSet rs = pst.executeQuery();

        if(rs.next()) {
            pet_id.setText(rs.getString("pet_id"));
            name.setText(rs.getString("name"));
            species.setText(rs.getString("species"));
            breed.setText(rs.getString("breed"));
            date_of_death.setText(rs.getString("date_of_death"));
            pet_owner_id.setText(rs.getString("pet_owner_id"));

            setFieldsEditable(false); // LOCK after search

        } else {
            JOptionPane.showMessageDialog(this, "Pet not found.");
            clearFields();
        }

        rs.close();
        pst.close();
        conn.close();

    } catch(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(this, "Error searching pet.");
    }
    }//GEN-LAST:event_SEARCHBAR1ActionPerformed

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
            java.util.logging.Logger.getLogger(Pet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Pet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Pet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Pet.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Pet().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton ADD1;
    private javax.swing.JButton Acoount2;
    private javax.swing.JButton DELETE2;
    private javax.swing.JButton Home1;
    private javax.swing.JLabel PET3;
    private javax.swing.JButton Pet1;
    private javax.swing.JLabel Petidowner;
    private javax.swing.JButton Petowner2;
    private javax.swing.JButton Plot1;
    private javax.swing.JButton SEARCH1;
    private javax.swing.JTextField SEARCHBAR1;
    private javax.swing.JButton Service1;
    private javax.swing.JButton Settings1;
    private javax.swing.JButton UPDATE1;
    private javax.swing.JTextField breed;
    private javax.swing.JLabel breed1;
    private javax.swing.JButton cancel2;
    private javax.swing.JButton complete1;
    private javax.swing.JTextField date_of_death;
    private javax.swing.JLabel dateofdeath2;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField name;
    private javax.swing.JLabel name1;
    private javax.swing.JTextField pet_id;
    private javax.swing.JTextField pet_owner_id;
    private javax.swing.JLabel petid;
    private javax.swing.JTextField species;
    private javax.swing.JLabel species12;
    // End of variables declaration//GEN-END:variables
}
