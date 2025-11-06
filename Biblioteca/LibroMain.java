package Biblioteca;

public class LibroMain {
    public static void main(String[] args) {
        // Crear objetos de la clase padre
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", "año de publicacion 1967");
        Libro libro2 = new Libro("El principito", "Antoine de Saint-Exupéry", "año de publicacion 1943");

        // Agregando LibroDigital
        LibroDigital digital1 = new LibroDigital("1984", "George Orwell", "año de publicidad en pag 1949", "libros.com", "PDF");
        LibroDigital digital2 = new LibroDigital("Don Quijote", "Miguel de Cervantes", "año de publicidad 1605", "autores", "PDF");

        // Mostrar información
        libro1.mostrarInfo();
        libro2.mostrarInfo();
        digital1.mostrarInfo();
        digital1.mostrarDetallesDigital();
        digital2.descargar();

        // Contar objetos creados
        System.out.println("el total de libros: " + Libro.totalLibro());

    }

}