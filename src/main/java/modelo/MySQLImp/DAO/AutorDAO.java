package modelo.MySQLImp.DAO;

import modelo.Autor;

import java.util.ArrayList;

public interface AutorDAO {
    void create(Autor autor);
    Autor read(int id);
    ArrayList<Autor> read();
    void update(Autor autor);
    void delete(int id);
}
