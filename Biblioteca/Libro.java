package Biblioteca;

public class Libro {
    private String titulo;
    private String autor;
    private String descripcion;

    //Atributo estático
    private static int contarLibro = 0;

    //constructor


    public Libro(String titulo, String autor, String descripcion) {
        this.titulo = titulo;
        this.autor = autor;
        this.descripcion = descripcion;
        contarLibro++;
    }

    //contar total
    public static int totalLibro(){
        return contarLibro;
    }

    //metodos
    public void mostrarInfo() {
        System.out.println("El Título es: " + titulo + ", Autor: " + autor + ", Descricipn del libro: " + descripcion);
    }

    public void leer() {
        System.out.println("estoy Leyendo el libro: " + titulo);
    }

    @Override
    public String toString() {
        return "Libro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", descripcion=" + descripcion +
                '}';
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
