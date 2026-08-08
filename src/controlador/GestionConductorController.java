/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.conductor;
import modelo.conductorBD;
import modelo.quejaBD;
import vista.FRNConductores;
import vista.FRNGestionConductores;
import vista.FRNGestionQuejas;
import vista.FRNQuejas;
 

public class GestionConductorController implements ActionListener {
    private FRNGestionConductores ventana;
    private conductorBD conductorbd;
    private JTable tabla;
    private int idSeleccionado = -1;
 
    // constructor
    public GestionConductorController(FRNGestionConductores ventana, conductorBD conductorbd) {
        this.ventana = ventana;
        this.conductorbd = conductorbd;
        this.ventana.btnActualizar.addActionListener(this);
        this.ventana.btnEliminar.addActionListener(this);
        this.ventana.btnLimpiar.addActionListener(this);
        this.ventana.btnGestionQuejas.addActionListener(this);
        this.ventana.btnRegistroConductores.addActionListener(this);
        this.ventana.btnRegistroQuejas.addActionListener(this);
        
        
        mostrarConductores();
    }
 
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == ventana.btnActualizar) {
            actualizarConductor();
        }
        if (e.getSource() == ventana.btnEliminar) {
            eliminarConductor();
        }
        if (e.getSource() == ventana.btnLimpiar) {
            limpiarCampos();
        }
        if (e.getSource() == ventana.btnGestionQuejas) {
            irGestionQuejas();
        }
        if (e.getSource() == ventana.btnRegistroConductores) {
            irRegistroConductores();
        }
        if (e.getSource() == ventana.btnRegistroQuejas) {
            irRegistroQuejas();
        }
    }
 
    // Metodo para detectar clic en tabla
    private void seleccionTabla() {
        tabla.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting()) {
                cargarConductores(); 
            }
        });
    }
 
    // Metodo para cargar los conductores seleccionados en la tabla
    private void cargarConductores() {
        int fila = tabla.getSelectedRow();
 
        if (fila == -1) {
            return;
        }
 
        // obtener los valores desde la tabla
        idSeleccionado = Integer.parseInt(tabla.getValueAt(fila, 0).toString());
        String nombre = tabla.getValueAt(fila, 1).toString();
        String licencia = tabla.getValueAt(fila, 2).toString();
        String telefono = tabla.getValueAt(fila, 3).toString();
        String edad = tabla.getValueAt(fila, 4).toString();
        String ruta = tabla.getValueAt(fila, 5).toString();
 
        // Mostrar los datos al usuario
        ventana.txtnombre.setText(nombre);
        ventana.txtlicencia.setText(licencia);
        ventana.txtTelefono.setText(telefono);
        ventana.spnedad.setValue(Integer.parseInt(edad));
        ventana.cmbruta.setSelectedItem(ruta);
    }
 
    // METODO CREAR TABLA
    private void mostrarConductores() {
        DefaultTableModel modelo = new DefaultTableModel();
 
        // Añadir columnas en la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Licencia");
        modelo.addColumn("Telefono");
        modelo.addColumn("Edad");
        modelo.addColumn("Ruta");
 
        List<conductor> listaConductores = conductorbd.consultarConductores();
        // ciclo para recorrer la lista de conductores
        for (conductor c : listaConductores) {
            Object[] fila = {
                c.getId(),
                c.getNombre(),
                c.getLicencia(),
                c.getTelefono(),
                c.getEdad(),
                c.getRuta(),
            };
            modelo.addRow(fila);
        }
 
        // Crear la tabla
        tabla = new JTable(modelo);
 
        // Usar JScrollPane para mostrar la tabla
        ventana.panetabla.setViewportView(tabla);
        seleccionTabla();
    }
 
    // METODO PARA ACTUALIZAR UN REGISTRO
    private void actualizarConductor() {
 
        // Validar si un ID fue seleccionado
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(ventana, "SELECCIONA UN REGISTRO");
            return;
        }
 
        // OBTENER LOS DATOS DESDE LA VENTANA
        String nombre = ventana.txtnombre.getText().trim();
        String licencia = ventana.txtlicencia.getText().trim();
        String telefono = ventana.txtTelefono.getText().trim();
        String edad = ventana.spnedad.getValue().toString();
        String ruta = ventana.cmbruta.getSelectedItem().toString();
 
        if (nombre.isEmpty() || licencia.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "Completa todos los campos");
            return;
        }
 
        conductor c = new conductor(idSeleccionado, nombre, licencia, telefono, edad, ruta);
 
        boolean actualizar = conductorbd.actualizar(c);
 
        if (actualizar) {
            JOptionPane.showMessageDialog(ventana, "Actualizacion exitosa");
            mostrarConductores();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(ventana, "Error al actualizar los Datos");
        }
    }
 
    // METODO PARA ELIMINAR REGISTROS
    public void eliminarConductor() {
 
        // VALIDAR SI HAY UN ID SELECCIONADO
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(ventana, "Selecciona un registro");
            return;
        }
 
        // HACER LA CONFIRMACION DEL REGISTRO
        int confirmacion = JOptionPane.showConfirmDialog(ventana, "¿Deseas Eliminar al Conductor?",
                "Confirma la Eliminacion", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
 
        // SI LA CONFIRMACION ES DIFERENTE DE "SI" ENTONCES NO SE HACE NADA
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
 
        boolean eliminacion = conductorbd.eliminar(idSeleccionado);
 
        if (eliminacion) {
            JOptionPane.showMessageDialog(ventana, "Eliminacion de manera exitosa");
            mostrarConductores();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(ventana, "ERROR AL HACER LA ELIMINACION");
        }
    }
 
    // Metodo para limpiar campos
    private void limpiarCampos() {
 
        idSeleccionado = -1;
 
        ventana.txtnombre.setText("");
        ventana.txtlicencia.setText("");
        ventana.txtTelefono.setText("");
        ventana.spnedad.setValue(0);
        ventana.cmbruta.setSelectedIndex(0);
 
        if (tabla != null) {
            tabla.clearSelection();
        }
    }
    
    private void irGestionQuejas(){
        FRNGestionQuejas ventanaSig = new FRNGestionQuejas();
        quejaBD quejadb = new quejaBD();
        
        GestionQuejaController controlGestion = new GestionQuejaController(ventanaSig, quejadb);    
        
        ventanaSig.setLocationRelativeTo(null);
        ventanaSig.setVisible(true);
                
        ventana.dispose();
    }
    
    private void irRegistroConductores(){
        FRNConductores ventanaSig = new FRNConductores();
        conductorBD conductordb = new conductorBD();
        
        conductorControl controlGestion = new conductorControl(ventanaSig, conductordb);    
        
        ventanaSig.setLocationRelativeTo(null);
        ventanaSig.setVisible(true);
                
        ventana.dispose();
    }
    
    private void irRegistroQuejas(){
        FRNQuejas ventanaSig = new FRNQuejas();
        quejaBD quejadb = new quejaBD();
        
        quejaControl controlGestion = new quejaControl(ventanaSig, quejadb);    
        
        ventanaSig.setLocationRelativeTo(null);
        ventanaSig.setVisible(true);
                
        ventana.dispose();
    }
}