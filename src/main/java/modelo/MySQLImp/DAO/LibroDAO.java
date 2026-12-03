package modelo.MySQLImp.DAO;

import modelo.Libro;

public interface LibroDAO {
    void create(Libro libro);
    Libro read(String isbn);
    void update(Libro libro);
    void delete(String isbn);
}
