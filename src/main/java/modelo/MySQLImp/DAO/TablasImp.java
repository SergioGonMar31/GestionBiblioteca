package modelo.MySQLImp.DAO;

import modelo.MySQLImp.ConexionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class TablasImp {
    public static void inicializarTablas() {
        String sqlAutor = """
                CREATE TABLE IF NOT EXISTS autor(
                    idAutor INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL,
                    pais VARCHAR(50)
                );
                """;

        String sqlLibro = """
                CREATE TABLE IF NOT EXISTS libro(
                    isbn VARCHAR(20) PRIMARY KEY,
                    titulo VARCHAR(200) NOT NULL,
                    anyoPublicacion INT,
                    idAutor INT,
                    FOREIGN KEY(idAutor) REFERENCES autor(idAutor)
                );
                """;

        try (Connection con = ConexionSingleton.getInstance().getConexion()){
            PreparedStatement psAutor = con.prepareStatement(sqlAutor);
            PreparedStatement psLibro = con.prepareStatement(sqlLibro);
            psAutor.executeUpdate();
            psLibro.executeUpdate();
        }catch (SQLException e){
            System.err.println("Error al crear las tablas");
        }
    }
}
