package vista;

import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import modelo.ClsAgendamiento;

public class FrmAgendamiento extends javax.swing.JFrame {

    ClsAgendamiento objA = new ClsAgendamiento();

    public FrmAgendamiento() {
        initComponents();
        this.setLocationRelativeTo(null);
        limpiar();
        this.setLocationRelativeTo(null); 
         this.setResizable(false);
    }



public void buscarAprendiz() {
    try {
        objA.getObjCon().conectar();
        String sql = "SELECT nomApre FROM aprendiz WHERE docApre = '" + txtDocApre.getText() + "'";
        objA.getObjCon().sql = objA.getObjCon().con.prepareStatement(sql);
        java.sql.ResultSet rs = objA.getObjCon().sql.executeQuery();
        
        if (rs.next()) {
            txtNomApreBus.setText(rs.getString("nomApre"));
        } else {
            JOptionPane.showMessageDialog(null, "Aprendiz no registrado");
            txtNomApreBus.setText("");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al buscar aprendiz: " + e.getMessage());
    }
}

public void buscarProfesional() {
    try {
        objA.getObjCon().conectar();
        String sql = "SELECT nomProf FROM profesional WHERE docprof = '" + txtDocProf.getText() + "'";
        objA.getObjCon().sql = objA.getObjCon().con.prepareStatement(sql);
        java.sql.ResultSet rs = objA.getObjCon().sql.executeQuery();
        
        if (rs.next()) {
            txtNomProfBus.setText(rs.getString("nomProf"));
        } else {
            JOptionPane.showMessageDialog(null, "Profesional no registrado");
            txtNomProfBus.setText("");
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error al buscar profesional: " + e.getMessage());
    }
}



    public void limpiar() {
        txtCodAgen.setText("");
        txtDocApre.setText("");
        txtDocProf.setText("");
        txtFecha.setDate(null);
        txtHoraAgen.setText("");
        txaMotAgen.setText("");
        txtNomApreBus.setText("");
        txtNomProfBus.setText("");

        bloquear(false);
        
        btnNuevo.setEnabled(true);
        btnGuardar.setEnabled(false);
        btnActualizar1.setEnabled(false);
        btnElimina1.setEnabled(false); 
        btnActualizar1.setText("Actualizar");
    }

    public void bloquear(boolean estado) {
        txtCodAgen.setEnabled(false); 
        txtDocApre.setEnabled(estado);
        txtDocProf.setEnabled(estado);
        txtFecha.setEnabled(estado);
        txtHoraAgen.setEnabled(estado);
        txaMotAgen.setEnabled(estado);
        btnBuscarApre.setEnabled(estado);
        btnBuscarProf.setEnabled(estado);
    }

    public void capturarDatos() {
        objA.setCodAg(txtCodAgen.getText());
        objA.setDocApre(txtDocApre.getText());
        objA.setDocprof(txtDocProf.getText());
        objA.setHoraAg(txtHoraAgen.getText());
        objA.setMotagenAg(txaMotAgen.getText());
        
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        if (txtFecha.getDate() != null) {
            objA.setFechaAg(sdf.format(txtFecha.getDate()));
        }
    }

public void regresar() {
    Frmindex objIndex = new Frmindex(); 
    objIndex.setVisible(true);          
    this.dispose();  
}

    public void guardar() {
        if (txtDocApre.getText().isEmpty() || txtDocProf.getText().isEmpty() || txtFecha.getDate() == null) {
            JOptionPane.showMessageDialog(null, "Por favor complete los campos obligatorios");
            return;
        }
        capturarDatos();
        objA.guardar();
        limpiar();
    }
public void consecutivo() {
    objA.consecutivo();
    try {
        if (objA.datosConsecutivo.next()) {
            txtCodAgen.setText(objA.datosConsecutivo.getString("proximo"));
        }
    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "No se pudo generar el código: " + e.getMessage());
    }


}
    public void buscar() {
        String cod = JOptionPane.showInputDialog("Ingrese el código del agendamiento:");
        if (cod != null && !cod.trim().isEmpty()) {
            objA.setCodAg(cod);
            objA.buscar();
            try {
                if (objA.getDatos().next()) {
                    txtCodAgen.setText(objA.getDatos().getString("codAg"));
                    txtDocApre.setText(objA.getDatos().getString("docApre"));
                    txtDocProf.setText(objA.getDatos().getString("docprof"));
                    txtFecha.setDate(objA.getDatos().getDate("fechaAg"));
                    txtHoraAgen.setText(objA.getDatos().getString("horaAg"));
                    txaMotAgen.setText(objA.getDatos().getString("motagenAg"));

                    bloquear(false); 
                    btnNuevo.setEnabled(true);
                    btnGuardar.setEnabled(false);
                    btnActualizar1.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(null, "No se encontró el registro");
                    limpiar();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al buscar: " + e.getMessage());
            }
        }
    }

    public void gestionarActualizacion() {
        if (btnActualizar1.getText().equals("Actualizar")) {
            bloquear(true);
            btnActualizar1.setText("Guardar Cambios");
        } else {
            capturarDatos();
            objA.actualizar();
            limpiar();
        }
    }

    public void actualizar() {
        gestionarActualizacion();
    }



    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtCodAgen = new javax.swing.JTextField();
        txtDocProf = new javax.swing.JTextField();
        btnRegresar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        ll = new javax.swing.JButton();
        btnModificar1 = new javax.swing.JButton();
        btnActualizar1 = new javax.swing.JButton();
        btnElimina1 = new javax.swing.JButton();
        txtHoraAgen = new javax.swing.JTextField();
        txtDocApre = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txaMotAgen = new javax.swing.JTextArea();
        btnBuscarApre = new javax.swing.JButton();
        btnBuscarProf = new javax.swing.JButton();
        txtNomApreBus = new javax.swing.JTextField();
        txtNomProfBus = new javax.swing.JTextField();
        txtFecha = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("codigo");

        jLabel2.setText("Documento Aprendiz");

        jLabel3.setText("Documento Profesional");

        jLabel4.setText("Fecha ");

        jLabel5.setText("Hora de Cita");

        jLabel6.setText("Motivo");

        jLabel7.setFont(new java.awt.Font("Tahoma", 3, 18)); // NOI18N
        jLabel7.setText("Agendamiento");

        txtCodAgen.setEditable(false);

        btnRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/deshacer.png"))); // NOI18N
        btnRegresar.setText("Regresar");
        btnRegresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarActionPerformed(evt);
            }
        });

        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/nuevo-producto.png"))); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/disco.png"))); // NOI18N
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        ll.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/busqueda (1).png"))); // NOI18N
        ll.setText("Buscar");
        ll.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                llActionPerformed(evt);
            }
        });

        btnModificar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/boligrafo-cuadrado.png"))); // NOI18N
        btnModificar1.setText("Modificar");
        btnModificar1.setEnabled(false);

        btnActualizar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/actualizar.png"))); // NOI18N
        btnActualizar1.setText("Actualizar");
        btnActualizar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizar1ActionPerformed(evt);
            }
        });

        btnElimina1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imprimir (1).png"))); // NOI18N
        btnElimina1.setText("Imprimir");
        btnElimina1.setEnabled(false);

        txaMotAgen.setColumns(20);
        txaMotAgen.setRows(5);
        jScrollPane1.setViewportView(txaMotAgen);

        btnBuscarApre.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/busqueda (1).png"))); // NOI18N
        btnBuscarApre.setText("Buscar");
        btnBuscarApre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarApreActionPerformed(evt);
            }
        });

        btnBuscarProf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/busqueda (1).png"))); // NOI18N
        btnBuscarProf.setText("Buscar");
        btnBuscarProf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarProfActionPerformed(evt);
            }
        });

        txtNomApreBus.setEditable(false);
        txtNomApreBus.setEnabled(false);

        txtNomProfBus.setEditable(false);
        txtNomProfBus.setEnabled(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(373, 373, 373)
                        .addComponent(btnActualizar1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnModificar1)
                        .addGap(18, 18, 18)
                        .addComponent(btnElimina1)
                        .addGap(18, 18, 18)
                        .addComponent(btnRegresar))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3))
                        .addGap(47, 47, 47)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 652, Short.MAX_VALUE)
                                .addGap(88, 88, 88))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtCodAgen, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(txtDocProf, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                                            .addComponent(txtHoraAgen, javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtDocApre, javax.swing.GroupLayout.Alignment.LEADING))
                                        .addGap(37, 37, 37)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnBuscarProf)
                                                .addGap(18, 18, 18)
                                                .addComponent(txtNomProfBus, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(btnBuscarApre)
                                                .addGap(18, 18, 18)
                                                .addComponent(txtNomApreBus, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 138, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnNuevo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(ll)
                .addGap(18, 18, 18)
                .addComponent(btnGuardar)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(286, 286, 286))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodAgen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtDocApre, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnBuscarApre)
                        .addComponent(txtNomApreBus, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel4)
                        .addGap(0, 9, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(11, 11, 11)
                                .addComponent(txtDocProf))
                            .addComponent(btnBuscarProf, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addComponent(txtNomProfBus))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 10, Short.MAX_VALUE)
                        .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtHoraAgen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel6))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(ll)
                    .addComponent(btnGuardar)
                    .addComponent(btnActualizar1)
                    .addComponent(btnModificar1)
                    .addComponent(btnElimina1)
                    .addComponent(btnRegresar))
                .addContainerGap(432, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
limpiar();
        bloquear(true);
        btnNuevo.setEnabled(false);
        btnGuardar.setEnabled(true); 
consecutivo();     // TODO add your handling code here:
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void llActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_llActionPerformed
this.gestionarActualizacion();      // TODO add your handling code here:
    }//GEN-LAST:event_llActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
this.guardar();     // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnActualizar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizar1ActionPerformed
this.actualizar();      // TODO add your handling code here:
    }//GEN-LAST:event_btnActualizar1ActionPerformed

    private void btnBuscarApreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarApreActionPerformed
this.buscarAprendiz();      // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarApreActionPerformed

    private void btnBuscarProfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarProfActionPerformed
 this.buscarProfesional();       // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarProfActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
this.regresar();        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegresarActionPerformed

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
            java.util.logging.Logger.getLogger(FrmAgendamiento.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmAgendamiento.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmAgendamiento.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmAgendamiento.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmAgendamiento().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar1;
    private javax.swing.JButton btnBuscarApre;
    private javax.swing.JButton btnBuscarProf;
    private javax.swing.JButton btnElimina1;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnModificar1;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JButton ll;
    private javax.swing.JTextArea txaMotAgen;
    private javax.swing.JTextField txtCodAgen;
    private javax.swing.JTextField txtDocApre;
    private javax.swing.JTextField txtDocProf;
    private com.toedter.calendar.JDateChooser txtFecha;
    private javax.swing.JTextField txtHoraAgen;
    private javax.swing.JTextField txtNomApreBus;
    private javax.swing.JTextField txtNomProfBus;
    // End of variables declaration//GEN-END:variables
}
