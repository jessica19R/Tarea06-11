package Hospital;

public class PersonaMain {
    public static void main(String[] args) {
        // agregando personas
        Persona persona1 = new Persona("Carlos Gómez", "35", "12345678");
        Persona persona2 = new Persona("María Pérez", "28", "87654321");

        // agregando datos de doctor
        Doctor doctor1 = new Doctor("Dr. Juan Torres", "45", "11223344", "Cardiología", 8500);
        Doctor doctor2 = new Doctor("Dra. Ana Ruiz", "39", "55667788", "Pediatría", 7800);

        // Mostrar información
        persona1.mostrarDatos();
        persona2.saludar();
        doctor1.mostrarDatos();
        doctor1.mostrarInfoDoctor();
        doctor2.atenderPaciente();

        // Contar personas
        System.out.println("el total de personas: " + Persona.totalPersonas());
    }


}
