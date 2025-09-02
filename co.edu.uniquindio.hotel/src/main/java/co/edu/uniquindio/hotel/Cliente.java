package co.edu.uniquindio.hotel;
import co.edu.uniquindio.hotel.Interface.*;
import java.util.ArrayList;
import java.util.List;


class Cliente {
    private String nombre;
    private String dni;
    private List<Reserva> reservasActivas = new ArrayList<>();

    public Cliente(String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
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
        return dni;
    }
}
