package co.edu.uniquindio.hotel.model;
import co.edu.uniquindio.hotel.model.Reserva;

import java.util.ArrayList;
import java.util.List;


class Cliente {
    private String nombre;
    private String identificacion;
    private List<Reserva> reservasActivas = new ArrayList<>();

    public Cliente(String nombre, String identificacion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
    }

    public void agregarReserva(Reserva reserva) {
        reservasActivas.add(reserva);
    }

    public List<Reserva> getReservasActivas() {
        return reservasActivas;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return identificacion;
    }
}
