
package hotel;

import hotel.cEmpleado;

public class GestConsumos extends javax.swing.JFrame {
    private Principal sistema;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestConsumos.class.getName());

public GestConsumos() {
    initComponents();
}

public GestConsumos(Principal sistema) {
    initComponents();
    this.sistema = sistema;
    setLocationRelativeTo(null);
}


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnRegistrar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnRegistrar.setText("Registrar Consumo");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(144, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnVolver)
                        .addGap(161, 161, 161))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnRegistrar)
                        .addGap(125, 125, 125))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(60, 60, 60)
                .addComponent(btnRegistrar)
                .addGap(47, 47, 47)
                .addComponent(btnVolver)
                .addContainerGap(147, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
 String id = Herramientas.leerTexto("ID de la Reserva:");

    cEstadia e = sistema.buscarEstadiaPorReserva(id);

    if (e == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "Estadía no encontrada.");
        return;
    }

    // Mostrar lista de servicios
    String lista = "";
    for (int i = 0; i < sistema.getCountServ(); i++) {
        lista += sistema.getServicio(i).getIdServicio() 
                + " - " + sistema.getServicio(i).obtenerDatos() + "\n";
    }

    javax.swing.JOptionPane.showMessageDialog(this,
            "Servicios disponibles:\n" + lista);

    String sid = Herramientas.leerTexto("ID del Servicio:");
    int cant = Herramientas.leerEntero("Cantidad:");
    String fecha = Herramientas.leerTexto("Fecha consumo:");

    cServicioAdicional serv = sistema.buscarServicioPorID(sid);

    if (serv == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "Servicio no encontrado.");
        return;
    }

    cConsumoServicio c = new cConsumoServicio(serv, cant, fecha);
    e.registrarConsumo(c);

    javax.swing.JOptionPane.showMessageDialog(this, "Consumo registrado.");

    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed


    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new GestConsumos().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnVolver;
    // End of variables declaration//GEN-END:variables
}
