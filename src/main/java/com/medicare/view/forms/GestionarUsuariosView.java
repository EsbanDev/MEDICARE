package com.medicare.view.forms;

import com.medicare.controller.MedicoController;
import com.medicare.controller.RecepcionistaController;
import com.medicare.controller.UsuarioController;
import com.medicare.model.Medico;
import com.medicare.model.Recepcionista;
import com.medicare.model.Usuario;

import java.awt.Color;

public class GestionarUsuariosView extends javax.swing.JPanel {

    boolean isEdition = false;
    Usuario userEdition;
    Medico medicEdition;
    Recepcionista recepEdition;

    public GestionarUsuariosView() {
        initComponents();
        InitStyles();
    }

    public GestionarUsuariosView(Usuario user) {
        initComponents();
        isEdition = true;
        userEdition = user;
        InitStyles();
    }

    private void InitStyles() {
        title.putClientProperty("FlatLaf.styleClass", "h1");
        title.setForeground(Color.black);
        usernameTxt.putClientProperty("JTextField.placeholderText", "Ingrese el nombre de usuario.");
        nameTxt.putClientProperty("JTextField.placeholderText", "Ingrese el nombre del usuario.");
        phoneTxt.putClientProperty("JTextField.placeholderText", "Ingrese el teléfono del usuario.");
        espcTxt.putClientProperty("JTextField.placeholderText", "Ingrese la especialidad del médico.");
        
        nameTxt.setEditable(false);
        phoneTxt.setEditable(false);
        espcTxt.setEditable(false);

        if (isEdition) {
            title.setText("Editar Usuario");
            button.setText("Guardar");

            if (userEdition != null) {
                usernameTxt.setText(userEdition.getUsername());
                passTxt.setText(userEdition.getPassword());
                String rolUsuario = userEdition.getRol();
                rolCB.setSelectedItem(rolUsuario);
                
                usernameTxt.setEditable(false);
                passTxt.setEditable(false);
                
                nameTxt.setEditable(true);
                phoneTxt.setEditable(true);
                
                if (rolCB.getSelectedItem().equals("recepcionista")) {
                    RecepcionistaController recepcionistaController = new RecepcionistaController();
                    recepEdition = recepcionistaController.obtenerRecepcionistaPorIdUsuario(userEdition.getIdUsuario());
                    
                    nameTxt.setText(recepEdition.getNombre());
                    phoneTxt.setText(recepEdition.getTelefono());
                } else if (rolCB.getSelectedItem().equals("medico")) {
                    MedicoController medicoController = new MedicoController();
                    medicEdition = medicoController.obtenerMedicoPorIdUsuario(userEdition.getIdUsuario());
                    
                    espcTxt.setEditable(true);
                    nameTxt.setText(medicEdition.getNombre());
                    phoneTxt.setText(medicEdition.getTelefono());
                    espcTxt.setText(medicEdition.getEspecialidad());
                }    
            } 
        } 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        title = new javax.swing.JLabel();
        usernameLbl = new javax.swing.JLabel();
        usernameTxt = new javax.swing.JTextField();
        passLbl = new javax.swing.JLabel();
        apMLbl = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        nameLbl = new javax.swing.JLabel();
        nameTxt = new javax.swing.JTextField();
        button = new javax.swing.JButton();
        phoneLbl = new javax.swing.JLabel();
        phoneTxt = new javax.swing.JTextField();
        espcTxt = new javax.swing.JTextField();
        espcLbl = new javax.swing.JLabel();
        rolCB = new javax.swing.JComboBox<>();
        passTxt = new javax.swing.JPasswordField();

        setBackground(new java.awt.Color(255, 255, 255));

        bg.setBackground(new java.awt.Color(255, 255, 255));

        title.setText("Registrar nuevo Usuario");

        usernameLbl.setText("Username");

        passLbl.setText("Contraseña");

        apMLbl.setText("Rol");

        jSeparator1.setForeground(new java.awt.Color(204, 204, 204));
        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jSeparator1.setPreferredSize(new java.awt.Dimension(200, 10));

        nameLbl.setText("Nombre");

        nameTxt.setToolTipText("");

        button.setBackground(new java.awt.Color(102, 0, 102));
        button.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        button.setForeground(new java.awt.Color(255, 255, 255));
        button.setText("Registrar");
        button.setBorderPainted(false);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        button.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buttonActionPerformed(evt);
            }
        });

        phoneLbl.setText("Teléfono");

        phoneTxt.setToolTipText("");

        espcTxt.setToolTipText("");

        espcLbl.setText("Especialidad");

        rolCB.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "administrador", "recepcionista", "medico" }));
        rolCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rolCBActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(usernameLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(223, 223, 223))
                            .addComponent(usernameTxt)
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(passLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(182, 182, 182))
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(apMLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(180, 180, 180))
                            .addComponent(rolCB, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(passTxt))
                        .addGap(68, 68, 68)
                        .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(70, 70, 70)
                        .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nameTxt)
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(nameLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(220, 220, 220))
                            .addGroup(bgLayout.createSequentialGroup()
                                .addComponent(phoneLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(218, 218, 218))
                            .addComponent(button, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(espcTxt)
                            .addComponent(espcLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(phoneTxt))
                        .addGap(72, 72, 72))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addComponent(title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(553, 553, 553))))
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(bgLayout.createSequentialGroup()
                        .addComponent(usernameLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(usernameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(passLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(passTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(apMLbl, javax.swing.GroupLayout.DEFAULT_SIZE, 17, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(rolCB, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(170, 170, 170))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addComponent(nameLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(nameTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(phoneLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(phoneTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(espcLbl, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(2, 2, 2)
                        .addComponent(espcTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45)
                        .addComponent(button, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(75, 75, 75))
                    .addGroup(bgLayout.createSequentialGroup()
                        .addComponent(jSeparator1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(26, 26, 26))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(bg, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void buttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buttonActionPerformed
        String username = usernameTxt.getText();
        String password = passTxt.getText();
        String rol = (String) rolCB.getSelectedItem();
        String nombre = nameTxt.getText();
        String tel = phoneTxt.getText();
        String espec = espcTxt.getText();
        
        // Validaciones para los campos
        switch (rol) {
            case "administrador" -> {
                if (username.isEmpty() || password.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Debe llenar todos los campos. \n", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                    usernameTxt.requestFocus();
                    return;
                }
            }
            case "recepcionista" -> {
                if (username.isEmpty() || password.isEmpty() || nombre.isEmpty() || tel.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Debe llenar todos los campos. \n", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                    usernameTxt.requestFocus();
                    return;
                }
            }
            case "medico" -> {
                if (username.isEmpty() || password.isEmpty() || nombre.isEmpty() || tel.isEmpty() || espec.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Debe llenar todos los campos. \n", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                    usernameTxt.requestFocus();
                    return;
                }
            }
            default -> {
            }
        }

        try {
            if (!isEdition) {
                UsuarioController usuarioController = new UsuarioController();
                if (usuarioController.crearUsuario(username, password, rol)) {
                    if (rol.equals("recepcionista")) {
                        RecepcionistaController recepcionistaController = new RecepcionistaController();
                        if (recepcionistaController.verificarExistenciaRecepcionista(nombre)) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Ya existe recepcionista con ese nombre", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                            return;
                        } else {
                            Usuario recepcionista = usuarioController.obtenerUsuarioPorUsername(username);
                            recepcionistaController.crearRecepcionista(nombre, tel, recepcionista.getIdUsuario());
                        }              
                    } else if (rol.equals("medico")) {
                        MedicoController medicoController = new MedicoController();
                        if (medicoController.verificarExistenciaMedico(nombre)) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Ya existe médico con ese nombre.", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                            return;
                        } else {
                            Usuario medico = usuarioController.obtenerUsuarioPorUsername(username);
                            medicoController.crearMedico(nombre, espec, tel, medico.getIdUsuario());              
                        }   
                    } 
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Ya existe usuario con ese username.", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                    return;
                }                
            } else {
                if (rol.equals("recepcionista")) {
                    RecepcionistaController recepcionistaController = new RecepcionistaController();
                    if (recepcionistaController.verificarExistenciaEditRecepcionista(nombre)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Ya existe recepcionista con ese nombre", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                        return;
                    } else {
                        recepcionistaController.actualizarRecepcionista(recepEdition.getIdRecepcionista(), nombre, tel, recepEdition.getIdUsuario());
                    }      
                } else if (rol.equals("medico")) {
                    MedicoController medicoController = new MedicoController();
                    if (medicoController.verificarExistenciaEditMedico(nombre)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Ya existe médico con ese nombre.", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
                        return;
                    } else {
                        medicoController.actualizarMedico(medicEdition.getIdMedico(), nombre, espec, tel, medicEdition.getIdUsuario());
                    }
                }
            }

            String successMsg = isEdition ? "modificado" : "registrado";

            javax.swing.JOptionPane.showMessageDialog(this, "Usuario " + successMsg + " exitosamente.\n", "AVISO", javax.swing.JOptionPane.INFORMATION_MESSAGE);

            if (!isEdition) {
                usernameTxt.setText("");
                passTxt.setText("");
                rolCB.setSelectedItem("administrador");
                nameTxt.setText("");
                phoneTxt.setText("");
                espcTxt.setText("");
            }
        } catch (Exception e) {
            String errorMsg = isEdition ? "modificar" : "registrar";
            javax.swing.JOptionPane.showMessageDialog(this, "Ocurrió un error al " + errorMsg + " el usuario. \n", "AVISO", javax.swing.JOptionPane.ERROR_MESSAGE);
            System.out.println(e.getMessage());
        }
    }//GEN-LAST:event_buttonActionPerformed

    private void rolCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rolCBActionPerformed
        // TODO add your handling code here:
        if (!isEdition) {
            if (rolCB.getSelectedItem().equals("administrador")) {
                InitStyles();

                nameTxt.setText("");
                phoneTxt.setText("");
                espcTxt.setText("");
            } else {
                InitStyles();

                nameTxt.setEditable(true);
                phoneTxt.setEditable(true);

                espcTxt.setText("");

                if (rolCB.getSelectedItem().equals("medico")) {
                    espcTxt.setEditable(true);
                }
            }
        } else {
            if (rolCB.getSelectedItem().equals("administrador")) {
                InitStyles();
            } else {
                InitStyles();
            }
        }
         
    }//GEN-LAST:event_rolCBActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel apMLbl;
    private javax.swing.JPanel bg;
    private javax.swing.JButton button;
    private javax.swing.JLabel espcLbl;
    private javax.swing.JTextField espcTxt;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel nameLbl;
    private javax.swing.JTextField nameTxt;
    private javax.swing.JLabel passLbl;
    private javax.swing.JPasswordField passTxt;
    private javax.swing.JLabel phoneLbl;
    private javax.swing.JTextField phoneTxt;
    private javax.swing.JComboBox<String> rolCB;
    private javax.swing.JLabel title;
    private javax.swing.JLabel usernameLbl;
    private javax.swing.JTextField usernameTxt;
    // End of variables declaration//GEN-END:variables
}