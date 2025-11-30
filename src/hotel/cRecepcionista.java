package hotel;

import javax.swing.JOptionPane;

public class cRecepcionista extends cEmpleado {

    private String turno; // Mañana / Tarde / Noche

    public cRecepcionista(String idEmpleado, String dni, String nombres, String apellidos,
                          String usuario, String password,
                          String telefono, String correo, String direccion,
                          String estadoEmpleado, String turno) {

        super(idEmpleado, dni, nombres, apellidos, usuario, password,
              "RECEPCIONISTA", telefono, correo, direccion, estadoEmpleado);

        this.turno = turno;
    }

    public void mostrarDatosRecepcionista() {
        JOptionPane.showMessageDialog(null,
                " Recepcionista\n"
                + obtenerDatos() + "\nTurno: " + turno);
    }

    // Métodos de rol (para documento)
    public void registrarReserva() {
        JOptionPane.showMessageDialog(null, 
                "Función: Registrar reserva (recepcionista).");
    }

    public void registrarConsumo() {
        JOptionPane.showMessageDialog(null, 
                "Función: Registrar consumo de servicios.");
    }
}