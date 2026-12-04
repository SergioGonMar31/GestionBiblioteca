package controlador;

import modelo.Autor;
import modelo.Libro;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class ImporterCsv {
    public static ArrayList<Libro> leerCsvLibros(String ruta){
        ArrayList<Libro> libros = new ArrayList<>();
        try (BufferedReader librosFichero = new BufferedReader(new FileReader(ruta))){
            boolean primeraLinea = true;
            String linea;
            while ((linea = librosFichero.readLine()) != null){
                if (primeraLinea){
                    primeraLinea = false;
                } else {
                    try {
                        String[] datosLinea = linea.split(",");
                        String isbn = datosLinea[0];
                        String titulo = datosLinea[1];
                        int anyoPublicacion = Integer.parseInt(datosLinea[2]);
                        String nombreAutor = datosLinea[3];
                        String pais = datosLinea[4];
                        Autor autor = new Autor(nombreAutor, pais);
                        Libro libro = new Libro(isbn, titulo, anyoPublicacion, autor);
                        libros.add(libro);
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e){
                        System.err.println("Error al leer línea: " + linea);
                    }
                }
            }
        } catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
            libros = null;
        }
        return libros;
    }

    public static ArrayList<Autor> leerCsvAutores (String ruta){
        ArrayList<Autor> autores = new ArrayList<>();
        try (BufferedReader librosFichero = new BufferedReader(new FileReader(ruta))){
            boolean primeraLinea = true;
            String linea;
            while ((linea = librosFichero.readLine()) != null){
                if (primeraLinea){
                    primeraLinea = false;
                } else {
                    try {
                        String[] datosLinea = linea.split(",");
                        String nombreAutor = datosLinea[3];
                        String pais = datosLinea[4];
                        Autor autor = new Autor(nombreAutor, pais);
                        autores.add(autor);
                    } catch (NumberFormatException | ArrayIndexOutOfBoundsException e){
                        System.err.println("Error al leer línea: " + linea);
                    }
                }
            }
        } catch (IOException e){
            System.err.println("ERROR: " + e.getMessage());
            autores = null;
        }
        return autores;
    }
}
