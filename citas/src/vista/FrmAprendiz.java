 package vista;

import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.ClsAprendiz;

public class FrmAprendiz extends javax.swing.JFrame {

//Decarion de variables
    ClsAprendiz objA = new ClsAprendiz();

    public FrmAprendiz() {
        initComponents();
        this.setLocationRelativeTo(null);
        llenarCombo();
        limpiar();
        this.setResizable(false);
        this.setLocationRelativeTo(null); 
         this.setResizable(false);
    }

    public void llenarCombo() {
        try {
            objA.cargarGrupos();
            cboCodGrupo.removeAllItems();
            while (objA.getDatosApre().next()) {
                cboCodGrupo.addItem(objA.getDatosApre().getString("codGrupo"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    public void limpiar() {
        txtDocApre.setText("");
        txtNomApre.setText("");
        txtApeApre.setText("");
        txtEmaApre.setText("");
        txtProforApre.setText("");
        txtTelApre.setText("");
        txtConEmerApre.setText("");
        txtTelConEmer.setText("");
        
        txtDocApre.setEnabled(false);
        txtNomApre.setEnabled(false);
        txtApeApre.setEnabled(false);
        txtEmaApre.setEnabled(false);
        txtProforApre.setEnabled(false);
        txtTelApre.setEnabled(false);
        txtConEmerApre.setEnabled(false);
        txtTelConEmer.setEnabled(false);
        cboCodGrupo.setEnabled(false);
        cboEpsApre.setEnabled(false);

        btnNuevo1.setEnabled(true);
        btnGuardar1.setEnabled(false);
    }

    public void nuevo() {
        txtDocApre.setEnabled(true);
        txtNomApre.setEnabled(true);
        txtApeApre.setEnabled(true);
        txtEmaApre.setEnabled(true);
        txtProforApre.setEnabled(true);
        txtTelApre.setEnabled(true);
        txtConEmerApre.setEnabled(true);
        txtTelConEmer.setEnabled(true);
        cboCodGrupo.setEnabled(true);
        cboEpsApre.setEnabled(true);

        txtDocApre.requestFocus();
        btnNuevo1.setEnabled(false);
        btnGuardar1.setEnabled(true);
    }

    public void guardar() {
        objA.setDocApre(txtDocApre.getText());
        objA.setCodGrupo(cboCodGrupo.getSelectedItem().toString());
        objA.setNomApre(txtNomApre.getText());
        objA.setApeApre(txtApeApre.getText());
        objA.setEmaApre(txtEmaApre.getText());
        objA.setProforApre(txtProforApre.getText());
        objA.setEpsApre(cboEpsApre.getSelectedItem().toString());
        objA.setTelApre(txtTelApre.getText());
        objA.setConEmerApre(txtConEmerApre.getText());
        objA.setTelConEmer(txtTelConEmer.getText());

        objA.guardar();
        limpiar();
    }

    public void buscar() {
    try {
        String doc = JOptionPane.showInputDialog("Documento:");
        
        if (doc == null || doc.trim().isEmpty()) {
            return;
        }

        objA.setDocApre(doc);
        objA.buscar();
            
            if (objA.getDatosApre().next()) {
                txtDocApre.setText(objA.getDatosApre().getString(1));
                cboCodGrupo.setSelectedItem(objA.getDatosApre().getString(2));
                txtNomApre.setText(objA.getDatosApre().getString(3));
                txtApeApre.setText(objA.getDatosApre().getString(4));
                txtEmaApre.setText(objA.getDatosApre().getString(5));
                txtProforApre.setText(objA.getDatosApre().getString(6));
                cboEpsApre.setSelectedItem(objA.getDatosApre().getString(7));
                txtTelApre.setText(objA.getDatosApre().getString(8));
                txtConEmerApre.setText(objA.getDatosApre().getString(9));
                txtTelConEmer.setText(objA.getDatosApre().getString(10));
                
                txtDocApre.setEnabled(true);
                txtDocApre.setEditable(false);
                btnGuardar1.setEnabled(false);
            }
        } catch (SQLException e) {
            System.out.println(e);
        }


}
public void actualizar() {
        objA.setDocApre(txtDocApre.getText());
        objA.setCodGrupo(cboCodGrupo.getSelectedItem().toString());
        objA.setNomApre(txtNomApre.getText());
        objA.setApeApre(txtApeApre.getText());
        objA.setEmaApre(txtEmaApre.getText());
        objA.setProforApre(txtProforApre.getText());
        objA.setEpsApre(cboEpsApre.getSelectedItem().toString());
        objA.setTelApre(txtTelApre.getText());
        objA.setConEmerApre(txtConEmerApre.getText());
        objA.setTelConEmer(txtTelConEmer.getText());

        objA.actualizar();
        limpiar();
    }

    public void eliminar() {
        objA.setDocApre(txtDocApre.getText());
        objA.eliminar();
        limpiar();
    }

 public void regresar() {
    Frmindex objIndex = new Frmindex(); 
    objIndex.setVisible(true);          
    this.dispose();                    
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
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtDocApre = new javax.swing.JTextField();
        txtNomApre = new javax.swing.JTextField();
        txtApeApre = new javax.swing.JTextField();
        txtEmaApre = new javax.swing.JTextField();
        txtProforApre = new javax.swing.JTextField();
        txtTelApre = new javax.swing.JTextField();
        txtConEmerApre = new javax.swing.JTextField();
        txtTelConEmer = new javax.swing.JTextField();
        cboCodGrupo = new javax.swing.JComboBox<>();
        cboEpsApre = new javax.swing.JComboBox<>();
        btnRegresar1 = new javax.swing.JButton();
        btnNuevo1 = new javax.swing.JButton();
        btnGuardar1 = new javax.swing.JButton();
        btnBuscar2 = new javax.swing.JButton();
        btnModificar1 = new javax.swing.JButton();
        btnActualizar1 = new javax.swing.JButton();
        btnElimina1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Documento");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setText("Aprendiz");

        jLabel3.setText("Grupo");

        jLabel4.setText("Nombre");

        jLabel5.setText("Apellido");

        jLabel6.setText("Correo");

        jLabel7.setText("Programa de Formación");

        jLabel8.setText("EPS");

        jLabel9.setText("Teléfono Celular");

        jLabel10.setText("Contacto de Emergencia");

        jLabel11.setText("Teléfono de Emergencia:");

        txtApeApre.setText(" ");

        txtEmaApre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmaApreActionPerformed(evt);
            }
        });

        cboCodGrupo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cboEpsApre.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione...", "Sura", "Sanitas", "Salud Total", "Nueva EPS", "Coosalud, Famisanar." }));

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
        btnModificar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificar1ActionPerformed(evt);
            }
        });

        btnActualizar1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/actualizar.png"))); // NOI18N
        btnActualizar1.setText("Actualizar");
        btnActualizar1.setEnabled(false);
        btnActualizar1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizar1ActionPerformed(evt);
            }
        });

        btnElimina1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imprimir (1).png"))); // NOI18N
        btnElimina1.setText("Imprimir");
        btnElimina1.setEnabled(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4))
                .addGap(41, 41, 41)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtDocApre, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(txtEmaApre, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtApeApre, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtNomApre, javax.swing.GroupLayout.Alignment.LEADING))
                                .addGap(169, 169, 169))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cboCodGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(205, 205, 205))))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel10)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txtConEmerApre))
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel11)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                            .addComponent(txtTelConEmer))
                        .addComponent(jLabel5)
                        .addComponent(jLabel6)
                        .addGroup(layout.createSequentialGroup()
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7))
                                .addComponent(jLabel9))
                            .addGap(18, 18, 18)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(10, 10, 10)
                                    .addComponent(cboEpsApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtProforApre, javax.swing.GroupLayout.DEFAULT_SIZE, 273, Short.MAX_VALUE)
                                    .addComponent(txtTelApre)))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnNuevo1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBuscar2)
                        .addGap(18, 18, 18)
                        .addComponent(btnGuardar1)
                        .addGap(44, 44, 44)
                        .addComponent(btnModificar1)
                        .addGap(32, 32, 32)
                        .addComponent(btnActualizar1)
                        .addGap(42, 42, 42)
                        .addComponent(btnElimina1)
                        .addGap(32, 32, 32)
                        .addComponent(btnRegresar1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtDocApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(cboCodGrupo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtNomApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(7, 7, 7)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtApeApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(jLabel6))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtEmaApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtProforApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(cboEpsApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtTelApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtConEmerApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtTelConEmer, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnElimina1)
                    .addComponent(btnNuevo1)
                    .addComponent(btnBuscar2)
                    .addComponent(btnGuardar1)
                    .addComponent(btnActualizar1)
                    .addComponent(btnRegresar1)
                    .addComponent(btnModificar1))
                .addGap(34, 34, 34))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnModificar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificar1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnModificar1ActionPerformed

    private void txtEmaApreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmaApreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtEmaApreActionPerformed

    private void btnGuardar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardar1ActionPerformed
this.guardar();        // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardar1ActionPerformed

    private void btnNuevo1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevo1ActionPerformed
this.nuevo();        // TODO add your handling code here:
    }//GEN-LAST:event_btnNuevo1ActionPerformed

    private void btnBuscar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar2ActionPerformed
this.buscar();        // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscar2ActionPerformed

    private void btnRegresar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresar1ActionPerformed
this.regresar();       // TODO add your handling code here:
    }//GEN-LAST:event_btnRegresar1ActionPerformed

    private void btnActualizar1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizar1ActionPerformed
this.actualizar();       // TODO add your handling code here:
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
            java.util.logging.Logger.getLogger(FrmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmAprendiz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmAprendiz().setVisible(true);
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
    private javax.swing.JComboBox<String> cboCodGrupo;
    private javax.swing.JComboBox<String> cboEpsApre;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JTextField txtApeApre;
    private javax.swing.JTextField txtConEmerApre;
    private javax.swing.JTextField txtDocApre;
    private javax.swing.JTextField txtEmaApre;
    private javax.swing.JTextField txtNomApre;
    private javax.swing.JTextField txtProforApre;
    private javax.swing.JTextField txtTelApre;
    private javax.swing.JTextField txtTelConEmer;
    // End of variables declaration//GEN-END:variables
}
