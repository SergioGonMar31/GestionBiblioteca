package modelo.MySQLImp.DAO;

public class DAOFactory {
    public static AutorDAO getAutorDAO() {
        return new AutorDAOImpl();
    }

    public static LibroDAO getLibroDAO() {
        return new LibroDAOImpl();
    }
}
