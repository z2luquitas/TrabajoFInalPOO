package hotel;

public class cReserva {

    private String idReserva;
    private cHuesped huesped;
    private cHabitacion habitacion;
    private String fechaInicio;  // "YYYY-MM-DD"
    private String fechaFin;     // "YYYY-MM-DD"
    private String tipoHabitacion;
    private String estadoReserva; // pendiente / activa / finalizada

    public cReserva(String idReserva, cHuesped huesped,
                    String fechaInicio, String fechaFin,
                    String tipoHabitacion) {

        this.idReserva = idReserva;
        this.huesped = huesped;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.tipoHabitacion = tipoHabitacion;
        this.estadoReserva = "pendiente";
    }

    public void asignarHabitacion(cHabitacion habitacion) {
        this.habitacion = habitacion;
        if (habitacion != null) {
            habitacion.marcarReservada();
        }
    }

    public double calcularPrecio() {
        if (habitacion == null) {
            return 0;
        }
        int dias = Herramientas.calcularDias(fechaInicio, fechaFin);
        if (dias <= 0) {
            dias = 1;
        }
        return dias * habitacion.getPrecioPorNoche();
    }
    
public String obtenerDatos() {

    String hab = (habitacion == null) 
            ? "Sin asignar" 
            : habitacion.getNumero();

    return "Reserva: " + idReserva
            + "\nHuésped: " + huesped.getNombres()
            + "\nHabitación: " + hab
            + "\nDesde: " + fechaInicio
            + "\nHasta: " + fechaFin
            + "\nTipo: " + tipoHabitacion
            + "\nEstado: " + estadoReserva;
}

    public boolean esActiva() {
        return estadoReserva.equalsIgnoreCase("activa");
    }

    public void activarReserva() {
        estadoReserva = "activa";
    }

    public void finalizarReserva() {
        estadoReserva = "finalizada";
    }

    public String getIdReserva() {
        return idReserva;
    }

    public cHabitacion getHabitacion() {
        return habitacion;
    }

    public cHuesped getHuesped() {
        return huesped;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public String getEstadoReserva() {
        return estadoReserva;
    }
}