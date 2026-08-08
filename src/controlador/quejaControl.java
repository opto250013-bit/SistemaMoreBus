/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author Usuario
 */
import vista.FRNQuejas;
import modelo.quejaBD;
import modelo.queja;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.JTable;
import modelo.conductorBD;
import vista.FRNConductores;
import vista.FRNGestionConductores;
import vista.FRNGestionQuejas;


public class quejaControl implements ActionListener {
    
    private FRNQuejas ventana;
    private quejaBD quejabd;
    
    public quejaControl (FRNQuejas ventana, quejaBD quejabd){
        
        this.ventana = ventana;
        this.quejabd = quejabd;
        this.ventana.btnGestion.addActionListener(this);
        this.ventana.btnRegistro.addActionListener(this);
        this.ventana.btnGestionConductores.addActionListener(this);
        this.ventana.btnGuardar.addActionListener(this);
        
        mostrarQueja();
    }
   
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == ventana.btnGuardar){
            guardarQueja();
        }
        if(e.getSource() == ventana.btnGestion){
            irGestionQuejas();
        }
        if(e.getSource() == ventana.btnRegistro){
            irRegistroConductores();
        }
        if(e.getSource() == ventana.btnGestionConductores){
            irGestionConductores();
        }
        
    }
    
    private void guardarQueja(){
        
        String nombreConductor = ventana.txtConductor.getText().trim();
        String placa = ventana.txtPlaca.getText().trim();
        String ruta = ventana.cmbRuta.getSelectedItem().toString();
        String fecha = ventana.txtFecha.getText().trim();
        String comentario = ventana.txtComentario.getText().trim();
        
        queja queja = new queja(nombreConductor, placa, ruta, fecha, comentario);
        
        boolean resultado = quejabd.insertar(queja);
        
        if(resultado){
            JOptionPane.showMessageDialog(ventana, "Registro exitoso");
            limpiarCampos();
            mostrarQueja();
        }else{
            JOptionPane.showMessageDialog(ventana, "Error al registrar");
        }
    }
    
    private void mostrarQueja(){
        DefaultTableModel modelo = new DefaultTableModel();
         
        modelo.addColumn("ID");
        modelo.addColumn("Nombre del conductor");
        modelo.addColumn("Placa");
        modelo.addColumn("Ruta");
        modelo.addColumn("Fecha");
        modelo.addColumn("Comentario"); 
        
        List<queja> listaQuejas = quejabd.consultarQuejas();
        
        for(queja queja : listaQuejas){
            Object[] fila = {
                
                queja.getId(),
                queja.getnombreConductor(),
                queja.getplaca(),
                queja.getRuta(),
                queja.getfecha(),
                queja.getcomentario()
            };
            modelo.addRow(fila);
        }
        
        JTable tablaQueja = new JTable(modelo);
        
        ventana.panetabla.setViewportView(tablaQueja);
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
    
    private void irGestionConductores(){
        FRNGestionConductores ventanaSig = new FRNGestionConductores();
        conductorBD conductordb = new conductorBD();
        
        GestionConductorController controlGestion = new GestionConductorController(ventanaSig, conductordb);    
        
        ventanaSig.setLocationRelativeTo(null);
        ventanaSig.setVisible(true);
                
        ventana.dispose();
    }
    
    private void limpiarCampos(){
        ventana.txtConductor.setText("");
        ventana.txtPlaca.setText("");
        ventana.txtFecha.setText("");
        ventana.txtComentario.setText("");
        ventana.cmbRuta.setSelectedIndex(0);
    }
}