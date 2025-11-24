package Datos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    PreparedStatement ps;
    ResultSet rs;
    Connection con;
    Enlace conectar = new Enlace();

    public List<Paciente> listar() {
        List<Paciente> datos = new ArrayList<>();
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement("SELECT * FROM Paciente");
            rs = ps.executeQuery();
            while (rs.next()) {
                Paciente pac = new Paciente();
                pac.setId_paciente(rs.getInt(1));
                pac.setNombre(rs.getString(2));
                pac.setEdad(rs.getInt(3)); // CORREGIDO
                pac.setId_doctor(rs.getInt(4));
                datos.add(pac);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return datos;
    }

    public boolean insertar(Paciente pac) {

        String sql = "INSERT INTO Paciente (nombre, edad, idDoctor) VALUES (?, ?, ?)";

        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);

            ps.setString(1, pac.getNombre());
            ps.setInt(2, pac.getEdad());
            ps.setInt(3, pac.getId_doctor());

            int r = ps.executeUpdate();
            return r == 1;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id_paciente) {
        String sql = "DELETE FROM Paciente WHERE id_paciente = ?";
        try {
            con = conectar.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id_paciente);
            return ps.executeUpdate() == 1;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public Doctor obtenerDoctorPorPaciente(int id_paciente) {
    Doctor doc = null;

    String sql = "SELECT d.id_doctor, d.nombre, d.apellido, d.especialidad "
               + "FROM Paciente p "
               + "JOIN Doctor d ON p.id_doctor = d.id_doctor "
               + "WHERE p.id_paciente = ?";

    try {
        con = conectar.getConnection();
        ps = con.prepareStatement(sql);
        ps.setInt(1, id_paciente);
        rs = ps.executeQuery();

        if (rs.next()) {
            doc = new Doctor();
            doc.setId_doctor(rs.getInt("id_doctor"));
            doc.setNombre(rs.getString("nombre"));
            doc.setApellido(rs.getString("apellido"));
            doc.setEspecialidad(rs.getString("especialidad"));
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return doc;
}
}
