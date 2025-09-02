package co.edu.uniquindio.hotel;

class ServicioSpa extends Servicio {

    public ServicioSpa(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void consumir() {
        System.out.println("Disfrutando en el Spa: " + nombre);
    }
}

class ServicioRestaurante extends Servicio {
    public ServicioRestaurante(String nombre, double precio) {
        super(nombre, precio);
    }

    @Override
    public void consumir() {
        System.out.println("Comida servida en el restaurante: " + nombre);
    }
}
