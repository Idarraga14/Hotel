package co.edu.uniquindio.hotel;

class ServicioHabitacion extends Servicio {
    public ServicioHabitacion(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void consumir() {
        System.out.println("Servicio en la habitación: " + nombre);
    }
}
