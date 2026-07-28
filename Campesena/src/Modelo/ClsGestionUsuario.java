/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Controlador.ClsConexion;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author sena cset
 */
public class ClsGestionUsuario {
   
//Declaraciom de variables
ClsConexion objCon = new ClsConexion();
    public ResultSet datos;
    private PreparedStatement ps;
    private Statement st;




    private String tipoIde;
    private String identificacion;
    private String nombre;
    private String direccion;
    private String telefono;
    private String rol;
    private String contrasena;

    public String getTipoIde() {
        return tipoIde;
    }

    public void setTipoIde(String tipoIde) {
        this.tipoIde = tipoIde;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

public void guardarUsuario() {
        try {
            objCon.conectar();
            String sql = "INSERT INTO usuario (tipo_identificacion, identificacion, nombre, direccion, telefono, id_rol, password) VALUES (?,?,?,?,?,?,?)";
            ps = objCon.con.prepareStatement(sql);
            ps.setString(1, tipoIde);
            ps.setString(2, identificacion);
            ps.setString(3, nombre);
            ps.setString(4, direccion);
            ps.setString(5, telefono);
            ps.setString(6, rol);
            ps.setString(7, contrasena);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuario registrado correctamente.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
        }
    }

    public void consultarUsuarios() {
    try {
        objCon.conectar();
        String sql = "SELECT * FROM usuario";
        st = objCon.con.createStatement();
        datos = st.executeQuery(sql);
    } catch (SQLException e) {
        System.out.println("Error al consultar: " + e.getMessage());
    }
}

    public void editarUsuario() {
        try {
            objCon.conectar();
            String sql = "UPDATE usuario SET tipo_identificacion=?, nombre=?, direccion=?, telefono=?, id_rol=?, password=? WHERE identificacion=?";
            ps = objCon.con.prepareStatement(sql);
            ps.setString(1, tipoIde);
            ps.setString(2, nombre);
            ps.setString(3, direccion);
            ps.setString(4, telefono);
            ps.setString(5, rol);
            ps.setString(6, contrasena);
            ps.setString(7, identificacion);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Información actualizada correctamente.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al editar: " + e.getMessage());
        }
    }

    public void eliminarUsuario() {
        try {
            objCon.conectar();
            String sql = "DELETE FROM usuario WHERE identificacion = ?";
            ps = objCon.con.prepareStatement(sql);
            ps.setString(1, identificacion);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(null, "Usuario eliminado de la base de datos.");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }
}