package Hospital;

public class Persona {
    String nombre;
    private String  edad;
    private String dni;

    //Atributo estatico
    private static int contarPersona = 0;

    //constructor


    public Persona(String nombre, String edad, String dni) {
        this.nombre = nombre;
        this.edad = edad;
        this.dni = dni;
        contarPersona++;
    }
    public  static int totalPersonas(){
        return contarPersona;
    }
    //metodos

    public void mostrarDatos() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad + ", DNI: " + dni);
    }

    public void saludar() {
        System.out.println("Hola, mi nombre es " + nombre);
    }
    //to string

    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", edad='" + edad + '\'' +
                ", dni='" + dni + '\'' +
                '}';
    }
    //get and set


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEdad() {
        return edad;
    }

    public void setEdad(String edad) {
        this.edad = edad;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }
}
