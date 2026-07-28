/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package vista;

import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.ClsHistoriaClinica;
import java.util.Date;
import java.text.SimpleDateFormat;

public class FrmHistoriaClinica extends javax.swing.JFrame {

    ClsHistoriaClinica objH = new ClsHistoriaClinica();
    DefaultTableModel tabladatos;

    public FrmHistoriaClinica() {
        initComponents();
        this.setLocationRelativeTo(null);
        crearTabla();
        limpiar();
        ponerFechaActual();
        this.setLocationRelativeTo(null); 
        this.setResizable(false);
    }

    public void crearTabla() {
        Object modelodata[][] = new Object[0][0];
        Object modelotitulos[] = {"Nombre", "Apellido", "Fecha", "Hora", "Descripción", "Observación", "Medicamentos"};
        tabladatos = new DefaultTableModel(modelodata, modelotitulos);
        this.tblReporte.setModel(tabladatos);
    }

    public void borrarTabla() {
        while (0 < this.tblReporte.getRowCount()) {
            this.tblReporte.setModel(new DefaultTableModel());
            this.crearTabla();
        }
    }

    public void llenarTabla(String doc) {
        try {
            this.borrarTabla();
            objH.setDocApre(doc);
            objH.consultarHistorias();
            while (objH.getDatos().next()) {
                String nom = objH.getDatos().getString(1);
                String ape = objH.getDatos().getString(2);
                String fec = objH.getDatos().getString(3);
                String hor = objH.getDatos().getString(4);
                String des = objH.getDatos().getString(5);
                String obs = objH.getDatos().getString(6);
                String med = objH.getDatos().getString(7);
                Object fila[] = {nom, ape, fec, hor, des, obs, med};
                tabladatos.addRow(fila);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error tabla: " + ex);
        }
    }
public void ponerFechaActual() {
    java.util.Date fechaActual = new java.util.Date();
    java.text.SimpleDateFormat formateador = new java.text.SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
    txtFechaAtencion.setText(formateador.format(fechaActual));
}

    public void limpiar() {
        txtCodHistoria.setText("");
        txtFechaAtencion.setText("");
        txtDocApre.setText("");
        txtNombreApre.setText("");
        txtDescCita.setText("");
        txtFechaAgen.setText("");
        txaObserCita.setText("");
        txtCodAgen.setText("");
        txtMedicamentos.setText("NULL");
        bloquear(false);
        btnNuevo.setEnabled(true);
        btnGuardar.setEnabled(false);
    }

    public void bloquear(boolean estado) {
        txtDocApre.setEnabled(estado);
        txtDescCita.setEnabled(estado);
        txaObserCita.setEnabled(estado);
        txtCodAgen.setEnabled(estado);
        txtMedicamentos.setEnabled(estado);
        btnBuscarAgenda.setEnabled(estado);
    }

    public void consecutivo() {
        objH.consecutivo();
        try {
            if (objH.datosConsecutivo.next()) {
                txtCodHistoria.setText(objH.datosConsecutivo.getString(1));
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void capturarDatos() {
        Date fechaActual = new Date();
        String dato = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(fechaActual);
        txtFechaAtencion.setText(dato);
        objH.setCodigoHistoria(txtCodHistoria.getText());
        objH.setFechaAtencion(dato);
        objH.setDocApre(txtDocApre.getText());
        objH.setDescCita(txtDescCita.getText());
        objH.setObserCita(txaObserCita.getText());
        objH.setMedicamentos(txtMedicamentos.getText());
        objH.setCodigoAgen(txtCodAgen.getText());
    }
public void regresar() {
    Frmindex objIndex = new Frmindex(); 
    objIndex.setVisible(true);          
    this.dispose();                    
}

    public void guardar() {
        capturarDatos();
        objH.guardar();
        limpiar();
    }

    public void buscarTodo() {
        try {
            objH.objCon.conectar();
            String sqlApre = "SELECT nomApre, apeApre FROM aprendiz WHERE docApre = '" + txtDocApre.getText() + "'";
            objH.objCon.sql = objH.objCon.con.prepareStatement(sqlApre);
            ResultSet rsApre = objH.objCon.sql.executeQuery();
            
            if (rsApre.next()) {
                txtNombreApre.setText(rsApre.getString(1) + " " + rsApre.getString(2));
                
                String sqlAge = "SELECT codAg, fechaAg, motagenAg FROM agendamiento WHERE docApre = '" + txtDocApre.getText() + "' ORDER BY codAg DESC LIMIT 1";
                objH.objCon.sql = objH.objCon.con.prepareStatement(sqlAge);
                ResultSet rsAge = objH.objCon.sql.executeQuery();
                
                if (rsAge.next()) {
                    txtCodAgen.setText(rsAge.getString(1));
                    txtFechaAgen.setText(rsAge.getString(2));
                    txtDescCita.setText(rsAge.getString(3));
                } else {
                    JOptionPane.showMessageDialog(null, "Aprendiz sin citas agendadas");
                }
            } else {
                JOptionPane.showMessageDialog(null, "Aprendiz no registrado");
            }
        } catch (Exception e) {
            System.out.println(e);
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtCodHistoria = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtDocApre = new javax.swing.JTextField();
        txtMedicamentos = new javax.swing.JTextField();
        btnBuscarAgenda = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtNombreApre = new javax.swing.JTextField();
        txtCodAgen = new javax.swing.JTextField();
        txtFechaAgen = new javax.swing.JTextField();
        txtDescCita = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtFechaAtencion = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        scpReporte = new javax.swing.JScrollPane();
        tblReporte = new javax.swing.JTable();
        btnConsultarReporte = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnBuscar2 = new javax.swing.JButton();
        btnModificar1 = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnElimina1 = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        txaObserCita = new javax.swing.JTextArea();

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jLabel1.setText("Historia Clinica");

        jLabel2.setText("Codigo");

        txtCodHistoria.setEnabled(false);

        jLabel3.setText("Documento de aprendiz");

        jLabel4.setText("Descripcion de cita");

        jLabel5.setText("Observacion de la cita");

        jLabel6.setText("Medicamentos");

        txtMedicamentos.setText("NULL");

        btnBuscarAgenda.setText("Buscar");
        btnBuscarAgenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarAgendaActionPerformed(evt);
            }
        });

        jLabel7.setText("Nombre y Apellidos");

        jLabel8.setText("Fecha de agendamiento ");

        jLabel9.setText("Codigo de Agendqamiento");

        txtNombreApre.setEditable(false);

        jLabel10.setText("Fecha/hora de atencion:");

        txtFechaAtencion.setEditable(false);
        txtFechaAtencion.setEnabled(false);

        jLabel11.setText("Reporte de citas(Agendadas y Atendidas)");

        tblReporte.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Nombre", "Apellido", "Fecha", "Hora", "Descripcion", "Observacion", "Medicamentos"
            }
        ));
        scpReporte.setViewportView(tblReporte);
        if (tblReporte.getColumnModel().getColumnCount() > 0) {
            tblReporte.getColumnModel().getColumn(2).setResizable(false);
        }

        btnConsultarReporte.setText("Consultar");
        btnConsultarReporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarReporteActionPerformed(evt);
            }
        });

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

        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/actualizar.png"))); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnElimina1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/imprimir (1).png"))); // NOI18N
        btnElimina1.setText("Imprimir");
        btnElimina1.setEnabled(false);
        btnElimina1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnElimina1ActionPerformed(evt);
            }
        });

        txaObserCita.setColumns(20);
        txaObserCita.setRows(5);
        jScrollPane3.setViewportView(txaObserCita);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtMedicamentos, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtDocApre, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnBuscarAgenda))
                                    .addComponent(txtDescCita, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel9)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel7)
                                            .addComponent(jLabel8))
                                        .addGap(34, 34, 34)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtCodAgen, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtNombreApre, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(txtFechaAgen, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(jLabel10)
                                                .addGap(18, 18, 18)
                                                .addComponent(txtFechaAtencion, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(117, 117, 117)
                                .addComponent(jLabel11)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnConsultarReporte)
                                .addGap(183, 183, 183))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel2)
                                .addGap(32, 32, 32)
                                .addComponent(txtCodHistoria, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(347, 347, 347)
                                .addComponent(jLabel1))
                            .addGroup(layout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                        .addComponent(btnNuevo)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnBuscar2)
                                        .addGap(20, 20, 20)
                                        .addComponent(btnGuardar)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnModificar1)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnActualizar)
                                        .addGap(18, 18, 18)
                                        .addComponent(btnElimina1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnRegresar))
                                    .addComponent(scpReporte, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 920, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 83, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10)
                    .addComponent(txtFechaAtencion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtCodHistoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtDocApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscarAgenda)
                    .addComponent(jLabel7)
                    .addComponent(txtNombreApre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(jLabel4)
                                .addGap(32, 32, 32))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtDescCita, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel5)
                                .addComponent(jLabel9)
                                .addComponent(txtCodAgen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(txtFechaAgen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(21, 21, 21)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtMedicamentos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(71, 71, 71)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(btnConsultarReporte))
                .addGap(90, 90, 90)
                .addComponent(scpReporte, javax.swing.GroupLayout.PREFERRED_SIZE, 151, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo)
                    .addComponent(btnBuscar2)
                    .addComponent(btnGuardar)
                    .addComponent(btnModificar1)
                    .addComponent(btnActualizar)
                    .addComponent(btnRegresar)
                    .addComponent(btnElimina1))
                .addContainerGap(84, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
this.regresar();            // TODO add your handling code here:
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
limpiar();
    bloquear(true);
    consecutivo();
    btnNuevo.setEnabled(false);
    btnGuardar.setEnabled(true);
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
guardar();
         // TODO add your handling code here:
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnBuscar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscar2ActionPerformed
this.buscarTodo();             // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscar2ActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
                // TODO add your handling code here:
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnBuscarAgendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarAgendaActionPerformed
buscarTodo();     // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarAgendaActionPerformed

    private void btnConsultarReporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarReporteActionPerformed
String doc = JOptionPane.showInputDialog("Documento del aprendiz:");
        if (doc != null && !doc.trim().isEmpty()) {
            llenarTabla(doc);
        }// TODO add your handling code here:
    }//GEN-LAST:event_btnConsultarReporteActionPerformed

    private void btnElimina1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnElimina1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnElimina1ActionPerformed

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
            java.util.logging.Logger.getLogger(FrmHistoriaClinica.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmHistoriaClinica.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmHistoriaClinica.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmHistoriaClinica.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmHistoriaClinica().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar2;
    private javax.swing.JButton btnBuscarAgenda;
    private javax.swing.JButton btnConsultarReporte;
    private javax.swing.JButton btnElimina1;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnModificar1;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegresar;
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JScrollPane scpReporte;
    private javax.swing.JTable tblReporte;
    private javax.swing.JTextArea txaObserCita;
    private javax.swing.JTextField txtCodAgen;
    private javax.swing.JTextField txtCodHistoria;
    private javax.swing.JTextField txtDescCita;
    private javax.swing.JTextField txtDocApre;
    private javax.swing.JTextField txtFechaAgen;
    private javax.swing.JTextField txtFechaAtencion;
    private javax.swing.JTextField txtMedicamentos;
    private javax.swing.JTextField txtNombreApre;
    // End of variables declaration//GEN-END:variables
}
