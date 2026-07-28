/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ClsConexion;
import java.awt.HeadlessException;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author sena cset
 */


public class ClsEstudiante {

 private String docEst;  
 private String nomEst;
 private String apeEst;
private String dirEst;
 private String telEst;



public ResultSet datosEstudiante;


    public String getDocEst() {
        return docEst;
    }

    public void setDocEst(String docEst) {
        this.docEst = docEst;
    }

    public String getNomEst() {
        return nomEst;
    }

    public void setNomEst(String nomEst) {
        this.nomEst = nomEst;
    }

    public String getApeEst() {
        return apeEst;
    }

    public void setApeEst(String apeEst) {
        this.apeEst = apeEst;
    }

    public String getDirEst() {
        return dirEst;
    }

    public void setDirEst(String dirEst) {
        this.dirEst = dirEst;
    }

    public String getTelEst() {
        return telEst;
    }

    public void setTelEst(String telEst) {
        this.telEst = telEst;
    }

    public ClsConexion getObjconec() {
        return objconec;
    }

    public void setObjconec(ClsConexion objconec) {
        this.objconec = objconec;
    }


  


   //metodos
ClsConexion objconec =new ClsConexion();


public void Actualizar() {
    try {
        objconec.conectar();
        objconec.sql = objconec.con.prepareStatement("UPDATE estudiante SET nomEst=?, apeEst=?, dirEst=?, telEst=? WHERE docEst=?");
        
        objconec.sql.setString(1, getNomEst());
        objconec.sql.setString(2, getApeEst());
        objconec.sql.setString(3, getDirEst()); 
        objconec.sql.setString(4, getTelEst()); 
        objconec.sql.setString(5, getDocEst());
        
        objconec.sql.executeUpdate();
        objconec.cerrar();
        
        JOptionPane.showMessageDialog(null, "Registro actualizado con éxito");
    } catch (HeadlessException | SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al actualizar: " + e);
    }
}




    public void guardar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("insert into estudiante values(?,?,?,?,?)");

            objconec.sql.setString(1, getDocEst());
            objconec.sql.setString(2, getNomEst());
            objconec.sql.setString(3, getApeEst());
            objconec.sql.setString(4, getDirEst());
            objconec.sql.setString(5, getTelEst());

            objconec.sql.executeUpdate();

            JOptionPane.showMessageDialog(null, "¡¡Datos del estudiante guardados con exito!!");

            objconec.cerrar();

        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar en estudiante" + e);
        }
    }




    public void buscar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("SELECT * FROM estudiante where docEst=?");
            objconec.sql.setString(1, getDocEst());
            objconec.sql.executeQuery();
            datosEstudiante = objconec.sql.getResultSet();
        } catch (SQLException e) {
JOptionPane.showMessageDialog(null, "Error SQL al buscar estudiante" + e);
        }
    }

 }


