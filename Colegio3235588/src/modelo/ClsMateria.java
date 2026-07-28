package modelo;


import controlador.ClsConexion;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author walte
 */
public class ClsMateria {

    private int codigo; 
    private String nomMat;
    private String graMat;


//Encapculacion

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNomMat() {
        return nomMat;
    }

    public void setNomMat(String nomMat) {
        this.nomMat = nomMat;
    }

    public String getGraMat() {
        return graMat;
    }

    public void setGraMat(String graMat) {
        this.graMat = graMat;
    }

    public ResultSet getDatosMateria() {
        return datosMateria;
    }

    public void setDatosMateria(ResultSet datosMateria) {
        this.datosMateria = datosMateria;
    }

    public ClsConexion getObjconec() {
        return objconec;
    }

    public void setObjconec(ClsConexion objconec) {
        this.objconec = objconec;
    }

    public ResultSet getDatosConsecutivo() {
        return datosConsecutivo;
    }

    public void setDatosConsecutivo(ResultSet datosConsecutivo) {
        this.datosConsecutivo = datosConsecutivo;
    }




public ResultSet datosMateria;

 ClsConexion objconec = new ClsConexion();



   

public void buscar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("SELECT * FROM materia WHERE codMat=?");
            objconec.sql.setInt(1, getCodigo());
            objconec.sql.executeQuery();
            datosMateria = objconec.sql.getResultSet();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al buscar materia: " + e);
        }
    }

    public void Actualizar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("UPDATE materia SET nomMat=?, graMat=? WHERE codMat=?");
            objconec.sql.setString(1, getNomMat());
            objconec.sql.setString(2, getGraMat());
            objconec.sql.setInt(3, getCodigo());
            objconec.sql.executeUpdate();
            objconec.cerrar();
            JOptionPane.showMessageDialog(null, "Materia actualizada con éxito");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar materia: " + e);
        }
    }






public ResultSet datosConsecutivo;



public void consecutivo(){
    try {
      objconec.conectar();
objconec.sql = objconec.con.prepareStatement("select count(*)+ 1 from materia");
objconec.sql.executeQuery();
datosConsecutivo = objconec.sql.getResultSet();
    } catch (SQLException e) {
JOptionPane.showMessageDialog(null,"Error SQl al generar el consecutivo" + e);
    }
}




public void guardar() {
        try {
            objconec.conectar();
            objconec.sql = objconec.con.prepareStatement("INSERT INTO materia (codMat, nomMat, graMat) VALUES (?,?,?)");
            objconec.sql.setInt(1, getCodigo());
            objconec.sql.setString(2, getNomMat());
            objconec.sql.setString(3, getGraMat());
            objconec.sql.executeUpdate();
            objconec.cerrar();
            JOptionPane.showMessageDialog(null, "Materia guardada con éxito");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar materia: " + e);
        }
    }
}


