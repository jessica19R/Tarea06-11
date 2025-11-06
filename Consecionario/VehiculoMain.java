package Consecionario;

public class VehiculoMain {
    public static void main(String[] args) {

        // agregando vehiculos
        Vehiculo vehiculo1 = new Vehiculo("Toyota", "Corolla", 85000);
        Vehiculo vehiculo2 = new Vehiculo("Hyundai", "Elantra", 78000);

        // agregando autos de carrera
        AutoCarrera deportivo1= new AutoCarrera("Ferrari", "488 GTB", 1200000, 330, "V8");
        AutoCarrera deportivo2 = new AutoCarrera("Lamborghini", "Huracán", 1350000, 325, "V10");

        // Mostrar información
        vehiculo1.mostrarInfo();
        vehiculo2.arrancar();
        deportivo1.mostrarInfo();
        deportivo1.mostrarDetalles();
        deportivo2.acelerar();

        // Contar objetos creados
        System.out.println("he agregado: " + Vehiculo.totalVehiculo());
    }
}
