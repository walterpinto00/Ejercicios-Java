/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import controlador.Clsconexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ClsIngreso {
//Delcarion de variables 
    private String doc;
    private String nomApell;
    private String codigo;
    private String depen;
    private String motiv;
     
Clsconexion con = new Clsconexion();
    PreparedStatement ps;
    ResultSet rs;

//Encapculacion
    public String getDoc() {
        return doc;
    }

    public void setDoc(String doc) {
        this.doc = doc;
    }

    public String getNomApell() {
        return nomApell;
    }

    public void setNomApell(String nomApell) {
        this.nomApell = nomApell;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDepen() {
        return depen;
    }

    public void setDepen(String depen) {
        this.depen = depen;
    }

    public String getMotiv() {
        return motiv;
    }

    public void setMotiv(String motiv) {
        this.motiv = motiv;
    }
//Metodos 
public void buscarVisitante() {
        try {
            con.conectar();
            String sql = "SELECT nomVisi, apreVisi FROM visitante WHERE docvidi = ?";
            ps = con.con.prepareStatement(sql);
            ps.setString(1, this.doc);
            rs = ps.executeQuery();
            if (rs.next()) {
                this.nomApell = rs.getString("nomVisi") + " " + rs.getString("apreVisi");
            } else {
                this.nomApell = null;
            }
            con.con.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    public void buscarPorCodigo() {
        try {
            con.conectar();
            String sql = "SELECT v.docvidi, v.nomVisi, v.apreVisi, i.depeIng, i.motIng " +
                         "FROM ingreso i INNER JOIN visitante v ON i.docVisiIng = v.docvidi " +
                         "WHERE i.codIng = ?";
            ps = con.con.prepareStatement(sql);
            ps.setString(1, this.codigo);
            rs = ps.executeQuery();
            if (rs.next()) {
                this.doc = rs.getString("docvidi");
                this.nomApell = rs.getString("nomVisi") + " " + rs.getString("apreVisi");
                this.depen = rs.getString("depeIng");
                this.motiv = rs.getString("motIng");
            } else {
                this.doc = null;
                this.nomApell = null;
            }
            con.con.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    public String consecutivo() {
        String nro = "1";
        try {
            con.conectar();
            String sql = "SELECT COALESCE(MAX(codIng), 0) + 1 AS nro FROM ingreso";
            ps = con.con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                nro = rs.getString("nro");
            }
            con.con.close();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
        return nro;
    }

    public String fecha() {
        Date f = new Date();
        SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        return df.format(f);
    }

    public boolean guardarIngreso(String fec, String dep, String mot) {
        try {
            con.conectar();
            String sql = "INSERT INTO ingreso (docVisiIng, fecIng, depeIng, motIng) VALUES (?, ?, ?, ?)";
            ps = con.con.prepareStatement(sql);
            ps.setString(1, this.doc);
            ps.setString(2, fec);
            ps.setString(3, dep);
            ps.setString(4, mot);
            int res = ps.executeUpdate();
            con.con.close();
            return res > 0;
        } catch (SQLException e) {
            System.err.println(e.getMessage());
            return false;
        }
    }
}
