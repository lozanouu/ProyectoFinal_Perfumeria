
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;


import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;
import modelo.Producto;
import modelo.Perfume;
import modelo.ProductoCuidado;
import modelo.Venta;
import java.io.*;

/**
 *
 * @author ADMINISTRADOR
 */


public final class Menu extends javax.swing.JFrame {
    
    private final ArrayList<Producto> productos = new ArrayList<>();
    private final ArrayList<Venta> ventas = new ArrayList<>();

    public void agregarProducto(Producto p) {
        productos.add(p);
        actualizarTabla();
    }

    public void eliminarProducto(Producto p) {
        productos.remove(p);
        actualizarTabla();
    }

    public boolean existeProducto(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    public void registrarVenta(Venta v) {
        ventas.add(v);
        guardarVentasEnArchivo();
    }

    public boolean existeCupon(String codigo) {
        for (Venta v : ventas) {
            if (v.getCupon() != null && v.getCupon().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Venta> getVentas() {
        return ventas;
    }

    public void actualizarTabla() {
        DefaultTableModel modelo = (DefaultTableModel) tablaProductos.getModel();
        modelo.setRowCount(0);
        for (Producto p : productos) {
            String tipo = (p instanceof Perfume) ? "Perfume" : "Producto de Cuidado";
            modelo.addRow(new Object[]{p.getId(), p.getNombre(), tipo, p.getPrecio(), p.getStock()});
        }
        guardarEnArchivo();
    }
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Menu.class.getName());

    /**
     * Creates new form Menu
     */
    public Menu() {
        initComponents();
        aplicarResaltado();
        aplicarEstilos();
        cargarDesdeArchivo();
        cargarVentasDesdeArchivo();
        actualizarTabla();
    }

    private void aplicarEstilos() {
        bAgregar.setBackground(new java.awt.Color(67, 160, 71));
        bAgregar.setForeground(java.awt.Color.WHITE);
        bAgregar.setFont(bAgregar.getFont().deriveFont(java.awt.Font.BOLD));

        bVender.setBackground(new java.awt.Color(30, 136, 229));
        bVender.setForeground(java.awt.Color.WHITE);
        bVender.setFont(bVender.getFont().deriveFont(java.awt.Font.BOLD));

        bEditar.setBackground(new java.awt.Color(251, 140, 0));
        bEditar.setForeground(java.awt.Color.WHITE);
        bEditar.setFont(bEditar.getFont().deriveFont(java.awt.Font.BOLD));

        bEliminar.setBackground(new java.awt.Color(229, 57, 53));
        bEliminar.setForeground(java.awt.Color.WHITE);
        bEliminar.setFont(bEliminar.getFont().deriveFont(java.awt.Font.BOLD));

        bVentas.setBackground(new java.awt.Color(94, 53, 177));
        bVentas.setForeground(java.awt.Color.WHITE);
        bVentas.setFont(bVentas.getFont().deriveFont(java.awt.Font.BOLD));

        tablaProductos.setRowHeight(24);
        tablaProductos.getTableHeader().setBackground(new java.awt.Color(55, 71, 79));
        tablaProductos.getTableHeader().setForeground(java.awt.Color.WHITE);
        tablaProductos.getTableHeader().setFont(tablaProductos.getTableHeader().getFont().deriveFont(java.awt.Font.BOLD));
    }
    
    private void guardarEnArchivo() {
    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("inventario.dat"))) {
        oos.writeObject(productos);
    } catch (IOException e) {
        JOptionPane.showMessageDialog(this, "Error al guardar: " + e.getMessage());
    }
    }

    //El motorcito
        @SuppressWarnings("unchecked")
        private void cargarDesdeArchivo() {
        File archivo = new File("inventario.dat");
        if (archivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
                ArrayList<Producto> cargados = (ArrayList<Producto>) ois.readObject();
                productos.clear();
                productos.addAll(cargados);
                Producto.sincronizarContador(productos);
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(this, "Error al cargar: " + e.getMessage());
            }
        }
    }
    
    private void guardarVentasEnArchivo() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("ventas.dat"))) {
            oos.writeObject(ventas);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar ventas: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarVentasDesdeArchivo() {
        File archivo = new File("ventas.dat");
        if (archivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
                ArrayList<Venta> cargadas = (ArrayList<Venta>) ois.readObject();
                ventas.clear();
                ventas.addAll(cargadas);
                Venta.sincronizarContador(ventas);
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(this, "Error al cargar ventas: " + e.getMessage());
            }
        }
    }

    private void aplicarResaltado() {
    tablaProductos.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
        
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                java.awt.Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                if (row < productos.size() && productos.get(row).tieneStockBajo()) {
                    c.setBackground(isSelected ? java.awt.Color.ORANGE : new java.awt.Color(255, 200, 200));
                } else {
                    c.setBackground(isSelected ? table.getSelectionBackground() : java.awt.Color.WHITE);
                }
                return c;
            }
        
    }   );
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        bAgregar = new javax.swing.JButton();
        bVender = new javax.swing.JButton();
        bEditar = new javax.swing.JButton();
        bEliminar = new javax.swing.JButton();
        bVentas = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaProductos = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        bAgregar.setText("AGREGAR");
        bAgregar.addActionListener(this::bAgregarActionPerformed);

        bVender.setText("VENDER");
        bVender.addActionListener(this::bVenderActionPerformed);

        bEditar.setText("EDITAR");
        bEditar.addActionListener(this::bEditarActionPerformed);

        bEliminar.setText("ELIMINAR");
        bEliminar.addActionListener(this::bEliminarActionPerformed);

        bVentas.setText("VENTAS");
        bVentas.addActionListener(this::bVentasActionPerformed);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Inventario"));

        tablaProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Tipo", "Precio", "Stock"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tablaProductos);

        jScrollPane2.setViewportView(jScrollPane1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 534, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 532, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(bVender, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(bEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(bEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(bVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(bAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bVender, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(bVentas, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(52, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bAgregarActionPerformed
        jdAgregar dialogo = new jdAgregar(this, true, this);
        dialogo.setVisible(true);
    
    }//GEN-LAST:event_bAgregarActionPerformed

    private void bVenderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bVenderActionPerformed
        int fila = tablaProductos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto primero");
            return;
        }
        Producto seleccionado = productos.get(fila);
        jdVender dialogo = new jdVender(this, true, this, seleccionado);
        dialogo.setVisible(true);
    }//GEN-LAST:event_bVenderActionPerformed

    private void bEditarActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = tablaProductos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto primero");
            return;
        }
        Producto seleccionado = productos.get(fila);
        jdEditar dialogo = new jdEditar(this, true, this, seleccionado);
        dialogo.setVisible(true);
    }

    private void bEliminarActionPerformed(java.awt.event.ActionEvent evt) {
        int fila = tablaProductos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un producto primero");
            return;
        }
        Producto seleccionado = productos.get(fila);
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Eliminar " + seleccionado.getNombre() + " del inventario?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            eliminarProducto(seleccionado);
        }
    }

    private void bVentasActionPerformed(java.awt.event.ActionEvent evt) {
        jdVentas dialogo = new jdVentas(this, true, this);
        dialogo.setVisible(true);
    }

    /**
     * @param args the command line arguments
     */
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
        java.awt.EventQueue.invokeLater(() -> new Menu().setVisible(true));
    }

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bAgregar;
    private javax.swing.JButton bEditar;
    private javax.swing.JButton bEliminar;
    private javax.swing.JButton bVender;
    private javax.swing.JButton bVentas;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tablaProductos;
    // End of variables declaration//GEN-END:variables
}
