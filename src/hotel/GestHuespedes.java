
package hotel;

import javax.swing.JOptionPane;


public class GestHuespedes extends javax.swing.JFrame {
    private Principal sistema;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(GestHuespedes.class.getName());


    public GestHuespedes(Principal sistema) {
        initComponents();
        this.sistema = sistema;
        setLocationRelativeTo(null);
        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnRegistratH = new javax.swing.JButton();
        btnBuscarH = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        btnRegistratH.setText("Registrar Huésped");
        btnRegistratH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistratHActionPerformed(evt);
            }
        });

        btnBuscarH.setText("Buscar Huésped");
        btnBuscarH.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarHActionPerformed(evt);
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(138, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnBuscarH, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnRegistratH, javax.swing.GroupLayout.DEFAULT_SIZE, 133, Short.MAX_VALUE))
                .addGap(129, 129, 129))
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnRegistratH, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(btnBuscarH, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(112, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistratHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistratHActionPerformed
 String dni = Herramientas.leerTexto("DNI:");
    String id = Herramientas.leerTexto("ID huésped:");
    String nom = Herramientas.leerTexto("Nombres:");
    String ape = Herramientas.leerTexto("Apellidos:");
    String tel = Herramientas.leerTexto("Teléfono:");
    String cor = Herramientas.leerTexto("Correo:");
    String fn = Herramientas.leerTexto("Fecha nacimiento:");
    String nac = Herramientas.leerTexto("Nacionalidad:");

 if (sistema.existeHuesped(id)) {
     
    JOptionPane.showMessageDialog(this, "El ID ya existe, usa otro.");
    return;
}
 
    sistema.agregarHuesped(new cHuesped(dni, id, nom, ape, tel, cor, fn, nac));

    javax.swing.JOptionPane.showMessageDialog(this, "Huésped registrado.");    }//GEN-LAST:event_btnRegistratHActionPerformed

    private void btnBuscarHActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarHActionPerformed
    String id = Herramientas.leerTexto("ID huésped:");

    cHuesped h = sistema.buscarHuespedPorID(id);

    if (h == null) {
        javax.swing.JOptionPane.showMessageDialog(this, "No encontrado.");
    } else {
        javax.swing.JOptionPane.showMessageDialog(this, h.obtenerDatos());
    }    }//GEN-LAST:event_btnBuscarHActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed




    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarH;
    private javax.swing.JButton btnRegistratH;
    private javax.swing.JButton btnVolver;
    // End of variables declaration//GEN-END:variables
}
