package Consecionario;

public class AutoCarrera extends Vehiculo{
    private int velocidadMaxima;
    private String tipoMotor;

    //constructor

    public AutoCarrera(String marca, String modelo, double precio, int velocidadMaxima, String tipoMotor) {
        super(marca, modelo, precio);
        this.velocidadMaxima = velocidadMaxima;
        this.tipoMotor = tipoMotor;
    }

    //metodos

    public void mostrarDetalles() {
        System.out.println("Velocidad Máxima: " + velocidadMaxima + "Tipo de motor: " + tipoMotor);
    }

    public void acelerar() {
        System.out.println("El auto de carrera: " + marca + " está acelerando a toda velocidad ");
    }
}
