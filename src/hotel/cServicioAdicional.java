package hotel;

public class cServicioAdicional {

    private String idServicio;
    private String nombre;
    private String tipoServicio; // Lavandería / Frigobar / Gimnasio
    private double precio;
    private String descripcion;

    public cServicioAdicional(String idServicio, String nombre,
                              String tipoServicio, double precio,
                              String descripcion) {

        this.idServicio = idServicio;
        this.nombre = nombre;
        this.tipoServicio = tipoServicio;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public String getIdServicio() {
        return idServicio;
    }

    public String obtenerDatos() {
        return idServicio + " - " + nombre + " (" + tipoServicio + ")\n"
             + "Precio: " + precio + "\n"
             + "Descripción: " + descripcion;
    }

    String getNombre() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}