
package hotel;


public class GestReservas extends javax.swing.JFrame {
    private Principal sistema;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestReservas.class.getName());

 
public GestReservas() {
    initComponents();
}

public GestReservas(Principal sistema) {
    initComponents();
    this.sistema = sistema;
    setLocationRelativeTo(null);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnCrearReserva = new javax.swing.JButton();
        btnBuscarReserva = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();
        btnListaH = new javax.swing.JButton();
        btnListaR = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnCrearReserva.setText("Crear Reserva");
        btnCrearReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearReservaActionPerformed(evt);
            }
        });

        btnBuscarReserva.setText("Buscar Reserva");
        btnBuscarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarReservaActionPerformed(evt);
            }
        });

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        btnListaH.setText("Lista de Huespedes");
        btnListaH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListaHActionPerformed(evt);
            }
        });

        btnListaR.setText("Lista de Reservas");
        btnListaR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListaRActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 118, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnCrearReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(btnListaH, javax.swing.GroupLayout.DEFAULT_SIZE, 175, Short.MAX_VALUE)
                        .addComponent(btnListaR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBuscarReserva, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(123, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(125, 125, 125))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnCrearReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscarReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addComponent(btnListaH, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnListaR, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearReservaActionPerformed
            String id = Herramientas.leerTexto("ID Reserva:");
    String idH = Herramientas.leerTexto("ID Huésped:");

    cHuesped h = sistema.buscarHuespedPorID(idH);
    if (h == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "Huésped no encontrado.");
        return;
    }

    String fecIni = Herramientas.leerTexto("Fecha inicio (YYYY-MM-DD):");
    String fecFin = Herramientas.leerTexto("Fecha fin (YYYY-MM-DD):");
    String tipo = Herramientas.leerTexto("Tipo habitación:");

    cReserva r = new cReserva(id, h, fecIni, fecFin, tipo);

    sistema.agregarReserva(r);  //error aca

    javax.swing.JOptionPane.showMessageDialog(this, "Reserva creada correctamente.");
    
    }//GEN-LAST:event_btnCrearReservaActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();

    }//GEN-LAST:event_btnVolverActionPerformed

    private void btnBuscarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarReservaActionPerformed
    String id = Herramientas.leerTexto("ID Reserva:");

    cReserva r = sistema.buscarReservaPorID(id);    

    if (r == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "No encontrada.");
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, r.obtenerDatos());   
        }
    }//GEN-LAST:event_btnBuscarReservaActionPerformed

    private void btnListaHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaHActionPerformed
        String lista = sistema.listarHuespedes();
javax.swing.JOptionPane.showMessageDialog(this, lista);
    }//GEN-LAST:event_btnListaHActionPerformed

    private void btnListaRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaRActionPerformed
       String lista = sistema.listarReservas();
javax.swing.JOptionPane.showMessageDialog(this, lista);
    }//GEN-LAST:event_btnListaRActionPerformed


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
        java.awt.EventQueue.invokeLater(() -> new GestReservas().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarReserva;
    private javax.swing.JButton btnCrearReserva;
    private javax.swing.JButton btnListaH;
    private javax.swing.JButton btnListaR;
    private javax.swing.JButton btnVolver;
    // End of variables declaration//GEN-END:variables
}
