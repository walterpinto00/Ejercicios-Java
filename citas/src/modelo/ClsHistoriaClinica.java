package modelo;

import controlador.Clsconexion;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class ClsHistoriaClinica {

    private String codigoHistoria;
    private String fechaAtencion;
    private String docApre;
    private String descCita;
    private String obserCita;
    private String medicamentos;
    private String codigoAgen;

    public Clsconexion objCon = new Clsconexion();
    public ResultSet datos;
    public ResultSet datosConsecutivo;

    public String getCodigoHistoria() {
        return codigoHistoria;
    }

    public void setCodigoHistoria(String codigoHistoria) {
        this.codigoHistoria = codigoHistoria;
    }

    public String getFechaAtencion() {
        return fechaAtencion;
    }

    public void setFechaAtencion(String fechaAtencion) {
        this.fechaAtencion = fechaAtencion;
    }

    public String getDocApre() {
        return docApre;
    }

    public void setDocApre(String docApre) {
        this.docApre = docApre;
    }

    public String getDescCita() {
        return descCita;
    }

    public void setDescCita(String descCita) {
        this.descCita = descCita;
    }

    public String getObserCita() {
        return obserCita;
    }

    public void setObserCita(String obserCita) {
        this.obserCita = obserCita;
    }

    public String getMedicamentos() {
        return medicamentos;
    }

    public void setMedicamentos(String medicamentos) {
        this.medicamentos = medicamentos;
    }

    public String getCodigoAgen() {
        return codigoAgen;
    }

    public void setCodigoAgen(String codigoAgen) {
        this.codigoAgen = codigoAgen;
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
            String sql = "SELECT COUNT(*) + 1 FROM historiaclinica";
            objCon.sql = objCon.con.prepareStatement(sql);
            datosConsecutivo = objCon.sql.executeQuery();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error consecutivo: " + e);
        }
    }

    public void guardar() {
        try {
            objCon.conectar();
            String sql = "INSERT INTO historiaclinica VALUES (?, ?, ?, ?, ?, ?, ?)";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, codigoHistoria);
            objCon.sql.setString(2, fechaAtencion);
            objCon.sql.setString(3, docApre);
            objCon.sql.setString(4, descCita);
            objCon.sql.setString(5, obserCita);
            objCon.sql.setString(6, medicamentos);
            objCon.sql.setString(7, codigoAgen);
            objCon.sql.executeUpdate();
            objCon.cerrar();
            JOptionPane.showMessageDialog(null, "Historia Clínica Guardada");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al guardar: " + e);
        }
    }

    public void consultarHistorias() {
        try {
            objCon.conectar();
            String sql = "SELECT a.nomApre, a.apeApre, ag.fechaAg, ag.horaAg, h.descCita, h.obserCita, h.medicamentos " +
                         "FROM aprendiz a, agendamiento ag, historiaclinica h " +
                         "WHERE a.docApre = h.docApre AND ag.codAg = h.codAgen AND h.docApre = ?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, docApre);
            datos = objCon.sql.executeQuery();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error en reporte: " + e);
        }
    }

    public void buscar() {
        try {
            objCon.conectar();
            String sql = "SELECT * FROM historiaclinica WHERE codHistoria = ?";
            objCon.sql = objCon.con.prepareStatement(sql);
            objCon.sql.setString(1, codigoHistoria);
            datos = objCon.sql.executeQuery();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + e);
        }
    }
}