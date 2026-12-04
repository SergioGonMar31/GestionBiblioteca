package modelo.MySQLImp.DAO;

import modelo.Autor;
import modelo.Libro;

public class BibliotecaFacade {
    private AutorDAO autorDAO;
    private LibroDAO libroDAO;

    public BibliotecaFacade(AutorDAO autorDAO, LibroDAO libroDAO) {
        this.autorDAO = autorDAO;
        this.libroDAO = libroDAO;
    }

    public void registrarLibroCompleto(Libro libro, Autor autor) {
        autorDAO.create(autor);
        libro.setAutor(autor);
        libroDAO.create(libro);
    }
}
