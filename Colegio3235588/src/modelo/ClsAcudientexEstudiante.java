/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ClsConexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author sena cset
 */
public class ClsAcudientexEstudiante {
    
    private String docAcu;
    private String docEst;
    
    ClsConexion objconec = new ClsConexion();
    public ResultSet datosRelacion;

    public String getDocAcu() {
        return docAcu;
    }

    public void setDocAcu(String docAcu) {
        this.docAcu = docAcu;
    }

    public String getDocEst() {
        return docEst;
    }

    public void setDocEst(String docEst) {
        this.docEst = docEst;
    }

    public ClsConexion getObjconec() {
        return objconec;
    }

    public void setObjconec(ClsConexion objconec) {
        this.objconec = objconec;
    }

    public ResultSet getDatosRelacion() {
        return datosRelacion;
    }

    public void setDatosRelacion(ResultSet datosRelacion) {
        this.datosRelacion = datosRelacion;
    }

public void guardarRelacion() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement(
                "INSERT INTO acudientexestudiante (docAcuAcuxEst, docEstAcuxEst) VALUES (?, ?)"
            );
            objconec.sql.setString(1, this.docAcu);
            objconec.sql.setString(2, this.docEst);
            objconec.sql.executeUpdate();
            objconec.cerrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al vincular: " + e);
        }
    }
}
