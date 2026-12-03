package org.example;

import modelo.MySQLImp.DAO.TablasImp;
import vista.GestionBiblioteca;

public class Main {
    public static void main(String[] args) {
        TablasImp.inicializarTablas();
        GestionBiblioteca.comenzar();
    }
}
