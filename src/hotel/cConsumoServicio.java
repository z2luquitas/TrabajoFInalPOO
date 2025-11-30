package hotel;

public class cConsumoServicio {

    private cServicioAdicional servicio;
    private int cantidad;
    private String fechaConsumo;

    public cConsumoServicio(cServicioAdicional servicio, int cantidad,
                            String fechaConsumo) {

        this.servicio = servicio;
        this.cantidad = cantidad;
        this.fechaConsumo = fechaConsumo;
    }

    public double calcularSubtotal() {
        return servicio.getPrecio() * cantidad;
    }

    public String obtenerDatos() {
        return "Servicio: " + servicio.getIdServicio() + "\n"
             + "Cantidad: " + cantidad + "\n"
             + "Fecha: " + fechaConsumo + "\n"
             + "Subtotal: " + calcularSubtotal();
    }
}