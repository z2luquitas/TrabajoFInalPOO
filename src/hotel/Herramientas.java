
package hotel;

import javax.swing.JOptionPane;

public class Herramientas {

    public static String leerTexto(String mensaje) {
        String r = JOptionPane.showInputDialog(mensaje);
        if (r == null) {
            return "";
        }
        return r;
    }

    public static int leerEntero(String mensaje) {
        String r = JOptionPane.showInputDialog(mensaje);
        if (r == null || r.equals("")) {
            return 0;
        }
        try {
            return Integer.parseInt(r);
        } catch (Exception e) {
            return 0;
        }
    }

    public static double leerDouble(String mensaje) {
        String r = JOptionPane.showInputDialog(mensaje);
        if (r == null || r.equals("")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(r);
        } catch (Exception e) {
            return 0.0;
        }
    }

    // cálculo simple de días entre fechas con formato "YYYY-MM-DD"
    public static int calcularDias(String inicio, String fin) {
        String[] a = inicio.split("-");
        String[] b = fin.split("-");

        int año1 = Integer.parseInt(a[0]);
        int mes1 = Integer.parseInt(a[1]);
        int dia1 = Integer.parseInt(a[2]);

        int año2 = Integer.parseInt(b[0]);
        int mes2 = Integer.parseInt(b[1]);
        int dia2 = Integer.parseInt(b[2]);

        int total1 = año1 * 365 + mes1 * 30 + dia1;
        int total2 = año2 * 365 + mes2 * 30 + dia2;

        return total2 - total1;
    }
}
