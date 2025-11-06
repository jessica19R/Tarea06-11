package Consecionario;

public class Vehiculo {
    String marca;
    private String modelo;
    private double precio;

     //atributo estatico
    private static int contarVehiculo = 0;

    //constructor


    public Vehiculo(String marca, String modelo, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        contarVehiculo++;
    }
    //retornar conteo de vehiculo

    public static int totalVehiculo(){
        return contarVehiculo;
    }
    //metodos

    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Precio: S/" + precio);
    }

    public void arrancar() {
        System.out.println("El vehículo " + marca + " " + modelo + " está arrancando...");
    }
    //to string

    @Override
    public String toString() {
        return "Vehiculo{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precio=" + precio +
                '}';
    }
     //get and set

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
}
