package hotel;

public class cHabitacion {

    private String numero;
    private int capacidadMaxima;
    private double precioPorNoche;
    private String tipo;            // Simple / Doble / Suite
    private String estadoHabitacion; // Libre / Reservada / Ocupada / Sucia
    private String descripcion;

    public cHabitacion(String numero, int capacidadMaxima,
                       double precioPorNoche, String tipo,
                       String descripcion) {

        this.numero = numero;
        this.capacidadMaxima = capacidadMaxima;
        this.precioPorNoche = precioPorNoche;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.estadoHabitacion = "Libre";
    }

    public void marcarOcupada() {
        estadoHabitacion = "Ocupada";
    }

    public void marcarLibre() {
        estadoHabitacion = "Libre";
    }

    public void marcarReservada() {
        estadoHabitacion = "Reservada";
    }

    public void marcarSucia() {
        estadoHabitacion = "Sucia";
    }

    public String obtenerDatos() {
        return "Habitación: " + numero + "\n"
             + "Tipo: " + tipo + "\n"
             + "Capacidad: " + capacidadMaxima + "\n"
             + "Precio por noche: " + precioPorNoche + "\n"
             + "Estado: " + estadoHabitacion + "\n"
             + "Descripción: " + descripcion;
    }

    public String getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public String getEstadoHabitacion() {
        return estadoHabitacion;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}