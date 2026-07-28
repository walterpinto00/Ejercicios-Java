/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import Controlador.ClsConexion;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author walte
 */
public class ClsHistoriaClínica {
 public ClsConexion con = new ClsConexion();
    public ResultSet datosConsecutivo;
    public ResultSet datosAnimales;
    public ResultSet datosUsuarios;

    private String codigoHC;
    private String codigoAnimal;
    private String identificacionUsuario;
    private String procedimiento;
    private String fecha;
    private String observaciones;   

    public String getCodigoHC() {
        return codigoHC;
    }

    public void setCodigoHC(String codigoHC) {
        this.codigoHC = codigoHC;
    }

    public String getCodigoAnimal() {
        return codigoAnimal;
    }

    public void setCodigoAnimal(String codigoAnimal) {
        this.codigoAnimal = codigoAnimal;
    }

    public String getIdentificacionUsuario() {
        return identificacionUsuario;
    }

    public void setIdentificacionUsuario(String identificacionUsuario) {
        this.identificacionUsuario = identificacionUsuario;
    }

    public String getProcedimiento() {
        return procedimiento;
    }

    public void setProcedimiento(String procedimiento) {
        this.procedimiento = procedimiento;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

public void consecutivoHC() {
        try {
            con.conectar();
            String sql = "SELECT COUNT(*)+1 FROM historial_clinico";
            con.sql = con.con.prepareStatement(sql);
            con.sql.executeQuery();
            datosConsecutivo = con.sql.getResultSet();
        } catch (SQLException e) {
            System.err.println("Error consecutivo HC: " + e);
        }
    }

    public void cargarAnimales() {
        try {
            con.conectar();
            String sql = "SELECT codigo, nombre FROM animal";
            con.sql = con.con.prepareStatement(sql);
            con.sql.executeQuery();
            datosAnimales = con.sql.getResultSet();
        } catch (SQLException e) {
            System.err.println("Error cargando animales: " + e);
        }
    }

    public void cargarUsuarios() {
        try {
            con.conectar();
            String sql = "SELECT identificacion, nombre FROM usuario";
            con.sql = con.con.prepareStatement(sql);
            con.sql.executeQuery();
            datosUsuarios = con.sql.getResultSet();
        } catch (SQLException e) {
            System.err.println("Error cargando usuarios: " + e);
        }
    }

    public boolean guardarHistoria() {
        try {
            con.conectar();
            String sql = "INSERT INTO historial_clinico (codigo, codigo_animal, identificacion_usuario, diagnostico, tratamiento, medicamentos, fecha_visita, observaciones) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
            con.sql = con.con.prepareStatement(sql);
            con.sql.setString(1, codigoHC);
            con.sql.setString(2, codigoAnimal);
            con.sql.setString(3, identificacionUsuario);
            con.sql.setString(4, procedimiento); // Usamos procedimiento como diagnostico
            con.sql.setString(5, "General");     // Valor por defecto para tratamiento
            con.sql.setString(6, "Ver obs");     // Valor por defecto para medicamentos
            con.sql.setString(7, fecha);
            con.sql.setString(8, observaciones);
            
            con.sql.execute();
            con.cerrar();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al guardar HC: " + e);
            return false;
        }
    }
}
