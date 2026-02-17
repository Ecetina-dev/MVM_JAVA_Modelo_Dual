package MODELO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class ConsultasMateria extends Conexion {

    public DefaultTableModel listar() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Clave");
        modelo.addColumn("Nombre");
        modelo.addColumn("Créditos");
        modelo.addColumn("Horas/Semana");
        modelo.addColumn("Semestre");
        modelo.addColumn("ID Profesor");
        modelo.addColumn("Descripción");

        String sql = "SELECT * FROM materia";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Object[] fila = new Object[8];
                fila[0] = rs.getInt("id_materia");
                fila[1] = rs.getString("clave_materia");
                fila[2] = rs.getString("nombre_materia");
                fila[3] = rs.getInt("creditos");
                fila[4] = rs.getInt("horas_semana");
                fila[5] = rs.getInt("semestre");
                fila[6] = rs.getInt("id_profesor");
                fila[7] = rs.getString("descripcion");
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println(e);
        }
        return modelo;
    }

    public boolean registrar(Materia mat) {
        String sql = "INSERT INTO materia (clave_materia, nombre_materia, creditos, horas_semana, semestre, id_profesor, descripcion) VALUES (?,?,?,?,?,?,?)";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, mat.getClave());
            ps.setString(2, mat.getNombre());
            ps.setInt(3, mat.getCreditos());
            ps.setInt(4, mat.getHorasSemana());
            ps.setInt(5, mat.getSemestre());
            ps.setInt(6, mat.getIdProfesor()); // Llave foránea
            ps.setString(7, mat.getDescripcion());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        }
    }

    public boolean modificar(Materia mat) {
        String sql = "UPDATE materia SET clave_materia=?, nombre_materia=?, creditos=?, horas_semana=?, semestre=?, id_profesor=?, descripcion=? WHERE id_materia=?";
        
        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, mat.getClave());
            ps.setString(2, mat.getNombre());
            ps.setInt(3, mat.getCreditos());
            ps.setInt(4, mat.getHorasSemana());
            ps.setInt(5, mat.getSemestre());
            ps.setInt(6, mat.getIdProfesor());
            ps.setString(7, mat.getDescripcion());
            ps.setInt(8, mat.getId());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        }
    }

    public boolean eliminar(Materia mat) {
        String sql = "DELETE FROM materia WHERE id_materia=?";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, mat.getId());
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        }
    }

    public boolean buscar(Materia mat) {
        String sql = "SELECT * FROM materia WHERE clave_materia=?";

        try (Connection con = getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, mat.getClave());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    mat.setId(rs.getInt("id_materia"));
                    mat.setClave(rs.getString("clave_materia"));
                    mat.setNombre(rs.getString("nombre_materia"));
                    mat.setCreditos(rs.getInt("creditos"));
                    mat.setHorasSemana(rs.getInt("horas_semana"));
                    mat.setSemestre(rs.getInt("semestre"));
                    mat.setIdProfesor(rs.getInt("id_profesor"));
                    mat.setDescripcion(rs.getString("descripcion"));
                    return true;
                }
            }
            return false;
        } catch (SQLException e) {
            System.err.println(e);
            return false;
        }
    }
}
