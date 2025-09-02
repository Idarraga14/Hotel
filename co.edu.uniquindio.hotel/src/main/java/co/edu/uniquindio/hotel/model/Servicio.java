package co.edu.uniquindio.hotel.model;
import co.edu.uniquindio.hotel.Interface.IConsumible;

abstract class Servicio implements IConsumible {
    private String nombre;
    private double precio;

    public Servicio(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public void consumir() {
        System.out.println("Servicio en la habitación: " + nombre);
    }

    @Override
    public void compraRestaurante() {

    }
    @Override
    public void consumoSpa() {

    }
}
