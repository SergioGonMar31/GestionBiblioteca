package modelo.MySQLImp.DAO;

import modelo.Autor;
import modelo.MySQLImp.ConexionSingleton;

import java.sql.*;
import java.util.ArrayList;

public class AutorDAOImpl implements AutorDAO{
    @Override
    public void create(Autor autor) {
        String sql = "INSERT INTO autores (nombre, pais) VALUES (?, ?) ON DUPLICATE KEY UPDATE id = LAST_INSERT_ID(id)";
        Connection con = ConexionSingleton.getInstance().getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getPais());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    autor.setIdAutor(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.out.println("ERROR!! No se pudo insertar '" + autor.getNombre() + "': " + e.getMessage());
        }
    }

    @Override
    public Autor read(int idAutor) {
        String sql = "SELECT id, nombre, pais FROM autores WHERE id = ?";
        Connection con = ConexionSingleton.getInstance().getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idAutor);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Autor(rs.getString("nombre"), rs.getString("pais"));
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! leyendo la BD: " + e.getMessage());
        }
        return null;
    }

    @Override
    public ArrayList<Autor> read() {
        ArrayList<Autor> autores = new ArrayList<>();
        String sql = "SELECT id, nombre, pais FROM autores ORDER BY id";
        Connection con = ConexionSingleton.getInstance().getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Autor autor = new Autor(rs.getString("nombre"), rs.getString("pais"));
                autor.setIdAutor(rs.getInt("id"));
                autores.add(autor);
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! leyendo la BD: " + e.getMessage());
        }
        return autores;
    }

    @Override
    public void update(Autor autor) {
        String sql = "UPDATE autores SET nombre = ?, pais = ? WHERE id = ?";
        Connection con = ConexionSingleton.getInstance().getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, autor.getNombre());
            ps.setString(2, autor.getPais());
            ps.setInt(3, autor.getIdAutor());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                System.out.println("No existe ningún autor con id " + autor.getIdAutor());
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! actualizando el autor: " + e.getMessage());
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM autores WHERE id = ?";
        Connection con = ConexionSingleton.getInstance().getConexion();
        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                System.out.println("No existe ningún autor con id " + id);
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! borrando el autor: " + e.getMessage());
        }
    }
}
