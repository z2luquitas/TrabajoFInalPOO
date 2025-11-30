package hotel;

import javax.swing.JOptionPane;

public class cHuesped {

    private String dni;
    private String idHuesped;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;
    private String fechaNacimiento;
    private String nacionalidad;

    public cHuesped(String dni, String idHuesped, String nombres, String apellidos,
                    String telefono, String correo, String fechaNacimiento,
                    String nacionalidad) {

        this.dni = dni;
        this.idHuesped = idHuesped;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.correo = correo;
        this.fechaNacimiento = fechaNacimiento;
        this.nacionalidad = nacionalidad;
    }

    public String obtenerDatos() {
        return "ID Huésped: " + idHuesped + "\n"
             + "DNI: " + dni + "\n"
             + "Nombres: " + nombres + "\n"
             + "Apellidos: " + apellidos + "\n"
             + "Teléfono: " + telefono + "\n"
             + "Correo: " + correo + "\n"
             + "Fecha Nac.: " + fechaNacimiento + "\n"
             + "Nacionalidad: " + nacionalidad;
    }

    public void mostrarInformacion() {
        JOptionPane.showMessageDialog(null, obtenerDatos());
    }

    public String getIdHuesped() {
        return idHuesped;
    }

    public String getNombres() {
    return nombres;
    }   
    
    public String getApellidos() {
    return apellidos;
}
    
 
}