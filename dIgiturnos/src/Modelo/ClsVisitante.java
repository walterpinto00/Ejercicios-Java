/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import controlador.Clsconexion;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author sena cset
 */
public class ClsVisitante {


   
    private String docu;
    private String nom;
    private String apell;
    private String tel;
    private String ema;

//Declaracion de variables
    public Clsconexion objCon = new Clsconexion();

//ENCAPCULACION

    public String getDocu() {
        return docu;
    }

    public void setDocu(String docu) {
        this.docu = docu;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getApell() {
        return apell;
    }

    public void setApell(String apell) {
        this.apell = apell;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEma() {
        return ema;
    }

    public void setEma(String ema) {
        this.ema = ema;
    }

    public Clsconexion getObjCon() {
        return objCon;
    }

    public void setObjCon(Clsconexion objCon) {
        this.objCon = objCon;
    }

//Metodos


 public void guardar() {
        try {
            objCon.conectar();
            String sql = "INSERT INTO visitante (docvidi, nomVisi, apreVisi, telvisi, emaVisi) VALUES (?,?,?,?,?)";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, getDocu());
            objCon.sql.setString(2, getNom());
            objCon.sql.setString(3, getApell());
            objCon.sql.setString(4, getTel());
            objCon.sql.setString(5, getEma());
            objCon.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Visitante registrado");
            objCon.con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
        }
    }

    public void buscar() {
        try {
            objCon.conectar();
            String sql = "SELECT * FROM visitante WHERE docvidi = ?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, this.docu);
            ResultSet rs = objCon.sql.executeQuery();
            if (rs.next()) {
                this.nom = rs.getString("nomVisi");
                this.apell = rs.getString("apreVisi");
                this.tel = rs.getString("telvisi");
                this.ema = rs.getString("emaVisi");
            } else {
                this.nom = null;
                JOptionPane.showMessageDialog(null, "No existe");
            }
            objCon.con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void actualizar() {
        try {
            objCon.conectar();
            String sql = "UPDATE visitante SET nomVisi=?, apreVisi=?, telvisi=?, emaVisi=? WHERE docvidi=?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, getNom());
            objCon.sql.setString(2, getApell());
            objCon.sql.setString(3, getTel());
            objCon.sql.setString(4, getEma());
            objCon.sql.setString(5, getDocu());
            objCon.sql.executeUpdate();
            JOptionPane.showMessageDialog(null, "Actualizado");
            objCon.con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }
}