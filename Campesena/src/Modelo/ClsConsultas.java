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
public class ClsConsultas {
public ClsConexion con = new ClsConexion();
public ResultSet datosAnimales;

    public void cargarAnimales() {
        try {
            con.conectar();
            String sql = "SELECT codigo, nombre FROM animal";
            con.sql = con.con.prepareStatement(sql);
            con.sql.executeQuery();
            datosAnimales = con.sql.getResultSet();
        } catch (SQLException e) {
            System.err.println("Error: " + e);
        }
    }

    public ResultSet buscarHistorias(String tipoBusqueda, String param1, String param2) {
        try {
            con.conectar();
            String sql = "";

            if (tipoBusqueda.equals("Procedimiento")) {
                // Guía: Código y nombre animal, fecha, nombre usuario y observaciones
                sql = "SELECT a.codigo, a.nombre, h.fecha_visita, u.nombre AS veterinario, h.observaciones " +
                      "FROM historial_clinico h, animal a, usuario u " +
                      "WHERE h.codigo_animal = a.codigo " +
                      "AND h.identificacion_usuario = u.identificacion " +
                      "AND h.diagnostico = ?";
                con.sql = con.con.prepareStatement(sql);
                con.sql.setString(1, param1);

            } else if (tipoBusqueda.equals("Animal")) {
                // Guía: Procedimientos, observaciones, fechas y nombre usuario
                sql = "SELECT h.diagnostico, h.observaciones, h.fecha_visita, u.nombre AS veterinario " +
                      "FROM historial_clinico h, usuario u " +
                      "WHERE h.identificacion_usuario = u.identificacion " +
                      "AND h.codigo_animal = ?";
                con.sql = con.con.prepareStatement(sql);
                con.sql.setString(1, param1);

            } else if (tipoBusqueda.equals("Usuario")) {
                // Guía: Usuario que más ha realizado procedimientos
                sql = "SELECT u.identificacion, u.nombre, u.direccion, u.telefono, COUNT(*) AS total " +
                      "FROM usuario u, historial_clinico h " +
                      "WHERE u.identificacion = h.identificacion_usuario " +
                      "GROUP BY u.identificacion " +
                      "ORDER BY total DESC LIMIT 1";
                con.sql = con.con.prepareStatement(sql);

            } else if (tipoBusqueda.equals("Fechas")) {
                // Guía: Nombre y código animal, procedimiento, fecha, nombre usuario y observación
                sql = "SELECT a.nombre, a.codigo, h.diagnostico, h.fecha_visita, u.nombre AS veterinario, h.observaciones " +
                      "FROM historial_clinico h, animal a, usuario u " +
                      "WHERE h.codigo_animal = a.codigo " +
                      "AND h.identificacion_usuario = u.identificacion " +
                      "AND h.fecha_visita BETWEEN ? AND ?";
                con.sql = con.con.prepareStatement(sql);
                con.sql.setString(1, param1);
                con.sql.setString(2, param2);
            }

            return con.sql.executeQuery();
        } catch (SQLException e) {
            System.err.println("Error en consulta: " + e);
            return null;
        }
    }
}