/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.Clsconexion;
import java.sql.*;
import javax.swing.JOptionPane;

public class ClsProfesional {

//Declaracion de variables
    Clsconexion objCon = new Clsconexion();
    public ResultSet datosProfesional;
    
    private String docProf;
    private String nomProf;
    private String apeProf;
    private String emaProf;
    private String TarProf;
    private String RolProf;
    private String telProf;

//Encapculacion
    public Clsconexion getObjCon() {
        return objCon;
    }

    public void setObjCon(Clsconexion objCon) {
        this.objCon = objCon;
    }

    public ResultSet getDatosProfesional() {
        return datosProfesional;
    }

    public void setDatosProfesional(ResultSet datosProfesional) {
        this.datosProfesional = datosProfesional;
    }

    public String getDocProf() {
        return docProf;
    }

    public void setDocProf(String docProf) {
        this.docProf = docProf;
    }

    public String getNomProf() {
        return nomProf;
    }

    public void setNomProf(String nomProf) {
        this.nomProf = nomProf;
    }

    public String getApeProf() {
        return apeProf;
    }

    public void setApeProf(String apeProf) {
        this.apeProf = apeProf;
    }

    public String getEmaProf() {
        return emaProf;
    }

    public void setEmaProf(String emaProf) {
        this.emaProf = emaProf;
    }

    public String getTarProf() {
        return TarProf;
    }

    public void setTarProf(String TarProf) {
        this.TarProf = TarProf;
    }

    public String getRolProf() {
        return RolProf;
    }

    public void setRolProf(String RolProf) {
        this.RolProf = RolProf;
    }

    public String getTelProf() {
        return telProf;
    }

    public void setTelProf(String telProf) {
        this.telProf = telProf;
    }

//metodos
public void guardar() {
        try {
            objCon.conectar();
            String sql = "INSERT INTO profesional VALUES (?,?,?,?,?,?,?)";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, docProf);
            objCon.sql.setString(2, nomProf);
            objCon.sql.setString(3, apeProf);
            objCon.sql.setString(4, emaProf);
            objCon.sql.setString(5, TarProf);
            objCon.sql.setString(6, RolProf);
            objCon.sql.setString(7, telProf);
            objCon.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Profesional registrado con éxito");
            objCon.cerrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e);
        }
    }

    public void buscar() {
        try {
            objCon.conectar();
            String sql = "SELECT * FROM profesional WHERE docProf = ?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, docProf);
            datosProfesional = objCon.sql.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error en búsqueda: " + e);
        }
    }

    public void Actualizar() {
        try {
            objCon.conectar();
            String sql = "UPDATE profesional SET nomProf=?, apeProf=?, emaProf=?, TarProf=?, RolProf=?, telProf=? WHERE docProf=?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, nomProf);
            objCon.sql.setString(2, apeProf);
            objCon.sql.setString(3, emaProf);
            objCon.sql.setString(4, TarProf);
            objCon.sql.setString(5, RolProf);
            objCon.sql.setString(6, telProf);
            objCon.sql.setString(7, docProf);
            objCon.sql.executeUpdate();
            objCon.cerrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e);
        }
    }
}
