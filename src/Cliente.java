public class Cliente {

    // Atributos
    String nombre;
    String telefono;
    String servicio;
    double precio;

    // Constructor
    public Cliente(String nombre, String telefono, String servicio, double precio) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.servicio = servicio;
        this.precio = precio;
    }

    // Método para mostrar información
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Servicio: " + servicio);
        System.out.println("Precio: $" + precio);
    }
}