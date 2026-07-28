/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author sena cset
 */
public class Clsconexion {
  //Declaracion de variables 
    public PreparedStatement sql;
    public Connection con;

    public void conectar() {
        String db = "jdbc:mysql://localhost:3306/citas";
        String usuario = "root";
        String password = "1234";
        try {
            String controlador = "com.mysql.cj.jdbc.Driver";
            Class.forName(controlador);

            con = DriverManager.getConnection(db, usuario, password);
            JOptionPane.showMessageDialog(null, "Conexión exitosa");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al conectar: " + e);
        }
    }


public void cerrar() {
        try {
            con.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al cerrar la conexión: " + e);
        }
    }
}  

