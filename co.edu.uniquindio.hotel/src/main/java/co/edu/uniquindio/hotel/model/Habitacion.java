package co.edu.uniquindio.hotel.model;
import co.edu.uniquindio.hotel.model.Servicio;

import java.util.ArrayList;
import java.util.List;

class Habitacion {
    private int numero;
    private String tipo; // simple, doble, suite
    private double precio;
    private List<Servicio> serviciosAsociados = new ArrayList<>();

    public Habitacion(int numero, String tipo, double precio) {
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
    }

    public void agregarServicio(Servicio servicio) {
        serviciosAsociados.add(servicio);
    }

    public List<Servicio> getServiciosAsociados() {
        return serviciosAsociados;
    }

    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecio() {
        return precio;
    }
}