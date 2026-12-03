package modelo.MySQLImp.DAO;

import modelo.Autor;
import modelo.Libro;
import modelo.MySQLImp.ConexionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class LibroDAOImpl implements LibroDAO {
    @Override
    public void create(Libro libro) {
        String sql = "INSERT IGNORE INTO libros (isbn, titulo, anyo_publicacion, id_autor) VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionSingleton.getInstance().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getIsbn());
            ps.setString(2, libro.getTitulo());
            ps.setInt(3, libro.getAnyoPublicacion());
            ps.setInt(4, libro.getAutor().getIdAutor());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("ERROR!! No se pudo insertar el libro '" + libro.getTitulo() + "': " + e.getMessage());
        }
    }

    @Override
    public Libro read(String isbn) {
        String sql = "SELECT l.isbn, l.titulo, l.anyo_publicacion, "
                + "       a.id, a.nombre, a.pais "
                + "FROM libros l "
                + "JOIN autores a ON l.id_autor = a.id "
                + "WHERE l.isbn = ?";

        try (Connection con = ConexionSingleton.getInstance().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, isbn);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Autor autor = new Autor(rs.getString("nombre"), rs.getString("pais"));
                    return new Libro(rs.getString("isbn"),
                            rs.getString("titulo"),
                            rs.getInt("anyo_publicacion"),
                            autor);
                }
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! leyendo el libro: " + e.getMessage());
        }
        return null;
    }

    @Override
    public ArrayList<Libro> read() {
        String sql = "SELECT l.isbn, l.titulo, l.anyo_publicacion, "
                + "       a.id, a.nombre, a.pais "
                + "FROM libros l "
                + "JOIN autores a ON l.id_autor = a.id";

        ArrayList<Libro> libros = new ArrayList<>();

        try (Connection con = ConexionSingleton.getInstance().getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Autor autor = new Autor(rs.getString("nombre"), rs.getString("pais"));
                Libro libro = new Libro(
                        rs.getString("isbn"),
                        rs.getString("titulo"),
                        rs.getInt("anyo_publicacion"),
                        autor
                );
                libros.add(libro);
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! leyendo la lista de libros: " + e.getMessage());
        }
        return libros;
    }

    @Override
    public void update(Libro libro) {
        String sql = "UPDATE libros SET titulo = ?, anyo_publicacion = ?, id_autor = ? WHERE isbn = ?";

        try (Connection con = ConexionSingleton.getInstance().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, libro.getTitulo());
            ps.setInt(2, libro.getAnyoPublicacion());
            ps.setInt(3, libro.getAutor().getIdAutor());
            ps.setString(4, libro.getIsbn());

            int filas = ps.executeUpdate();
            if (filas == 0) {
                System.out.println("No existe ningún libro con ISBN " + libro.getIsbn());
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! actualizando el libro: " + e.getMessage());
        }
    }

    @Override
    public void delete(String isbn) {
        String sql = "DELETE FROM libros WHERE isbn = ?";

        try (Connection con = ConexionSingleton.getInstance().getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, isbn);

            int filas = ps.executeUpdate();
            if (filas == 0) {
                System.out.println("No existe ningún libro con ISBN " + isbn);
            }

        } catch (SQLException e) {
            System.out.println("ERROR!! borrando el libro: " + e.getMessage());
        }
    }
}
