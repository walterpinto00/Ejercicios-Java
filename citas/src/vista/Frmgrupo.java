/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;
import modelo.ClsGrupo;

public class Frmgrupo extends javax.swing.JFrame {

    ClsGrupo objG = new ClsGrupo();

    public Frmgrupo() {
        initComponents();
        this.setLocationRelativeTo(null);
        limpiar();
        this.setLocationRelativeTo(null); 
        this.setResizable(false);
    }

    public void limpiar() {
        txtCodGrupo.setText("");
        txtNomGrupo.setText("");
        txtFechainiGrupo.setDate(null);
        txtFechafinGrupo.setDate(null);
        txtAmbGrupo.setText("");
        txtInslidGrupo.setText("");
        cboJornGrupo.setSelectedIndex(0);

        bloquear(false);
        
        btnNuevo1.setEnabled(true);
        btnBuscar2.setEnabled(true);
        btnGuardar1.setEnabled(false);
        btnActualizar1.setEnabled(false);
        btnElimina1.setEnabled(false);
        btnActualizar1.setText("Actualizar");
        btnElimina1.setEnabled(false);
    }

    public void bloquear(boolean estado) {
        txtCodGrupo.setEnabled(estado);
        txtNomGrupo.setEnabled(estado);
        txtFechainiGrupo.setEnabled(estado);
        txtFechafinGrupo.setEnabled(estado);
        txtAmbGrupo.setEnabled(estado);
        txtInslidGrupo.setEnabled(estado);
        cboJornGrupo.setEnabled(estado);
    }

    public void capturarDatos() {
        objG.setCodGrupo(txtCodGrupo.getText());
        objG.setNomGrupo(txtNomGrupo.getText());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        
        if(txtFechainiGrupo.getDate() != null) {
            objG.setFechainiGrupo(sdf.format(txtFechainiGrupo.getDate()));
        }
        if(txtFechafinGrupo.getDate() != null) {
            objG.setFechafinGrupo(sdf.format(txtFechafinGrupo.getDate()));
        }
        
        objG.setAmbGrupo(txtAmbGrupo.getText());
        objG.setInslidGrupo(txtInslidGrupo.getText());
        objG.setJornGrupo(cboJornGrupo.getSelectedItem().toString());
    }

    public void guardar() {
        if (txtCodGrupo.getText().isEmpty() || txtNomGrupo.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Faltan datos obligatorios");
            return;
        }
        capturarDatos();
        objG.guardar();
        limpiar();
    }

    public void buscar() {
        String cod = JOptionPane.showInputDialog("Ingrese el código del grupo:");
        if (cod != null && !cod.trim().isEmpty()) {
            objG.setCodGrupo(cod);
            objG.buscar();
            try {
                if (objG.getDatosGrupo().next()) {
                    txtCodGrupo.setText(objG.getDatosGrupo().getString("codgrupo"));
                    txtNomGrupo.setText(objG.getDatosGrupo().getString("nomgrupo"));
                    
                    txtFechainiGrupo.setDate(objG.getDatosGrupo().getDate("fehainigrupo"));
                    txtFechafinGrupo.setDate(objG.getDatosGrupo().getDate("fechafingrupo"));
                    
                    txtAmbGrupo.setText(objG.getDatosGrupo().getString("ambgrupo"));
                    txtInslidGrupo.setText(objG.getDatosGrupo().getString("inslidgrupo"));
                    cboJornGrupo.setSelectedItem(objG.getDatosGrupo().getString("jorngrupo"));

                    bloquear(false);
                    btnNuevo1.setEnabled(true);
                    btnGuardar1.setEnabled(false);
                    btnActualizar1.setEnabled(true);
                    btnElimina1.setEnabled(true);
                    btnElimina1.setEnabled(false);
                } else {
                    JOptionPane.showMessageDialog(null, "No se encontró el registro");
                    limpiar();
                }
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al mostrar datos: " + e.getMessage());
            }
        }
    }

    public void gestionarActualizacion() {
        if (btnActualizar1.getText().equals("Actualizar")) {
            bloquear(true);
            txtCodGrupo.setEnabled(false);
            btnActualizar1.setText("Guardar Cambios");
        } else {
            capturarDatos();
            objG.actualizar();
            limpiar();
        }
    }
 public void regresar() {
        Frmindex objIndex = new Frmindex();
        objIndex.setVisible(true);
        this.dispose();
    }

    public void eliminar() {
        int confirma = JOptionPane.showConfirmDialog(null, "¿Desea eliminar el grupo?");
        if (confirma == 0) {
            objG.setCodGrupo(txtCodGrupo.getText());
            objG.eliminar();
            limpiar();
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
        jRadioButtonMenuItem1 = new javax.swing.JRadioButtonMenuItem();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtCodGrupo = new javax.swing.JTextField();
        txtNomGrupo = new javax.swing.JTextField();
        txtAmbGrupo = new javax.swing.JTextField();
        txtInslidGrupo = new javax.swing.JTextField();
        btnRegresar1 = new javax.swing.JButton();
        btnNuevo1 = new javax.swing.JButton();
        btnGuardar1 = new javax.swing.JButton();
        btnBuscar2 = new javax.swing.JButton();
        btnModificar1 = new javax.swing.JButton();
        btnActualizar1 = new javax.swing.JButton();
        btnElimina1 = new javax.swing.JButton();
        cboJornGrupo = new javax.swing.JComboBox<>();
        txtFechainiGrupo = new com.toedter.calendar.JDateChooser();
        txtFechafinGrupo = new com.toedter.calendar.JDateChooser();
        fecha4 = new javax.swing.JLabel();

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

        jRadioButtonMenuItem1.setSelected(true);
        jRadioButtonMenuItem1.setText("jRadioButtonMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("Grupo");

        jLabel2.setText("Grupo");

        jLabel3.setText("Nombre");

        jLabel4.setText("fecha nicio");

        jLabel5.setText("Fecha fin");

        jLabel6.setText("Ambiiente");

        jLabel7.setText("Lider de grupo");

        jLabel8.setText("jornada");

        txtCodGrupo.setText(" ");

        txtNomGrupo.setText("  ");

        txtAmbGrupo.setText(" ");

        txtInslidGrupo.setText(" ");
        txtInslidGrupo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtInslidGrupoActionPerformed(evt);
            }
        });

        btnRegresar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/deshacer.png"))); // NOI18N
        btnRegresar1.setText("Regresar");
        btnRegresar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresar1ActionPerformed(evt);
            }
        });

        btnNuevo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/nuevo-producto.png"))); // NOI18N
        btnNuevo1.setText("Nuevo");
        btnNuevo1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevo1ActionPerformed(evt);
            }
        });

        btnGuardar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/disco.png"))); // NOI18N
        btnGuardar1.setText("Guardar");
        btnGuardar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardar1ActionPerformed(evt);
            }
        });

        btnBuscar2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/busqueda (1).png"))); // NOI18N
        btnBuscar2.setText("Buscar");
        btnBuscar2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscar2ActionPerformed(evt);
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

        cboJornGrupo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccionar...", "Mañana", "Tarde", "Noche" }));
        cboJornGrupo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboJornGrupoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnNuevo1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscar2)
                        .addGap(18, 18, 18)
                        .addComponent(btnGuardar1)
                        .addGap(43, 43, 43)
                        .addComponent(btnModificar1)
                        .addGap(34, 34, 34)
                        .addComponent(btnActualizar1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnElimina1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnRegresar1)
                        .addGap(17, 17, 17))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel8))
                        .addGap(41, 41, 41)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtInslidGrupo)
                            .addComponent(txtAmbGrupo, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtCodGrupo, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNomGrupo, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cboJornGrupo, 0, 128, Short.MAX_VALUE)
                            .addComponent(txtFechainiGrupo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtFechafinGrupo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(fecha4, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(29, 29, 29))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtCodGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txtNomGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(fecha4, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addComponent(jLabel4))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(txtFechainiGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(txtFechafinGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtAmbGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtInslidGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(cboJornGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(39, 39, 39)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnElimina1)
                    .addComponent(btnNuevo1)
                    .addComponent(btnBuscar2)
                    .addComponent(btnGuardar1)
                    .addComponent(btnModificar1)
                    .addComponent(btnActualizar1)
                    .addComponent(btnRegresar1))
                .addContainerGap(68, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtInslidGrupoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtInslidGrupoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtInslidGrupoActionPerformed

    private void cboJornGrupoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboJornGrupoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboJornGrupoActionPerformed

    private void btnRegresar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresar1ActionPerformed
this.regresar();        // TODO add your handling code here:
    }//GEN-LAST:event_btnRegresar1ActionPerformed

    private void btnNuevo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevo1ActionPerformed
limpiar();
        bloquear(true);
        btnNuevo1.setEnabled(false);
        btnGuardar1.setEnabled(true);
    

    }//GEN-LAST:event_btnNuevo1ActionPerformed

    private void btnBuscar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar2ActionPerformed
this.buscar();   
 // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscar2ActionPerformed

    private void btnGuardar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardar1ActionPerformed
this.guardar();  
   // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardar1ActionPerformed

    private void btnActualizar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizar1ActionPerformed
gestionarActualizacion();
      // TODO add your handling code here:
    }//GEN-LAST:event_btnActualizar1ActionPerformed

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
            java.util.logging.Logger.getLogger(Frmgrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Frmgrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Frmgrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Frmgrupo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Frmgrupo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar1;
    private javax.swing.JButton btnBuscar2;
    private javax.swing.JButton btnElimina1;
    private javax.swing.JButton btnGuardar1;
    private javax.swing.JButton btnModificar1;
    private javax.swing.JButton btnNuevo1;
    private javax.swing.JButton btnRegresar1;
    private javax.swing.JComboBox<String> cboJornGrupo;
    private javax.swing.JLabel fecha4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButtonMenuItem jRadioButtonMenuItem1;
    private javax.swing.JTextField txtAmbGrupo;
    private javax.swing.JTextField txtCodGrupo;
    private com.toedter.calendar.JDateChooser txtFechafinGrupo;
    private com.toedter.calendar.JDateChooser txtFechainiGrupo;
    private javax.swing.JTextField txtInslidGrupo;
    private javax.swing.JTextField txtNomGrupo;
    // End of variables declaration//GEN-END:variables
}
