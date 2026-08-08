package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.conductorBD;
import modelo.queja;
import modelo.quejaBD;
import vista.FRNConductores;
import vista.FRNGestionConductores;
import vista.FRNGestionQuejas;
import vista.FRNQuejas;
 
/**
 *
 * @author rousc
 */
public class GestionQuejaController implements ActionListener {
    private FRNGestionQuejas ventana;
    private quejaBD quejabd;
    private JTable tabla;
    private int idSeleccionado = -1;
 
    // constructor
    public GestionQuejaController(FRNGestionQuejas ventana, quejaBD quejabd) {
        this.ventana = ventana;
        this.quejabd = quejabd;
        this.ventana.btnActualizar.addActionListener(this);
        this.ventana.btnLimpiar.addActionListener(this);
        this.ventana.btnGestionConductores.addActionListener(this);
        this.ventana.btnRegistro.addActionListener(this);
        this.ventana.btnRegistroConductores.addActionListener(this);
        
        
        mostrarQuejas();
    }
 
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == ventana.btnActualizar) {
            actualizarQueja();
        }
        if (e.getSource() == ventana.btnLimpiar) {
            limpiarCampos();
        }
        if (e.getSource() == ventana.btnGestionConductores) {
            irGestionConductores();
        }
        if (e.getSource() == ventana.btnRegistro) {
            irRegistro();
        }
        if (e.getSource() == ventana.btnRegistroConductores) {
            irRegistroConductores();
        }
    }
 
    // Metodo para detectar clic en tabla
    private void seleccionTabla() {
        tabla.getSelectionModel().addListSelectionListener(evento -> {
            if (!evento.getValueIsAdjusting()) {
                cargarQuejas(); // <-- AQUI SE CARGAN LOS DATOS
            }
        });
    }
 
    // Metodo para cargar la queja seleccionada en la tabla
    private void cargarQuejas() {
        int fila = tabla.getSelectedRow();
 
        if (fila == -1) {
            return;
        }
 
        // obtener los valores desde la tabla
        idSeleccionado = Integer.parseInt(tabla.getValueAt(fila, 0).toString());
        String nombreConductor = tabla.getValueAt(fila, 1).toString();
        String placa = tabla.getValueAt(fila, 2).toString();
        String ruta = tabla.getValueAt(fila, 3).toString();
        String fecha = tabla.getValueAt(fila, 4).toString();
        String comentario = tabla.getValueAt(fila, 5).toString();
 
        // Mostrar los datos al usuario
        ventana.txtConductor.setText(nombreConductor);
        ventana.txtPlaca.setText(placa);
        ventana.cmbRuta.setSelectedItem(ruta);
        ventana.txtFecha.setText(fecha);
        ventana.txtComentario.setText(comentario);
    }
 
    // METODO CREAR TABLA
    private void mostrarQuejas() {
        DefaultTableModel modelo = new DefaultTableModel();
 
        // Añadir columnas en la tabla
        modelo.addColumn("ID");
        modelo.addColumn("Conductor");
        modelo.addColumn("Placa");
        modelo.addColumn("Ruta");
        modelo.addColumn("Fecha");
        modelo.addColumn("Comentario");
 
        List<queja> listaQuejas = quejabd.consultarQuejas();
        // ciclo para recorrer la lista de quejas
        for (queja q : listaQuejas) {
            Object[] fila = {
                q.getId(),
                q.getnombreConductor(),
                q.getplaca(),
                q.getRuta(),
                q.getfecha(),
                q.getcomentario(),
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
    private void actualizarQueja() {
 
        // Validar si un ID fue seleccionado
        if (idSeleccionado == -1) {
            JOptionPane.showMessageDialog(ventana, "SELECCIONA UN REGISTRO");
            return;
        }
 
        // OBTENER LOS DATOS DESDE LA VENTANA
        String nombreConductor = ventana.txtConductor.getText().trim();
        String placa = ventana.txtPlaca.getText().trim();
        String ruta = ventana.cmbRuta.getSelectedItem().toString();
        String fecha = ventana.txtFecha.getText().trim();
        String comentario = ventana.txtComentario.getText().trim();
 
        if (nombreConductor.isEmpty() || placa.isEmpty() || fecha.isEmpty() || comentario.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "Completa todos los campos");
            return;
        }
 
        queja q = new queja(idSeleccionado, nombreConductor, placa, ruta, fecha, comentario);
 
        boolean actualizar = quejabd.actualizar(q);
 
        if (actualizar) {
            JOptionPane.showMessageDialog(ventana, "Actualizacion exitosa");
            mostrarQuejas();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(ventana, "Error al actualizar los Datos");
        }
    }
 
    
 
    // Metodo para limpiar campos
    private void limpiarCampos() {
 
        idSeleccionado = -1;
 
        ventana.txtConductor.setText("");
        ventana.txtPlaca.setText("");
        ventana.cmbRuta.setSelectedIndex(0);
        ventana.txtFecha.setText("");
        ventana.txtComentario.setText("");
 
        if (tabla != null) {
            tabla.clearSelection();
        }
    }
    
    private void irGestionConductores(){
        FRNGestionConductores ventanaSig = new FRNGestionConductores();
        conductorBD conductordb = new conductorBD();
        
        GestionConductorController controlGestion = new GestionConductorController(ventanaSig, conductordb);    
        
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
    
    private void irRegistro(){
        FRNQuejas ventanaSig = new FRNQuejas();
        quejaBD quejadb = new quejaBD();
        
        quejaControl controlGestion = new quejaControl(ventanaSig, quejadb);    
        
        ventanaSig.setLocationRelativeTo(null);
        ventanaSig.setVisible(true);
                
        ventana.dispose();
    }
}