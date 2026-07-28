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
public class ClsAcudiente {
    
private String docAcu;
private String nomAcu;
private String apeAcu;
private String dirAcu;
private String telAcu;
private String emaAcu;

public ResultSet datosDocEst; 


//Declaracion de variables

 ClsConexion objConec = new ClsConexion();


    public String getDocAcu() {
        return docAcu;
    }

    public void setDocAcu(String docAcu) {
        this.docAcu = docAcu;
    }

    public String getNomAcu() {
        return nomAcu;
    }

    public void setNomAcu(String nomAcu) {
        this.nomAcu = nomAcu;
    }

    public String getApeAcu() {
        return apeAcu;
    }

    public void setApeAcu(String apeAcu) {
        this.apeAcu = apeAcu;
    }

    public String getDirAcu() {
        return dirAcu;
    }

    public void setDirAcu(String dirAcu) {
        this.dirAcu = dirAcu;
    }

    public String getTelAcu() {
        return telAcu;
    }

    public void setTelAcu(String telAcu) {
        this.telAcu = telAcu;
    }

    public String getEmaAcu() {
        return emaAcu;
    }

    public void setEmaAcu(String emaAcu) {
        this.emaAcu = emaAcu;
    }


public void buscar() {
        try {
            objConec.conectar();
            objConec.sql = objConec.con.prepareStatement("SELECT * FROM acudiente WHERE docAcu=?");
            objConec.sql.setString(1, getDocAcu());
            objConec.sql.executeQuery();
            datosDocEst = objConec.sql.getResultSet();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al buscar acudiente: " + e);
        }
    }


    public void Actualizar() {
        try {
            objConec.conectar();
            objConec.sql = objConec.con.prepareStatement("UPDATE acudiente SET nomAcu=?, apeAcu=?, dirAcu=?, telAcu=?, emaAcu=? WHERE docAcu=?");

            objConec.sql.setString(1, getNomAcu());
            objConec.sql.setString(2, getApeAcu());
            objConec.sql.setString(3, getDirAcu());
            objConec.sql.setString(4, getTelAcu());
            objConec.sql.setString(5, getEmaAcu());
            objConec.sql.setString(6, getDocAcu());

            objConec.sql.executeUpdate();
            objConec.cerrar();

            JOptionPane.showMessageDialog(null, "Registro del acudiente actualizado con éxito");
        } catch (HeadlessException | SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar acudiente: " + e);
        }
    }

public void consultarAcuxEstu() {
    try {
        objConec.conectar();
        objConec.sql = objConec.con.prepareStatement(
            "SELECT estudiante.docEst, estudiante.nomEst, estudiante.apeEst, estudiante.telEst " +
            "FROM acudiente, estudiante, acudientexestudiante " +
            "WHERE acudiente.docAcu = acudientexestudiante.docAcuAcuxEst " +
            "AND estudiante.docEst = acudientexestudiante.docEstAcuxEst " +
            "AND acudiente.docAcu = ?"
        );
        objConec.sql.setString(1, getDocAcu());
        objConec.sql.executeQuery();
        datosDocEst = objConec.sql.getResultSet();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error en la consulta: " + e);
    }
}


public void llenarComboEstudiantes() {
    try {
        objConec.conectar();
        objConec.sql = objConec.con.prepareStatement("SELECT docEst, nomEst, apeEst FROM estudiante");
        objConec.sql.executeQuery();
        datosDocEst = objConec.sql.getResultSet();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al cargar estudiantes: " + e);
    }
}
public void guardarRelacion() {
    try {
        objConec.conectar();
        objConec.sql = objConec.con.prepareStatement("INSERT INTO acudientexestudiante (docAcuAcuxEst, docEstAcuxEst) VALUES (?, ?)");
        objConec.sql.setString(1, getDocAcu());
        objConec.sql.setString(2, getdatosDocEst();
        objConec.sql.executeUpdate();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al guardar relación: " + e);
    }
}





public void guardar() {
    try {
        objConec.conectar();
        objConec.sql = objConec.con.prepareStatement("insert into acudiente values(?,?,?,?,?,?)");
        
   
        objConec.sql.setString(1, getDocAcu());
        objConec.sql.setString(2, getNomAcu());
        objConec.sql.setString(3, getApeAcu());
        objConec.sql.setString(4, getDirAcu());
        objConec.sql.setString(5, getTelAcu());
        objConec.sql.setString(6, getEmaAcu());
        
        objConec.sql.executeUpdate();
        
        javax.swing.JOptionPane.showMessageDialog(null, "¡Datos del acudiente guardados con éxito!");
        objConec.cerrar();
        
    } catch (SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(null, "Error al guardar en acudiente: " + e);
    }
}
}




  



