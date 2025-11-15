


package libros_destacados;

import Service.LibroService;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Model.Libro;



public class FrmLibros extends javax.swing.JFrame {

    private LibroService libroService;  // <-- NUEVO

    public FrmLibros() {
        initComponents();
        this.setLocationRelativeTo(null);
        libroService = new LibroService();
        cargarTablaLibros();
    }
    
        private void cargarTablaLibros() {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Titulo");
        modelo.addColumn("Autor");
        modelo.addColumn("Anio");
        modelo.addColumn("Editorial");
        modelo.addColumn("Destacado");

        try {
            List<Libro> lista = libroService.listarTodos();
            for (Libro l : lista) {
                Object[] fila = new Object[6];
                fila[0] = l.getIdLibro();
                fila[1] = l.getTitulo();
                fila[2] = l.getAutor();
                fila[3] = l.getAnio();
                fila[4] = l.getEditorial();
                fila[5] = l.isDestacado() ? "SI" : "NO";
                modelo.addRow(fila);
            }
            tblLibros.setModel(modelo);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar libros: " + e.getMessage());
        }
    }

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblLibros = new javax.swing.JTable();
        btnCargar = new javax.swing.JButton();
        btnFavorito = new javax.swing.JButton();
        btnVerDestacados = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        lblTitulo.setFont(new java.awt.Font("Segoe UI Black", 0, 24)); // NOI18N
        lblTitulo.setText("Catalogo de libros");

        tblLibros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblLibros);

        btnCargar.setText("Cargar libros");
        btnCargar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCargarActionPerformed(evt);
            }
        });

        btnFavorito.setText("Marcar / Quitar favorito");
        btnFavorito.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFavoritoActionPerformed(evt);
            }
        });

        btnVerDestacados.setText("Ver destacados");
        btnVerDestacados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerDestacadosActionPerformed(evt);
            }
        });

        btnNuevo.setText("Nuevo libro");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(btnCargar)
                        .addGap(36, 36, 36)
                        .addComponent(btnFavorito)
                        .addGap(59, 59, 59)
                        .addComponent(btnVerDestacados))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(146, 146, 146)
                        .addComponent(lblTitulo))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnNuevo)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 424, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(60, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(lblTitulo)
                .addGap(13, 13, 13)
                .addComponent(btnNuevo)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCargar)
                    .addComponent(btnFavorito)
                    .addComponent(btnVerDestacados))
                .addContainerGap(81, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCargarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarActionPerformed
        // TODO add your handling code here:
                cargarTablaLibros();

    }//GEN-LAST:event_btnCargarActionPerformed

    private void btnFavoritoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFavoritoActionPerformed
        // TODO add your handling code here:
        int fila = tblLibros.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un libro.");
            return;
        }

        int idLibro = (int) tblLibros.getValueAt(fila, 0);
        String valorDestacado = tblLibros.getValueAt(fila, 5).toString();
        boolean esDestacado = valorDestacado.equalsIgnoreCase("SI");

        boolean nuevoEstado = !esDestacado; // cambiar de SI a NO o al reves

        try {
            libroService.actualizarDestacado(idLibro, nuevoEstado);
            JOptionPane.showMessageDialog(this,
                    nuevoEstado ? "Libro marcado como favorito." : "Libro quitado de favoritos.");
            cargarTablaLibros();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar favorito: " + e.getMessage());
        }
    }//GEN-LAST:event_btnFavoritoActionPerformed

    private void btnVerDestacadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerDestacadosActionPerformed
        // TODO add your handling code here:
          FrmLibrosDestacados frm = new FrmLibrosDestacados();
        frm.setVisible(true);
    }//GEN-LAST:event_btnVerDestacadosActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
           FrmNuevoLibro frm = new FrmNuevoLibro();
    frm.setVisible(true);
    }//GEN-LAST:event_btnNuevoActionPerformed

  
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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmLibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmLibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmLibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmLibros.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmLibros().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCargar;
    private javax.swing.JButton btnFavorito;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnVerDestacados;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTable tblLibros;
    // End of variables declaration//GEN-END:variables
}
