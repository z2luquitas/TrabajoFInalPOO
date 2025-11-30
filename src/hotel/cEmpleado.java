package hotel;

public abstract class cEmpleado {

    protected String idEmpleado;
    protected String dni;
    protected String nombres;
    protected String apellidos;
    protected String usuario;
    protected String password;
    protected String rol;
    protected String telefono;
    protected String correo;
    protected String direccion;
    protected String estadoEmpleado; // Activo / Inactivo

    public cEmpleado(String idEmpleado, String dni, String nombres, String apellidos,
                     String usuario, String password, String rol,
                     String telefono, String correo, String direccion,
                     String estadoEmpleado) {

        this.idEmpleado = idEmpleado;
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.usuario = usuario;
        this.password = password;
        this.rol = rol;
        this.telefono = telefono;
        this.correo = correo;
        this.direccion = direccion;
        this.estadoEmpleado = estadoEmpleado;
    }

    public boolean iniciarSesion(String user, String pass) {
        return this.usuario.equals(user) && this.password.equals(pass);
    }

    public String obtenerDatos() {
        return "ID: " + idEmpleado + "\n"
             + "DNI: " + dni + "\n"
             + "Nombres: " + nombres + "\n"
             + "Apellidos: " + apellidos + "\n"
             + "Usuario: " + usuario + "\n"
             + "Rol: " + rol + "\n"
             + "Teléfono: " + telefono + "\n"
             + "Correo: " + correo + "\n"
             + "Dirección: " + direccion + "\n"
             + "Estado: " + estadoEmpleado;
    }

    public String getRol() {
        return rol;
    }

    public String getNombres() {
        return nombres;
    }

    public String getUsuario() {
        return usuario;
    }
}