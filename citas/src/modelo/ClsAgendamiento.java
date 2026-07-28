package modelo;

import controlador.Clsconexion;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class ClsAgendamiento {

    private String codAg;
    private String docApre;
    private String docprof;
    private String fechaAg;
    private String horaAg;
    private String motagenAg;

    public Clsconexion objCon = new Clsconexion();
    private ResultSet datos;
    public ResultSet datosConsecutivo;

    public String getCodAg() {
        return codAg;
    }

    public void setCodAg(String codAg) {
        this.codAg = codAg;
    }

    public String getDocApre() {
        return docApre;
    }

    public void setDocApre(String docApre) {
        this.docApre = docApre;
    }

    public String getDocprof() {
        return docprof;
    }

    public void setDocprof(String docprof) {
        this.docprof = docprof;
    }

    public String getFechaAg() {
        return fechaAg;
    }

    public void setFechaAg(String fechaAg) {
        this.fechaAg = fechaAg;
    }

    public String getHoraAg() {
        return horaAg;
    }

    public void setHoraAg(String horaAg) {
        this.horaAg = horaAg;
    }

    public String getMotagenAg() {
        return motagenAg;
    }

    public void setMotagenAg(String motagenAg) {
        this.motagenAg = motagenAg;
    }

    public Clsconexion getObjCon() {
        return objCon;
    }

    public void setObjCon(Clsconexion objCon) {
        this.objCon = objCon;
    }

    public ResultSet getDatos() {
        return datos;
    }

    public void setDatos(ResultSet datos) {
        this.datos = datos;
    }

    public ResultSet getDatosConsecutivo() {
        return datosConsecutivo;
    }

    public void setDatosConsecutivo(ResultSet datosConsecutivo) {
        this.datosConsecutivo = datosConsecutivo;
    }
public void consecutivo() {
        try {
            objCon.conectar();
            String sql = "SELECT COUNT(*) + 1 AS proximo FROM agendamiento";
            objCon.sql = objCon.con.prepareStatement(sql);
            datosConsecutivo = objCon.sql.executeQuery();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en consecutivo: " + e.getMessage());
        }
    }

    public void guardar() {
        try {
            objCon.conectar();
            String sql = "INSERT INTO agendamiento (codAg, docApre, docprof, fechaAg, horaAg, motagenAg) VALUES (?, ?, ?, ?, ?, ?)";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, codAg);
            objCon.sql.setString(2, docApre);
            objCon.sql.setString(3, docprof);
            objCon.sql.setString(4, fechaAg);
            objCon.sql.setString(5, horaAg);
            objCon.sql.setString(6, motagenAg);
            objCon.sql.executeUpdate();
            objCon.cerrar();
            JOptionPane.showMessageDialog(null, "Agendamiento registrado");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e.getMessage());
        }
    }

    public void buscar() {
        try {
            objCon.conectar();
            String sql = "SELECT * FROM agendamiento WHERE codAg = ?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, codAg);
            datos = objCon.sql.executeQuery();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e.getMessage());
        }
    }

    public void actualizar() {
        try {
            objCon.conectar();
            String sql = "UPDATE agendamiento SET docApre=?, docprof=?, fechaAg=?, horaAg=?, motagenAg=? WHERE codAg=?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, docApre);
            objCon.sql.setString(2, docprof);
            objCon.sql.setString(3, fechaAg);
            objCon.sql.setString(4, horaAg);
            objCon.sql.setString(5, motagenAg);
            objCon.sql.setString(6, codAg);
            objCon.sql.executeUpdate();
            objCon.cerrar();
            JOptionPane.showMessageDialog(null, "Registro actualizado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar: " + e.getMessage());
        }
    }

}