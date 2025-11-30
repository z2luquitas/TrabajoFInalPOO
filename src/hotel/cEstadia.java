package hotel;

import javax.swing.JOptionPane;

public class cEstadia {

    private cReserva reserva;
    private cConsumoServicio[] listaConsumos;
    private int countConsumos;
    private String fechaCheckIn;
    private String fechaCheckOut;
    private String estadoEstadia; // activa / finalizada

    public cEstadia(cReserva reserva) {
        this.reserva = reserva;
        this.listaConsumos = new cConsumoServicio[20];
        this.countConsumos = 0;
        this.fechaCheckIn = reserva.getFechaInicio();
        this.estadoEstadia = "activa";
    }

    public void registrarConsumo(cConsumoServicio consumo) {
        if (countConsumos < listaConsumos.length) {
            listaConsumos[countConsumos] = consumo;
            countConsumos++;
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden registrar más consumos.");
        }
    }

    public double calcularTotalFinal() {
        double total = reserva.calcularPrecio();
        for (int i = 0; i < countConsumos; i++) {
            total += listaConsumos[i].calcularSubtotal();
        }
        return total;
    }

    public void finalizarEstadia() {
        this.estadoEstadia = "finalizada";
        this.fechaCheckOut = reserva.getFechaFin();
        reserva.finalizarReserva();
    }

    public cReserva getReserva() {
        return reserva;
    }

    public String getEstadoEstadia() {
        return estadoEstadia;
    }
}