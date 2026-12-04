package modelo.MySQLImp.DAO;

import modelo.MySQLImp.ConexionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TablasImp {
    public static void inicializarTablas() {
        String sqlAutor = """
                CREATE TABLE IF NOT EXISTS autores(
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL,
                    pais VARCHAR(50) NOT NULL,
                    UNIQUE KEY uk_autor_nombre_pais (nombre, pais)
                );
                """;

        String sqlLibro = """
                CREATE TABLE IF NOT EXISTS libros(
                    isbn VARCHAR(20) PRIMARY KEY,
                    titulo VARCHAR(200) NOT NULL,
                    anyo_publicacion INT,
                    id_autor INT,
                    FOREIGN KEY(id_autor) REFERENCES autores(id)
                );
                """;

        Connection con = ConexionSingleton.getInstance().getConexion();

        try (PreparedStatement psAutor = con.prepareStatement(sqlAutor);
             PreparedStatement psLibro = con.prepareStatement(sqlLibro)) {
            psAutor.executeUpdate();
            psLibro.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al crear las tablas: " + e.getMessage());
        }
    }
}
