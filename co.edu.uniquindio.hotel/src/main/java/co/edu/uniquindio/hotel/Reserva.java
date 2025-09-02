package co.edu.uniquindio.hotel;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

class Reserva {
    private Cliente cliente;
    private Habitacion habitacion;
    private Date fechaEntrada;
    private Date fechaSalida;

    private Reserva(Builder builder) {
        this.cliente = builder.cliente;
        this.habitacion = builder.habitacion;
        this.fechaEntrada = builder.fechaEntrada;
        this.fechaSalida = builder.fechaSalida;
    }

    public void mostrarDetalles() {
        System.out.println("Reserva de " + cliente.getNombre() + " (" + cliente.getDni() + ")");
        System.out.println("Habitación " + habitacion.getNumero() + " - Tipo: " + habitacion.getTipo() + " - Precio: " + habitacion.getPrecio());
        System.out.println("Entrada: " + fechaEntrada);
        System.out.println("Salida: " + fechaSalida);
    }

    // =====================
    // BUILDER INTERNO
    // =====================
    public static class Builder {
        private Cliente cliente;
        private Habitacion habitacion;
        private Date fechaEntrada;
        private Date fechaSalida;

        public Builder setCliente(Cliente cliente) {
            this.cliente = cliente;
            return this;
        }

        public Builder setHabitacion(Habitacion habitacion) {
            this.habitacion = habitacion;
            return this;
        }

        public Builder setFechas(Date entrada, Date salida) {
            this.fechaEntrada = entrada;
            this.fechaSalida = salida;
            return this;
        }

        public Reserva build() {
            Reserva reserva = new Reserva(this);
            cliente.agregarReserva(reserva);
            return reserva;
        }
    }
}