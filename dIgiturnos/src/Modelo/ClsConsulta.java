/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import controlador.Clsconexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author walte
 */
public class ClsConsulta {
    Clsconexion objCon = new Clsconexion();
    public ResultSet datos;
    private PreparedStatement ps;


//Delcarion de variables 
     private String documento;
    private String dependencia;
    private String fecha;


//Encapculacion
    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getDependencia() {
        return dependencia;
    }

    public void setDependencia(String dependencia) {
        this.dependencia = dependencia;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

//metodos
public void consultarPorVisitante() {
        try {
            objCon.conectar();
            String sql = "SELECT i.codIng, v.docvidi, v.nomVisi, v.apreVisi, i.fecIng, i.depeIng, i.motIng " +
                         "FROM ingreso i " +
                         "INNER JOIN visitante v ON i.docVisiIng = v.docvidi " +
                         "WHERE v.docvidi = ?";
            
            ps = objCon.con.prepareStatement(sql);
            ps.setString(1, this.documento);
            datos = ps.executeQuery();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al consultar visitante: " + e);
        }
    }

    public void consultarPorDependencia() {
        try {
            objCon.conectar();
            String sql = "SELECT i.codIng, v.docvidi, v.nomVisi, v.apreVisi, i.fecIng, i.depeIng, i.motIng " +
                         "FROM ingreso i " +
                         "INNER JOIN visitante v ON i.docVisiIng = v.docvidi " +
                         "WHERE i.depeIng = ?";
            
            ps = objCon.con.prepareStatement(sql);
            ps.setString(1, this.dependencia);
            datos = ps.executeQuery();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al consultar dependencia: " + e);
        }
    }

    public void consultarPorFecha() {
        try {
            objCon.conectar();
            String sql = "SELECT i.codIng, v.docvidi, v.nomVisi, v.apreVisi, i.fecIng, i.depeIng, i.motIng " +
                         "FROM ingreso i " +
                         "INNER JOIN visitante v ON i.docVisiIng = v.docvidi " +
                         "WHERE DATE(i.fecIng) = ?";
            
            ps = objCon.con.prepareStatement(sql);
            ps.setString(1, this.fecha);
            datos = ps.executeQuery();
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error SQL al consultar fecha: " + e);
        }
    }

}
