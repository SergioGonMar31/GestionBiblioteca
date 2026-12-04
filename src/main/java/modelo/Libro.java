package modelo;

public class Libro {
    private String isbn;
    private String titulo;
    private int anyoPublicacion;
    private Autor autor;

    public Libro() {
    }

    public Libro(String titulo, String isbn, int anyoPublicacion, Autor autor) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.anyoPublicacion = anyoPublicacion;
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getAnyoPublicacion() {
        return anyoPublicacion;
    }

    public void setAnyoPublicacion(int anyoPublicacion) {
        this.anyoPublicacion = anyoPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
    public String toString(){
        return "Libro: Autor: "+autor.getNombre()+", Titulo: "+titulo+" Año publicacion: "+anyoPublicacion+" ISBN: "+isbn;
    }
}
