package modelo.MySQLImp.DAO;

import modelo.Libro;

import java.util.ArrayList;

public interface LibroDAO {
    void create(Libro libro);
    Libro read(String isbn);
    ArrayList<Libro> read();
    void update(Libro libro);
    void delete(String isbn);
}
