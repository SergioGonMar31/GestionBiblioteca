package modelo.MySQLImp.DAO;

import modelo.Autor;

public interface AutorDAO {
    void create(Autor autor);
    Autor read(int id);
    void update(Autor autor);
    void delete(int id);
}
