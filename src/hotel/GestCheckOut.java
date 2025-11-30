
package hotel;


public class GestCheckOut extends javax.swing.JFrame {
    
    private Principal sistema;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestCheckOut.class.getName());

    public GestCheckOut() {
        initComponents();
    }
    
        public GestCheckOut(Principal sistema) {
        initComponents();
        this.sistema = sistema;
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnRealizar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnRealizar.setText("Realizar Check-Out");
        btnRealizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRealizarActionPerformed(evt);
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(125, 125, 125)
                        .addComponent(btnRealizar))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(151, 151, 151)
                        .addComponent(btnVolver)))
                .addContainerGap(144, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(btnRealizar)
                .addGap(43, 43, 43)
                .addComponent(btnVolver)
                .addContainerGap(148, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRealizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRealizarActionPerformed

        String id = Herramientas.leerTexto("ID de la Reserva:");

        cEstadia e = sistema.buscarEstadiaPorReserva(id);

        if (e == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Estadía no encontrada.");
            return;
        }

        double total = e.calcularTotalFinal();

        cHabitacion hab = e.getReserva().getHabitacion();
        if (hab != null) {
            hab.marcarLibre();
        }

        e.finalizarEstadia();

        javax.swing.JOptionPane.showMessageDialog(this,
                "Check-Out realizado.\nTotal a pagar: " + total);
    }//GEN-LAST:event_btnRealizarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed


    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> new GestCheckOut().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnRealizar;
    private javax.swing.JButton btnVolver;
    // End of variables declaration//GEN-END:variables
}
