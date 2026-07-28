package modelo;

import controlador.Clsconexion;
import java.sql.*;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class ClsAprendiz {

//Declaracion de variables
    Clsconexion objCon = new Clsconexion();
    public ResultSet datosApre;

    private String docApre;
    private String codGrupo;
    private String nomApre;
    private String apeApre;
    private String emaApre;
    private String proforApre;
    private String epsApre;
    private String telApre;
    private String conEmerApre;
    private String telConEmer;

//Encapculacionn
    public Clsconexion getObjCon() {
        return objCon;
    }

    public void setObjCon(Clsconexion objCon) {
        this.objCon = objCon;
    }

    public ResultSet getDatosApre() {
        return datosApre;
    }

    public void setDatosApre(ResultSet datosApre) {
        this.datosApre = datosApre;
    }

    public String getDocApre() {
        return docApre;
    }

    public void setDocApre(String docApre) {
        this.docApre = docApre;
    }

    public String getCodGrupo() {
        return codGrupo;
    }

    public void setCodGrupo(String codGrupo) {
        this.codGrupo = codGrupo;
    }

    public String getNomApre() {
        return nomApre;
    }

    public void setNomApre(String nomApre) {
        this.nomApre = nomApre;
    }

    public String getApeApre() {
        return apeApre;
    }

    public void setApeApre(String apeApre) {
        this.apeApre = apeApre;
    }

    public String getEmaApre() {
        return emaApre;
    }

    public void setEmaApre(String emaApre) {
        this.emaApre = emaApre;
    }

    public String getProforApre() {
        return proforApre;
    }

    public void setProforApre(String proforApre) {
        this.proforApre = proforApre;
    }

    public String getEpsApre() {
        return epsApre;
    }

    public void setEpsApre(String epsApre) {
        this.epsApre = epsApre;
    }

    public String getTelApre() {
        return telApre;
    }

    public void setTelApre(String telApre) {
        this.telApre = telApre;
    }

    public String getConEmerApre() {
        return conEmerApre;
    }

    public void setConEmerApre(String conEmerApre) {
        this.conEmerApre = conEmerApre;
    }

    public String getTelConEmer() {
        return telConEmer;
    }


//Metodos

public void cargarGrupos() {
        try {
            objCon.conectar();
            String sql = "SELECT codGrupo FROM grupo";
            objCon.sql = objCon.con.prepareStatement(sql);
            datosApre = objCon.sql.executeQuery();
        } catch (SQLException e) {
            System.out.println("Error: " + e);
        }
    }


    public void guardar() {
    try {
        objCon.conectar();
        String sql = "INSERT INTO aprendiz VALUES (?,?,?,?,?,?,?,?,?,?,?)";
        
        objCon.sql = objCon.con.prepareStatement(sql);
        
        objCon.sql.setString(1, docApre);
        objCon.sql.setString(2, codGrupo);
        objCon.sql.setString(3, nomApre);
        objCon.sql.setString(4, apeApre);
        objCon.sql.setString(5, emaApre);
        objCon.sql.setString(6, codGrupo); 
        objCon.sql.setString(7, proforApre);
        objCon.sql.setString(8, epsApre);
        objCon.sql.setString(9, telApre);
        objCon.sql.setString(10, conEmerApre);
        objCon.sql.setString(11, telConEmer);
        
        objCon.sql.executeUpdate();
        JOptionPane.showMessageDialog(null, "Guardado");
        objCon.cerrar();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error: " + e);
    }
}

    public void buscar() {
        try {
            objCon.conectar();
            String sql = "SELECT * FROM aprendiz WHERE docApre = ?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, docApre);
            datosApre = objCon.sql.executeQuery();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
public void setTelConEmer(String telConEmer) {
    this.telConEmer = telConEmer;
}
public void actualizar() {
        try {
            objCon.conectar();
            String sql = "UPDATE aprendiz SET codgrupo=?, nomapre=?, apeapre=?, emaapre=?, grupapre=?, proforapre=?, epsapre=?, telapre=?, conemerapre=?, telconemerapre=? WHERE docapre=?";
            
            objCon.sql = objCon.con.prepareStatement(sql);
            
            objCon.sql.setString(1, codGrupo);
            objCon.sql.setString(2, nomApre);
            objCon.sql.setString(3, apeApre);
            objCon.sql.setString(4, emaApre);
            objCon.sql.setString(5, codGrupo); 
            objCon.sql.setString(6, proforApre);
            objCon.sql.setString(7, epsApre);
            objCon.sql.setString(8, telApre);
            objCon.sql.setString(9, conEmerApre);
            objCon.sql.setString(10, telConEmer);
            objCon.sql.setString(11, docApre); 
            
            objCon.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro Actualizado");
            objCon.cerrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }

    public void eliminar() {
        try {
            objCon.conectar();
            String sql = "DELETE FROM aprendiz WHERE docapre = ?";
            
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, docApre);
            
            objCon.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Registro Eliminado");
            objCon.cerrar();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
    }
}