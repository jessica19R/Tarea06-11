package Biblioteca;

public class LibroDigital extends Libro{
    private String nomPag;
    private String formato;

    //constructor

    public LibroDigital(String titulo, String autor, String descripcion, String nomPag, String formato) {
        super(titulo, autor, descripcion);
        this.nomPag = nomPag;
        this.formato = formato;
    }


    //metodos

    public void descargar() {
        System.out.println("Descargando el formato " + formato);
    }

    public void mostrarDetallesDigital() {
        System.out.println("Tamaño del archivo: " + nomPag + " MB, Formato: " + formato);
    }
}
