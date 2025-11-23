package modelo;

import DBCon.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MetodosCRUD {

    private DBConnection db = new DBConnection();
    
    private void cerrarRecursos(Connection con, PreparedStatement ps, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
            if (con != null) con.close();
        } catch (SQLException e) {
            System.err.println("Error al cerrar recursos: " + e.getMessage());
        }
    }

    public boolean insertarContacto(UsrAgenda usuario) {
        String querySQL = "INSERT INTO agenda (fname, lname, email, telefono) VALUES (?, ?, ?, ?)";
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = db.conectar();
            ps = con.prepareStatement(querySQL);
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getEmail());
            ps.setString(4, usuario.getTelefono());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al insertar contacto: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(con, ps, null);
        }
    }

    public List<UsrAgenda> obtenerTodosLosContactos() {
        List<UsrAgenda> contactos = new ArrayList<>();
        String querySQL = "SELECT id, fname, lname, email, telefono FROM agenda";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = db.conectar();
            ps = con.prepareStatement(querySQL);
            rs = ps.executeQuery();

            while (rs.next()) {
                UsrAgenda usuario = new UsrAgenda();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("fname"));
                usuario.setApellido(rs.getString("lname"));
                usuario.setEmail(rs.getString("email"));
                usuario.setTelefono(rs.getString("telefono"));
                contactos.add(usuario);
            }
        } catch (SQLException e) {
            System.err.println("Error al leer contactos: " + e.getMessage());
        } finally {
            cerrarRecursos(con, ps, rs);
        }
        return contactos;
    }
    
    public UsrAgenda obtenerContactoPorId(int id) {
        UsrAgenda usuario = null;
        String querySQL = "SELECT id, fname, lname, email, telefono FROM agenda WHERE id = ?";
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = db.conectar();
            ps = con.prepareStatement(querySQL);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new UsrAgenda();
                usuario.setId(rs.getInt("id"));
                usuario.setNombre(rs.getString("fname"));
                usuario.setApellido(rs.getString("lname"));
                usuario.setEmail(rs.getString("email"));
                usuario.setTelefono(rs.getString("telefono"));
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar contacto por ID: " + e.getMessage());
        } finally {
            cerrarRecursos(con, ps, rs);
        }
        return usuario;
    }

    public boolean actualizarContacto(UsrAgenda usuario) {
        String querySQL = "UPDATE agenda SET fname=?, lname=?, email=?, telefono=? WHERE id=?";
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = db.conectar();
            ps = con.prepareStatement(querySQL);
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellido());
            ps.setString(3, usuario.getEmail());
            ps.setString(4, usuario.getTelefono());
            ps.setInt(5, usuario.getId());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al actualizar contacto: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(con, ps, null);
        }
    }

    public boolean eliminarContacto(int id) {
        String querySQL = "DELETE FROM agenda WHERE id = ?";
        Connection con = null;
        PreparedStatement ps = null;

        try {
            con = db.conectar();
            ps = con.prepareStatement(querySQL);
            ps.setInt(1, id);

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar contacto: " + e.getMessage());
            return false;
        } finally {
            cerrarRecursos(con, ps, null);
        }
    }
}
