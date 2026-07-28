package modelo;

import controlador.Clsconexion;
import java.sql.*;
import javax.swing.JOptionPane;

public class ClsGrupo {

    private Clsconexion objCon = new Clsconexion();
    public ResultSet datosGrupo;

    private String codGrupo;
    private String nomGrupo;
    private String fechainiGrupo;
    private String fechafinGrupo;
    private String ambGrupo;
    private String inslidGrupo;
    private String jornGrupo;

    public Clsconexion getObjCon() {
        return objCon;
    }

    public void setObjCon(Clsconexion objCon) {
        this.objCon = objCon;
    }

    public ResultSet getDatosGrupo() {
        return datosGrupo;
    }

    public void setDatosGrupo(ResultSet datosGrupo) {
        this.datosGrupo = datosGrupo;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getNomGrupo() {
        return nomGrupo;
    }

    public void setNomGrupo(String nomGrupo) {
        this.nomGrupo = nomGrupo;
    }

    public String getFechainiGrupo() {
        return fechainiGrupo;
    }

    public void setFechainiGrupo(String fechainiGrupo) {
        this.fechainiGrupo = fechainiGrupo;
    }

    public String getFechafinGrupo() {
        return fechafinGrupo;
    }

    public void setFechafinGrupo(String fechafinGrupo) {
        this.fechafinGrupo = fechafinGrupo;
    }

    public String getAmbGrupo() {
        return ambGrupo;
    }

    public void setAmbGrupo(String ambGrupo) {
        this.ambGrupo = ambGrupo;
    }

    public String getInslidGrupo() {
        return inslidGrupo;
    }

    public void setInslidGrupo(String inslidGrupo) {
        this.inslidGrupo = inslidGrupo;
    }

    public String getJornGrupo() {
        return jornGrupo;
    }

    public void setJornGrupo(String jornGrupo) {
        this.jornGrupo = jornGrupo;
    }
public void guardar() {
    try {
        objCon.conectar();
        String sql = "INSERT INTO grupo (codgrupo, nomgrupo, fehainigrupo, fechafingrupo, ambgrupo, inslidgrupo, jorngrupo) VALUES (?,?,?,?,?,?,?)";
        objCon.sql = objCon.con.prepareStatement(sql);
        objCon.sql.setString(1, getCodGrupo());
        objCon.sql.setString(2, getNomGrupo());
        objCon.sql.setString(3, getFechainiGrupo());
        objCon.sql.setString(4, getFechafinGrupo());
        objCon.sql.setString(5, getAmbGrupo());
        objCon.sql.setString(6, getInslidGrupo());
        objCon.sql.setString(7, getJornGrupo());
        objCon.sql.executeUpdate();
        JOptionPane.showMessageDialog(null, "Grupo guardado correctamente");
        objCon.cerrar();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
    }
}

public void buscar() {
    try {
        objCon.conectar();
        String sql = "SELECT * FROM grupo WHERE codgrupo = ?";
        objCon.sql = objCon.con.prepareStatement(sql);
        objCon.sql.setString(1, getCodGrupo());
        datosGrupo = objCon.sql.executeQuery();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al buscar: " + e);
    }
}

    public void actualizar() {
    try {
        objCon.conectar();
       
        String sql = "UPDATE grupo SET nomgrupo=?, fehainigrupo=?, fechafingrupo=?, ambgrupo=?, inslidgrupo=?, jorngrupo=? WHERE codgrupo=?";
        objCon.sql = objCon.con.prepareStatement(sql);
        
        objCon.sql.setString(1, nomGrupo);
        objCon.sql.setString(2, fechainiGrupo);
        objCon.sql.setString(3, fechafinGrupo);
        objCon.sql.setString(4, ambGrupo);
        objCon.sql.setString(5, inslidGrupo);
        objCon.sql.setString(6, jornGrupo);
        objCon.sql.setString(7, codGrupo);
        
        objCon.sql.executeUpdate();
        JOptionPane.showMessageDialog(null, "Registro actualizado con éxito");
        objCon.cerrar();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
    }
}

    public void eliminar() {
        try {
            objCon.conectar();
            String sql = "DELETE FROM grupo WHERE codGrupo = ?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, codGrupo);
            objCon.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Grupo eliminado correctamente");
            objCon.cerrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }

}