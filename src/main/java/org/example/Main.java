package org.example;

import modelo.MySQLImp.DAO.TablasImp;
import vista.GestionBiblioteca;

public class Main {
    static void main() {
        TablasImp.inicializarTablas();
        GestionBiblioteca.comenzar();
    }
}
