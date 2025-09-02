package co.edu.uniquindio.hotel.model;

import co.edu.uniquindio.hotel.model.Reserva;

import java.util.ArrayList;
import java.util.List;

class Hotel {
    private static Hotel instancia;
    private List<Cliente> clientes = new ArrayList<>();
    private List<Habitacion> habitaciones = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();

    private Hotel() {}

    public static Hotel getInstancia() {
        if (instancia == null) {
            instancia = new Hotel();
        }
        return instancia;
    }

    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
    }

    public void agregarHabitacion(Habitacion habitacion) {
        habitaciones.add(habitacion);
    }

    public void registrarReserva(Reserva reserva) {
        reservas.add(reserva);
    }
}
