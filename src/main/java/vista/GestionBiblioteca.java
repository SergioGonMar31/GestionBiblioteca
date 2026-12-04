package vista;

import controlador.BibliotecaService;
import modelo.Autor;
import modelo.Libro;
import modelo.MySQLImp.DAO.DAOFactory;
import utiles.Depurar;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Scanner;

public class GestionBiblioteca {
    public static void comenzar() {
        boolean salir = false;
        while (!salir) {
            String opcion = Depurar.texto(menu(), new Scanner(System.in));
            switch (opcion) {
                case "0":
                    salir = true;
                    break;
                case "1":
                    BibliotecaService.bibliotecaService("src/main/java/resources/libros.csv");
                    break;
                case "2":
                    ArrayList<Autor> autores = DAOFactory.getAutorDAO().read();
                    ArrayList<Libro> libros = DAOFactory.getLibroDAO().read();
                    System.out.println("\n==AUTORES==");
                    int i = 0;
                    for(Autor a : autores){
                        i++;
                        System.out.println(i + ". " + a.toString());
                    }
                    System.out.println("\n==LIBROS==");
                    i = 0;
                    for(Libro l : libros){
                        i++;
                        System.out.println(i + ". " + l.toString());
                    }
                    break;
                default:
                    System.out.println("Introduce una opción valida.");
            }

        }
    }


    private static String menu() {

        return "==Gestor De Tareas==\n" +
                "1. Subir CSV a Base de datos.\n" +
                "2. Mostrar base de datos.\n" +
                "0. Salir.\n" +
                "ELIGE UNA OPCIÓN:";
    }
}
