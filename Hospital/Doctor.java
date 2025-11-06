package Hospital;

public class Doctor extends Persona{
    private String especialidad;
    private double salario;

    //constructor


    public Doctor(String nombre, String edad, String dni, String especialidad, double salario) {
        super(nombre, edad, dni);
        this.especialidad = especialidad;
        this.salario = salario;
    }
    //metodos
    public void atenderPaciente() {
        System.out.println("El Dr. " + nombre + " está atendiendo a un paciente de " + especialidad);
    }

    public void mostrarInfoDoctor() {
        System.out.println("Especialidad: " + especialidad + ", Salario: S/" + salario);
    }
}
