package controllers;

import java.awt.event.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import models.InventarioModelo;
import models.Producto;
import views.Inventario;

public class InventarioControlador implements ActionListener {
    private Inventario vista;
    private InventarioModelo modelo;

    public InventarioControlador(Inventario vista, InventarioModelo modelo) {
        this.vista = vista;
        this.modelo = modelo;

        // ENLAZAR TODOS LOS BOTONES
        this.vista.btnAgregar.addActionListener(this);
        this.vista.btnLimpiar.addActionListener(this);
        this.vista.btnEditar.addActionListener(this); 
        this.vista.btnBorrar.addActionListener(this); 
        this.vista.btnVender.addActionListener(this); 
        this.vista.btnEntrada.addActionListener(this);

        // ESCUCHAR CAMBIOS EN EL COMBO DE CATEGORÍA
        this.vista.cmbCate.addActionListener(e -> alternarVisibilidadTallas());

        // ESCUCHAR CLICS EN LA TABLA
        this.vista.jTable1.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                cargarDatosFormulario();
            }
        });
        
        // Estado inicial de la interfaz
        alternarVisibilidadTallas();
    }

    private void alternarVisibilidadTallas() {
        String categoria = vista.cmbCate.getSelectedItem().toString();
        // Ajustado al nombre que pusiste en tu diseño
        boolean esRopa = categoria.equalsIgnoreCase("Camiseta y pantaloneta");
        
        vista.lblTallaCamisas.setVisible(esRopa);
        vista.cmbTallaCamisas.setVisible(esRopa);
        
        vista.lblTallaZapatos.setVisible(!esRopa);
        vista.cmbTallaZapatos.setVisible(!esRopa);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vista.btnAgregar) ejecutarRegistro();
        if (e.getSource() == vista.btnEntrada) gestionarStock(true);
        if (e.getSource() == vista.btnVender) gestionarStock(false); 
        if (e.getSource() == vista.btnBorrar) eliminarRegistro(); 
        if (e.getSource() == vista.btnEditar) editarRegistro(); 
        if (e.getSource() == vista.btnLimpiar) limpiarCampos();
    }

    private void ejecutarRegistro() {
        try {
            String nombre = vista.txtNombrep.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(vista, "Ingrese el nombre del producto.");
                return;
            }
            
            String categoria = vista.cmbCate.getSelectedItem().toString();
            int cantidad = (int) vista.spnCant.getValue();
            
            // Decidir qué talla tomar basado en la categoría "Camiseta y pantaloneta"
            String talla = categoria.equalsIgnoreCase("Camiseta y pantaloneta") ? 
                           vista.cmbTallaCamisas.getSelectedItem().toString() : 
                           vista.cmbTallaZapatos.getSelectedItem().toString();
            
            double precio = Double.parseDouble(vista.txtPrecio.getText());

            modelo.agregarProducto(new Producto(nombre, categoria, talla, cantidad, precio));
            actualizarTabla();
            limpiarCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(vista, "Error: Verifique el precio y los campos.");
        }
    }

    private void gestionarStock(boolean esEntrada) {
        int fila = vista.jTable1.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un producto en la tabla.");
            return;
        }

        String input = JOptionPane.showInputDialog(vista, "Cantidad de unidades:");
        if (input != null) {
            try {
                int cant = Integer.parseInt(input);
                if (esEntrada) {
                    modelo.procesarEntrada(fila, cant);
                } else {
                    if (!modelo.procesarSalida(fila, cant)) {
                        JOptionPane.showMessageDialog(vista, "Stock insuficiente.");
                    }
                }
                actualizarTabla();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vista, "Ingrese un número válido.");
            }
        }
    }

    private void eliminarRegistro() {
        int fila = vista.jTable1.getSelectedRow();
        if (fila >= 0) {
            modelo.eliminarProducto(fila);
            actualizarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(vista, "Seleccione un registro para eliminar.");
        }
    }

    private void editarRegistro() {
        int fila = vista.jTable1.getSelectedRow();
        if (fila >= 0) {
            try {
                Producto p = modelo.getListaDeProductos().get(fila);
                p.setNombre(vista.txtNombrep.getText());
                p.setCategoria(vista.cmbCate.getSelectedItem().toString());
                
                String talla = p.getCategoria().equalsIgnoreCase("Camiseta y pantaloneta") ? 
                               vista.cmbTallaCamisas.getSelectedItem().toString() : 
                               vista.cmbTallaZapatos.getSelectedItem().toString();
                p.setTalla(talla);
                p.setPrecio(Double.parseDouble(vista.txtPrecio.getText()));
                
                actualizarTabla();
                JOptionPane.showMessageDialog(vista, "Producto actualizado.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vista, "Error al editar.");
            }
        }
    }

    private void actualizarTabla() {
        DefaultTableModel t = (DefaultTableModel) vista.jTable1.getModel();
        t.setRowCount(0);
        for (Producto p : modelo.getListaDeProductos()) {
            t.addRow(new Object[]{p.getNombre(), p.getCategoria(), p.getTalla(), p.getCantidad(), p.getPrecio()});
        }
    }

    private void cargarDatosFormulario() {
        int fila = vista.jTable1.getSelectedRow();
        if (fila >= 0) {
            vista.txtNombrep.setText(vista.jTable1.getValueAt(fila, 0).toString());
            vista.cmbCate.setSelectedItem(vista.jTable1.getValueAt(fila, 1).toString());
            vista.txtPrecio.setText(vista.jTable1.getValueAt(fila, 4).toString());
        }
    }

    private void limpiarCampos() {
        vista.txtNombrep.setText("");
        vista.txtPrecio.setText("");
        vista.spnCant.setValue(0);
        vista.jTable1.clearSelection();
    }

    public void iniciar() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }
}