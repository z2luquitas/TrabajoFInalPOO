package hotel;

import javax.swing.JOptionPane;

public class Principal {

    // MATRIZ DE HABITACIONES (mapa visual)
    private String[][] matrizHabitaciones;

    // Arreglos del sistema
    private cEmpleado[] empleados;
    private cHuesped[] huespedes;
    private cHabitacion[] habitaciones;
    private cReserva[] reservas;
    private cEstadia[] estadias;
    private cServicioAdicional[] servicios;

    // Contadores
    private int countEmp;
    private int countHues;
    private int countHab;
    private int countRes;
    private int countEst;
    private int countServ;
    
    
//MÉTODOS PARA GESTION SERVICIOS
    public void agregarServicio(cServicioAdicional s) {
    servicios[countServ++] = s;
}
    
    public cServicioAdicional buscarServicioPorID(String id) {
    for (int i = 0; i < countServ; i++) {
        if (servicios[i].getIdServicio().equals(id)) {
            return servicios[i];
        }
    }
    return null;
}
    public String[] listarServiciosComoArreglo() {
    String[] lista = new String[countServ];
    for (int i = 0; i < countServ; i++) {
        lista[i] = servicios[i].getIdServicio() + " - " + servicios[i].obtenerDatos();
    }
    return lista;
}

 public String[] obtenerServiciosComoArreglo() {
    if (countServ == 0) return new String[0];

    String[] arr = new String[countServ];

    for (int i = 0; i < countServ; i++) {
        cServicioAdicional s = servicios[i];
        arr[i] = s.getIdServicio() + " - " + s.getNombre();
    }

    return arr;
}   
    
public String listarServicios() {
    String lista = "";
    for (int i = 0; i < countServ; i++) {
        lista += servicios[i].getIdServicio() + " - " + servicios[i].obtenerDatos() + "\n";
    }

    if (lista.isEmpty()) {
        return "No hay servicios registrados.";
    }
    return lista;
}


    
//MÉTODOS PARA GESTION CONSUMOS    
    public int getCountServ() {
    return countServ;
}

public cServicioAdicional getServicio(int i) {
    return servicios[i];
}
        
//MÉTODOS PARA GESTION DE RESERVAS
    public void agregarReserva(cReserva r) {
    reservas[countRes++] = r;
}
    
    public cReserva buscarReservaPorID(String id) {
    for (int i = 0; i < countRes; i++) {
        if (reservas[i].getIdReserva().equals(id)) {
            return reservas[i];
        }
    }
    return null;
}
    public cHabitacion buscarHabitacionLibrePorTipo(String tipo) {
    for (int i = 0; i < countHab; i++) {
        if (habitaciones[i].getTipo().equalsIgnoreCase(tipo)
                && habitaciones[i].getEstadoHabitacion().equals("Libre")) {
            return habitaciones[i];
        }
    }
    return null;
}
    
    public void crearEstadia(cReserva r) {
    estadias[countEst++] = new cEstadia(r);
}
    
public String listarHuespedes() {
    if (countHues == 0) return "No hay huéspedes registrados.";

    String lista = "";

    for (int i = 0; i < countHues; i++) {
        lista += huespedes[i].getIdHuesped() + " - "
              + huespedes[i].getNombres() + " "
              + huespedes[i].getApellidos() + "\n";
    }

    return lista;
}
 public String listarReservas() {
    if (countRes == 0) return "No hay reservas.";

    String lista = "";

    for (int i = 0; i < countRes; i++) {
        cReserva r = reservas[i];
        lista += r.getIdReserva() + " - Huésped: "
              + r.getHuesped().getNombres() + " "
              + r.getHuesped().getApellidos()
              + " | Habitación: "
              + (r.getHabitacion() == null ? "Sin asignar" : r.getHabitacion().getNumero())
              + "\n";
    }

    return lista;
}   
//MÉTODOS GESTION DE HUESPEDES
public void agregarHuesped(cHuesped h) {
    huespedes[countHues++] = h;
}

public cHuesped buscarHuespedPorID(String id) {
    for (int i = 0; i < countHues; i++) {
        if (huespedes[i].getIdHuesped().equals(id)) {
            return huespedes[i];
        }
    }
    return null;
}

public boolean existeHuesped(String id) {
    for (int i = 0; i < countHues; i++) {
        if (huespedes[i].getIdHuesped().equals(id)) {
            return true;
        }
    }
    return false;
}

//  MÉTODOS  PARA EMPLEADOS 


public void agregarEmpleado(cEmpleado emp) {
    empleados[countEmp++] = emp;
}

public boolean eliminarEmpleadoPorUsuario(String usuario) {
    int pos = -1;

    for (int i = 0; i < countEmp; i++) {
        if (empleados[i].getUsuario().equals(usuario)) {
            pos = i;
            break;
        }
    }

    if (pos == -1) return false;

    // Compactar arreglo
    for (int i = pos; i < countEmp - 1; i++) {
        empleados[i] = empleados[i + 1];
    }

    countEmp--;
    return true;
}

    // CONSTRUCTOR
    
    public Principal() {
        empleados = new cEmpleado[20];
        huespedes = new cHuesped[200];
        habitaciones = new cHabitacion[50];
        reservas = new cReserva[200];
        estadias = new cEstadia[200];
        servicios = new cServicioAdicional[50];

        matrizHabitaciones = new String[5][10]; // 5 pisos x 10 habitaciones

        countEmp = countHues = countHab = countRes = countEst = countServ = 0;

        cargarDatosIniciales();
    }


    // CARGA INICIAL DE DATOS

    private void cargarDatosIniciales() {

        empleados[countEmp++] = new cAdministrador(
            "ADM01", "0001", "Carlos", "Gómez",
            "admin", "admin123", "987654321",
            "admin@mail.com", "Av. Siempreviva",
            "Activo"
        );

        empleados[countEmp++] = new cRecepcionista(
            "REC01", "0002", "María", "Rojas",
            "recep", "1234", "912345678",
            "recep@mail.com", "Jr. Las Flores",
            "Activo", "Mañana"
        );

        // Habitaciones
        registrarHabitacion("101", 2, 120.0, "Simple", "Vista calle");
        registrarHabitacion("102", 3, 150.0, "Doble", "Vista interior");

        // Servicios
        servicios[countServ++] = new cServicioAdicional("S01", "Lavandería", "Lavandería", 10.0, "Por prenda");
        servicios[countServ++] = new cServicioAdicional("S02", "Frigobar", "Frigobar", 25.0, "Consumo general");
        servicios[countServ++] = new cServicioAdicional("S03", "Gimnasio", "Acceso", 15.0, "Uso por día");
    }


    // REGISTRAR HABITACIÓN EN MATRIZ

    private void registrarHabitacion(String numero, int cap, double precio, String tipo, String desc) {

        String pisoStr = numero.substring(0, 1);
        String colStr = numero.substring(1);

        int piso = Integer.parseInt(pisoStr);
        int col = Integer.parseInt(colStr);

        matrizHabitaciones[piso - 1][col - 1] = numero;

        habitaciones[countHab++] = new cHabitacion(numero, cap, precio, tipo, desc);
    }

    // LOGIN

    public cEmpleado login(String user, String pass) {
        for (int i = 0; i < countEmp; i++) {
            if (empleados[i].iniciarSesion(user, pass)) {
                return empleados[i];
            }
        }
        return null;
    }


    // MENÚ PRINCIPAL POR ROL

    public void abrirMenu(cEmpleado empleado) {
        if (empleado.getRol().equals("ADMIN")) {
            menuAdmin();
        } else {
            menuRecepcionista();
        }
    }

    // MENÚ ADMINISTRADOR

    private void menuAdmin() {
        int op = -1;

        while (op != 0) {
            op = Herramientas.leerEntero(
                "=== MENÚ ADMIN ===\n"
                + "1. Gestionar empleados\n"
                + "2. Gestionar habitaciones\n"
                + "3. Gestionar servicios\n"
                + "0. Salir"
            );

            if (op == 1) menuEmpleados();
            if (op == 2) menuHabitaciones();
            if (op == 3) menuServicios();
        }
    }


    // EMPLEADOS

    private void menuEmpleados() {
        int op = Herramientas.leerEntero(
            "Gestión de empleados\n"
            + "1. Registrar\n"
            + "2. Eliminar\n"
            + "0. Volver"
        );

        if (op == 1) registrarEmpleado();
        if (op == 2) eliminarEmpleado();
    }

    private void registrarEmpleado() {
        String rol = Herramientas.leerTexto("Rol (ADMIN/RECEPCIONISTA):");

        String id = Herramientas.leerTexto("ID:");
        String dni = Herramientas.leerTexto("DNI:");
        String nom = Herramientas.leerTexto("Nombres:");
        String ape = Herramientas.leerTexto("Apellidos:");
        String usu = Herramientas.leerTexto("Usuario:");
        String pass = Herramientas.leerTexto("Password:");
        String tel = Herramientas.leerTexto("Teléfono:");
        String cor = Herramientas.leerTexto("Correo:");
        String dir = Herramientas.leerTexto("Dirección:");

        if (rol.equalsIgnoreCase("ADMIN")) {
            empleados[countEmp++] = new cAdministrador(id, dni, nom, ape, usu, pass, tel, cor, dir, "Activo");
        } else {
            String turno = Herramientas.leerTexto("Turno:");
            empleados[countEmp++] = new cRecepcionista(id, dni, nom, ape, usu, pass, tel, cor, dir, "Activo", turno);
        }

        JOptionPane.showMessageDialog(null, "Empleado registrado.");
    }

    private void eliminarEmpleado() {

        String usuario = Herramientas.leerTexto("Usuario a eliminar:");
        int pos = -1;

        for (int i = 0; i < countEmp; i++) {
            if (empleados[i].getUsuario().equals(usuario)) {
                pos = i;
            }
        }

        if (pos == -1) {
            JOptionPane.showMessageDialog(null, "No encontrado.");
            return;
        }

        for (int i = pos; i < countEmp - 1; i++) {
            empleados[i] = empleados[i + 1];
        }

        countEmp--;
        JOptionPane.showMessageDialog(null, "Empleado eliminado.");
    }

 
    // HABITACIONES

    private void menuHabitaciones() {
        int op = Herramientas.leerEntero(
            "Gestión habitaciones\n1. Registrar\n2. Ver matriz\n0. Volver"
        );

        if (op == 1) registrarHabDesdeMenu();
        if (op == 2) mostrarMatrizHabitaciones();
    }

    private void registrarHabDesdeMenu() {
        String numero = Herramientas.leerTexto("Número:");
        int cap = Herramientas.leerEntero("Capacidad:");
        double precio = Herramientas.leerDouble("Precio:");
        String tipo = Herramientas.leerTexto("Tipo:");
        String desc = Herramientas.leerTexto("Descripción:");

        registrarHabitacion(numero, cap, precio, tipo, desc);

        JOptionPane.showMessageDialog(null, "Habitación registrada.");
    }

    private void mostrarMatrizHabitaciones() {
        String texto = "";

        for (int i = 0; i < matrizHabitaciones.length; i++) {
            texto += "Piso " + (i + 1) + ": ";
            for (int j = 0; j < matrizHabitaciones[0].length; j++) {
                texto += (matrizHabitaciones[i][j] == null) ? "[ --- ] " : "[" + matrizHabitaciones[i][j] + "] ";
            }
            texto += "\n";
        }

        JOptionPane.showMessageDialog(null, texto);
    }

 
    // SERVICIOS ADICIONALES

    private void menuServicios() {
        int op = Herramientas.leerEntero(
            "Gestión servicios\n1. Registrar\n0. Volver"
        );

        if (op == 1) registrarServicio();
    }

    private void registrarServicio() {
        String id = Herramientas.leerTexto("ID:");
        String nombre = Herramientas.leerTexto("Nombre:");
        String tipo = Herramientas.leerTexto("Tipo:");
        double precio = Herramientas.leerDouble("Precio:");
        String desc = Herramientas.leerTexto("Descripción:");

        servicios[countServ++] = new cServicioAdicional(id, nombre, tipo, precio, desc);

        JOptionPane.showMessageDialog(null, "Servicio registrado.");
    }


    // MENÚ RECEPCIONISTA

    private void menuRecepcionista() {
        int op = -1;

        while (op != 0) {
            op = Herramientas.leerEntero(
                "=== MENÚ RECEPCIONISTA ===\n"
                + "1. Registrar huésped\n"
                + "2. Crear reserva\n"
                + "3. Check-in\n"
                + "4. Registrar consumo\n"
                + "5. Check-out\n"
                + "0. Salir"
            );

            if (op == 1) registrarHuesped();
            if (op == 2) crearReserva();
            if (op == 3) checkIn();
            if (op == 4) registrarConsumo();
            if (op == 5) checkOut();
        }
    }


    // HUÉSPEDES

    private void registrarHuesped() {

        String dni = Herramientas.leerTexto("DNI:");
        String id = Herramientas.leerTexto("ID huésped:");
        String nom = Herramientas.leerTexto("Nombres:");
        String ape = Herramientas.leerTexto("Apellidos:");
        String tel = Herramientas.leerTexto("Teléfono:");
        String cor = Herramientas.leerTexto("Correo:");
        String fn = Herramientas.leerTexto("Fecha nacimiento:");
        String nac = Herramientas.leerTexto("Nacionalidad:");

        huespedes[countHues++] = new cHuesped(dni, id, nom, ape, tel, cor, fn, nac);

        JOptionPane.showMessageDialog(null, "Huésped registrado.");
    }

    private cHuesped buscarHuesped(String id) {
        for (int i = 0; i < countHues; i++) {
            if (huespedes[i].getIdHuesped().equals(id)) {
                return huespedes[i];
            }
        }
        return null;
    }


    // RESERVAS

    private void crearReserva() {

        String id = Herramientas.leerTexto("ID Reserva:");
        String idH = Herramientas.leerTexto("ID Huésped:");

        cHuesped h = buscarHuesped(idH);
        if (h == null) {
            JOptionPane.showMessageDialog(null, "Huésped no encontrado.");
            return;
        }

        String fecIni = Herramientas.leerTexto("Fecha inicio (YYYY-MM-DD):");
        String fecFin = Herramientas.leerTexto("Fecha fin (YYYY-MM-DD):");
        String tipo = Herramientas.leerTexto("Tipo habitación:");

        cReserva r = new cReserva(id, h, fecIni, fecFin, tipo);
        reservas[countRes++] = r;

        JOptionPane.showMessageDialog(null, "Reserva creada (pendiente).");
    }

    private cReserva buscarReserva(String id) {
        for (int i = 0; i < countRes; i++) {
            if (reservas[i].getIdReserva().equals(id)) {
                return reservas[i];
            }
        }
        return null;
    }


    // CHECK-IN

    private void checkIn() {

        String id = Herramientas.leerTexto("ID reserva:");
        cReserva r = buscarReserva(id);

        if (r == null) {
            JOptionPane.showMessageDialog(null, "Reserva no encontrada.");
            return;
        }

        cHabitacion asignada = null;

        for (int i = 0; i < countHab; i++) {
            if (habitaciones[i].getTipo().equalsIgnoreCase(r.getTipoHabitacion())
                    && habitaciones[i].getEstadoHabitacion().equals("Libre")) {
                asignada = habitaciones[i];
                break;
            }
        }

        if (asignada == null) {
            JOptionPane.showMessageDialog(null, "No hay habitaciones libres.");
            return;
        }

        r.asignarHabitacion(asignada);
        r.activarReserva();

        estadias[countEst++] = new cEstadia(r);

        JOptionPane.showMessageDialog(null, "Check-in realizado. Hab: " + asignada.getNumero());
    }

    // CONSUMOS

    private void registrarConsumo() {

        String id = Herramientas.leerTexto("ID reserva:");
        cEstadia e = buscarEstadiaPorReserva(id);

        if (e == null) {
            JOptionPane.showMessageDialog(null, "Estadía no encontrada.");
            return;
        }

        String lista = "";
        for (int i = 0; i < countServ; i++) {
            lista += servicios[i].getIdServicio()
                    + " - " + servicios[i].obtenerDatos() + "\n";
        }

        JOptionPane.showMessageDialog(null, "Servicios disponibles:\n" + lista);

        String sid = Herramientas.leerTexto("ID servicio:");
        int cant = Herramientas.leerEntero("Cantidad:");
        String fecha = Herramientas.leerTexto("Fecha consumo:");

        cServicioAdicional serv = null;
        for (int i = 0; i < countServ; i++) {
            if (servicios[i].getIdServicio().equals(sid)) {
                serv = servicios[i];
            }
        }

        if (serv == null) {
            JOptionPane.showMessageDialog(null, "Servicio no encontrado.");
            return;
        }

        cConsumoServicio c = new cConsumoServicio(serv, cant, fecha);

        e.registrarConsumo(c);

        JOptionPane.showMessageDialog(null, "Consumo registrado.");
    }

public cEstadia buscarEstadiaPorReserva(String id) {
    for (int i = 0; i < countEst; i++) {
        if (estadias[i].getReserva().getIdReserva().equals(id)) {
            return estadias[i];
        }
    }
    return null;
}
    
    


    // CHECK-OUT
 
    private void checkOut() {

        String id = Herramientas.leerTexto("ID reserva:");
        cEstadia e = buscarEstadiaPorReserva(id);

        if (e == null) {
            JOptionPane.showMessageDialog(null, "Estadía no encontrada.");
            return;
        }

        double total = e.calcularTotalFinal();
        e.finalizarEstadia();

        JOptionPane.showMessageDialog(null, "Check-out realizado.\nTotal: " + total);
    }

    public void registrarHabitacionDesdeInterfaz(String numero, int cap, double precio, String tipo, String desc) {
    registrarHabitacion(numero, cap, precio, tipo, desc);
}
    
public String obtenerMapaHabitaciones() {
    String texto = "";

    for (int i = 0; i < matrizHabitaciones.length; i++) {
        texto += "Piso " + (i + 1) + ": ";
        for (int j = 0; j < matrizHabitaciones[0].length; j++) {
            texto += (matrizHabitaciones[i][j] == null)
                    ? "[ --- ] "
                    : "[" + matrizHabitaciones[i][j] + "] ";
        }
        texto += "\n";
    }

    return texto;
}



    // ARRANCAR LOGIN (llamado por main)

    public void iniciar() {
        HotelLogin login = new HotelLogin(this);
        login.setVisible(true);
    }


    // MÉTODO MAIN (punto de entrada)

public static void main(String[] args) {
    Principal sistema = new Principal();
    new HotelLogin(sistema).setVisible(true);
}

}
