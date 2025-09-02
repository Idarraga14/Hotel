package co.edu.uniquindio.hotel;
import co.edu.uniquindio.hotel.Interface.IConsumible;

abstract class Servicio implements IConsumible {
    protected String nombre;
    protected double precio;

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
}
