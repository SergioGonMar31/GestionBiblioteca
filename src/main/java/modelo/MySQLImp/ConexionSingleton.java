package modelo.MySQLImp;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionSingleton {

    private static ConexionSingleton instancia;
    private Connection conexion;

    private ConexionSingleton() {
        try {
            String url = null;
            String usuario = null;
            String password = null;

            this.conexion = DriverManager.getConnection(url, usuario, password);
            System.out.println("Conexión creada correctamente.");
        } catch (SQLException e) {
            throw new RuntimeException("Error al conectar con la base de datos", e);
        }
    }

    public static ConexionSingleton getInstance() {
        if(instancia == null){
            instancia = new ConexionSingleton();
        }
        return instancia;
    }

    public Connection getConexion() {
        return conexion;
    }
}
