package co.edu.uniquindio.hotel;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Hotel hotel = Hotel.getInstancia();

        Cliente cliente1 = new Cliente("Ana López", "98765432");
        hotel.registrarCliente(cliente1);

        Habitacion hab1 = new Habitacion(101, "Suite", 200.0);
        hab1.agregarServicio(new ServicioHabitacion("Desayuno en la cama", 50.0));
        hab1.agregarServicio(new ServicioSpa("Masaje relajante", 100.0));
        hotel.agregarHabitacion(hab1);

        // Construimos reserva con Builder
        Reserva reserva = new Reserva.Builder()
                .setCliente(cliente1)
                .setHabitacion(hab1)
                .setFechas(new Date(), new Date(System.currentTimeMillis() + 86400000)) // hoy + 1 día
                .build();

        hotel.registrarReserva(reserva);

        // Mostrar detalles
        reserva.mostrarDetalles();

        // Demostración polimorfismo
        for (Servicio s : hab1.getServiciosAsociados()) {
            s.consumir();
        }
    }
}