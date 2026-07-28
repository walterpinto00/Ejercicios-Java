/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import controlador.ClsConexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author sena cset
 */
public class ClsMateriaxprofesor {
    

 ClsConexion objconec = new ClsConexion();
  public ResultSet datosMatXPro;

private String docPro;
private int codMat;
private String grado;

    public String getDocPro() {
        return docPro;
    }

    public void setDocPro(String docPro) {
        this.docPro = docPro;
    }

    public int getCodMat() {
        return codMat;
    }

    public void setCodMat(int codMat) {
        this.codMat = codMat;
    }

    public String getGrado() {
        return grado;
    }

    public void setGrado(String grado) {
        this.grado = grado;
    }




   
//metodos

public void consultar() {
    try {
        objconec.conectar();
        objconec.sql = objconec.con.prepareStatement("select * from materiaxprofesor where docProfMatxPro=?");
        objconec.sql.setString(1, getDocPro());
        objconec.sql.executeQuery();
        datosMatXPro = objconec.sql.getResultSet();
        
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al traer datos");
    }
}





public void guardar() {
    try {
    objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("insert into estudiante values(?,?,?,?,?)");

            objconec.sql.setString(1, getDocPro());
            objconec.sql.setInt    (2, getCodMat());
            objconec.sql.setString(3, getGrado());
        
            objconec.sql.executeUpdate();

            JOptionPane.showMessageDialog(null, "¡¡Datos del estudiante guardados con exito!!");

            objconec.cerrar();  
    } catch (SQLException e) {
JOptionPane.showConfirmDialog(null,"Error SQL al buscar estudiante" + e );
    }


}
        }