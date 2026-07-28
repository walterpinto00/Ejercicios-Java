/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ClsConexion;
import java.awt.HeadlessException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author sena cset
 */
public class ClsProfesor {
public String docPro;  
public String nomPro;
public String apePro;
public String dirPro;
public String telPro;
public String emaPro;  
public String titPro; 


 
ClsConexion objconec = new ClsConexion();
public ResultSet datosProfesor;


    public String getDocPro() {
        return docPro;
    }

    public void setDocPro(String docPro) {
        this.docPro = docPro;
    }

    public String getNomPro() {
        return nomPro;
    }

    public void setNomPro(String nomPro) {
        this.nomPro = nomPro;
    }

    public String getApePro() {
        return apePro;
    }

    public void setApePro(String apePro) {
        this.apePro = apePro;
    }

    public String getDirPro() {
        return dirPro;
    }

    public void setDirPro(String dirPro) {
        this.dirPro = dirPro;
    }

    public String getTelPro() {
        return telPro;
    }

    public void setTelPro(String telPro) {
        this.telPro = telPro;
    }

    public String getEmaPro() {
        return emaPro;
    }

    public void setEmaPro(String emaPro) {
        this.emaPro = emaPro;
    }

    public String getTitPro() {
        return titPro;
    }

    public void setTitPro(String titPro) {
        this.titPro = titPro;
    }


public void guardar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("insert into profesor values(?,?,?,?,?,?,?)");
            
            objconec.sql.setString(1, getDocPro());
            objconec.sql.setString(2, getNomPro());
            objconec.sql.setString(3, getApePro());
            objconec.sql.setString(4, getDirPro());
            objconec.sql.setString(5, getTelPro());
            objconec.sql.setString(6, getEmaPro());
            objconec.sql.setString(7, getTitPro());
            
            objconec.sql.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "¡¡Datos del profesor guardados con éxito!!");
            objconec.cerrar();
            
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar en profesor: " + e);
        }
    }

    public void buscar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("SELECT * FROM profesor where docPro=?");
            
            objconec.sql.setString(1, getDocPro());
            objconec.sql.executeQuery();
            
            datosProfesor = objconec.sql.getResultSet();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al buscar profesor: " + e);
        }
    }

    public void actualizar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("UPDATE profesor SET nomPro=?, apePro=?, dirPro=?, telPro=?, emaPro=?, titPro=? WHERE docPro=?");
            
            objconec.sql.setString(1, getNomPro());
            objconec.sql.setString(2, getApePro());
            objconec.sql.setString(3, getDirPro());
            objconec.sql.setString(4, getTelPro());
            objconec.sql.setString(5, getEmaPro());
            objconec.sql.setString(6, getTitPro());
            objconec.sql.setString(7, getDocPro());
            
            objconec.sql.executeUpdate();
            
            JOptionPane.showMessageDialog(null, "¡¡Datos del profesor actualizados con éxito!!");
            objconec.cerrar();
            
        } catch ( SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar profesor: " + e);
        }
    }
}






  

