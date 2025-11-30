package hotel;

import javax.swing.JOptionPane;

public class cAdministrador extends cEmpleado {

    public cAdministrador(String idEmpleado, String dni, String nombres, String apellidos,
                          String usuario, String password,
                          String telefono, String correo, String direccion,
                          String estadoEmpleado) {

        super(idEmpleado, dni, nombres, apellidos, usuario, password,
              "ADMIN", telefono, correo, direccion, estadoEmpleado);
    }

    public void mostrarDatosAdmin() {
        JOptionPane.showMessageDialog(null,
                "=== Administrador ===\n" + obtenerDatos());
    }

    // Métodos "de rol" (solo para demostrar en el informe)
    public void registrarHabitacion() {
        JOptionPane.showMessageDialog(null, 
                "Función: Registrar habitación (administrador).");
    }

    public void generarReporte() {
        JOptionPane.showMessageDialog(null, 
                "Función: Generar reporte general.");
    }
}