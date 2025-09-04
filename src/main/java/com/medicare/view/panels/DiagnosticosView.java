package com.medicare.view.panels;

import com.medicare.controller.CitaController;
import com.medicare.controller.DiagnosticoController;
import com.medicare.controller.PacienteController;
import com.medicare.model.Cita;
import com.medicare.model.Diagnostico;
import com.medicare.model.Paciente;

import java.awt.Color;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.table.DefaultTableModel;

public class DiagnosticosView extends javax.swing.JPanel {
    int idMedico;

    public DiagnosticosView(int idMedico) {
        this.idMedico = idMedico;
        
        initComponents();
        InitStyles();
        LoadPacients();
    }

    private void InitStyles() {
        title.putClientProperty("FlatLaf.styleClass", "h1");
        title.setForeground(Color.black);
    }
    
    private void LoadPacients() {
        CitaController citaController = new CitaController();
        // Obtener las citas asociadas al médico
        List<Cita> citas = citaController.obtenerCitasPorMedico(idMedico);

        // Usar un Set para almacenar los idPaciente sin duplicados
        Set<Integer> idPacientes = new HashSet<>();

        // Recorrer las citas y agregar los idPaciente al Set
        for (Cita cita : citas) {
            idPacientes.add(cita.getIdPaciente());
        }
        
        PacienteController pacienteController = new PacienteController();
        for (Integer idPaciente : idPacientes) {
            Paciente paciente = pacienteController.obtenerPacientePorId(idPaciente); 
            if (paciente != null) {
                pacientCB.addItem(paciente.getNombre());
            }
        } 
    }

    private void LoadDiagnosticos(int idPaciente) {
        try {
            CitaController citaController = new CitaController();
            // Obtener las citas asociadas al paciente
            List<Cita> citas = citaController.obtenerCitasPorPaciente(idPaciente);

            // Limpiar el modelo de la tabla antes de llenarlo
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            // Recorrer las citas y agregar sus diagnósticos a la tabla
            DiagnosticoController diagnosticoController = new DiagnosticoController();
            for (Cita cita : citas) {
                Diagnostico diagnostico = diagnosticoController.obtenerDiagnosticoPorCita(cita.getIdCita());
                model.addRow(new Object[]{
                    diagnostico.getIdDiagnostico(),
                    diagnostico.getIdCita(),
                    diagnostico.getDescripcion(),
                    diagnostico.getReceta()
                });   
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bg = new javax.swing.JPanel();
        title = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        pacientCB = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(255, 255, 255));

        bg.setBackground(new java.awt.Color(255, 255, 255));

        title.setText("Diagnósticos/Pacientes");

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "ID Cita", "Descrip.", "Receta"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, true, true, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                jTable1MousePressed(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        pacientCB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                pacientCBActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout bgLayout = new javax.swing.GroupLayout(bg);
        bg.setLayout(bgLayout);
        bgLayout.setHorizontalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(title)
                    .addComponent(pacientCB, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 695, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(43, Short.MAX_VALUE))
        );
        bgLayout.setVerticalGroup(
            bgLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(bgLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(title, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pacientCB, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 272, Short.MAX_VALUE)
                .addGap(69, 69, 69))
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

    private void jTable1MousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MousePressed

    }//GEN-LAST:event_jTable1MousePressed

    private void pacientCBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pacientCBActionPerformed
        // TODO add your handling code here:
        String nombre = (String) pacientCB.getSelectedItem();
        
        PacienteController pacienteController = new PacienteController();
        int idPaciente = pacienteController.obtenerPaciente(nombre).getFirst().getIdPaciente();
        
        LoadDiagnosticos(idPaciente);
    }//GEN-LAST:event_pacientCBActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bg;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> pacientCB;
    private javax.swing.JLabel title;
    // End of variables declaration//GEN-END:variables
}