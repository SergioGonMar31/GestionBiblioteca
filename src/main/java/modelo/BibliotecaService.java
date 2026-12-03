package modelo;

import modelo.MySQLImp.DAO.AutorDAOImpl;
import modelo.MySQLImp.DAO.BibliotecaFacade;
import modelo.MySQLImp.DAO.DAOFactory;
import modelo.MySQLImp.DAO.LibroDAOImpl;

import java.util.ArrayList;

public class BibliotecaService {
    public static void bibliotecaService(String ruta){
        ArrayList<Libro> libros = ImporterCsv.leerCsvLibros(ruta);
        ArrayList<Autor> autores = ImporterCsv.leerCsvAutores(ruta);
        BibliotecaFacade bf = new BibliotecaFacade(DAOFactory.getAutorDAO(), DAOFactory.getLibroDAO());
        for (int i = 0; i < libros.size(); i++){
            bf.registrarLibroCompleto(libros.get(i), autores.get(i));
        }
    }
}
