/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Controlador.ClsConexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author walte
 */
public class ClsRegistroAnimal {


   
public ResultSet datosConsecutivo;
public ClsConexion con = new ClsConexion();


   private String codigo;
    private String categoria;
    private String raza;
    private String nombre;

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getRaza() {
        return raza;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
public void consecutivo() {
    try {
        con.conectar();
        String sql = "select count(*)+1 from animal ";
        con.sql = con.con.prepareStatement(sql);
        con.sql.executeQuery();
        datosConsecutivo = con.sql.getResultSet();
    } catch (java.sql.SQLException e) {
        javax.swing.JOptionPane.showMessageDialog(null, "Error SQL al generar consecutivo: " + e);
    }
}
public boolean guardarAnimal() {
    try {
        con.conectar();
        String sql = "INSERT INTO animal (codigo, categoria, raza, nombre, color, tamaño, genero) VALUES (?, ?, ?, ?, ?, ?, ?)";
        con.sql = con.con.prepareStatement(sql);
        
        con.sql.setString(1, codigo);
        con.sql.setString(2, categoria);
        con.sql.setString(3, raza);
        con.sql.setString(4, nombre);
        con.sql.setString(5, "Blanco");
        con.sql.setDouble(6, 0.0);
        con.sql.setString(7, "Masculino");
        
        con.sql.execute();
        con.cerrar();
        return true;
    } catch (java.sql.SQLException e) {
        System.err.println(e.getMessage());
        return false;
    }
}

    public void editarAnimal() {
        try {
            con.conectar();
            String sql = "UPDATE animal SET categoria=?, raza=?, nombre=? WHERE codigo=?";
            PreparedStatement ps = con.con.prepareStatement(sql);
            ps.setString(1, categoria);
            ps.setString(2, raza);
            ps.setString(3, nombre);
            ps.setString(4, codigo);
            ps.executeUpdate();
            con.cerrar();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }

    public void eliminarAnimal() {
        try {
            con.conectar();
            String sql = "DELETE FROM animal WHERE codigo=?";
            PreparedStatement ps = con.con.prepareStatement(sql);
            ps.setString(1, codigo);
            ps.executeUpdate();
            con.cerrar();
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }
    }
}




