/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author Usuario
 */

import java.awt.event.ActionListener;
import modelo.conductorBD;
import modelo.conductor;
import vista.FRNConductores;
import java.util.List;
import javax.swing.JTable;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.quejaBD;
import vista.FRNGestionConductores;
import vista.FRNGestionQuejas;
import vista.FRNQuejas;

public class conductorControl implements ActionListener{
    
    private FRNConductores ventana;
    private conductorBD conductorbd;
    
    public conductorControl(FRNConductores ventana, conductorBD conductorbd){
        
        this.ventana = ventana;
        this.conductorbd = conductorbd;
        this.ventana.btnGestion.addActionListener(this);
        this.ventana.btnGestionQuejas.addActionListener(this);
        this.ventana.btnRegistro.addActionListener(this);
        this.ventana.btnguardar.addActionListener(this);
        
        mostrarConductor();
     
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == ventana.btnguardar){
            guardarConductor();
        }
        if(e.getSource() == ventana.btnGestion){
            irGestionConductores();
        }
        if(e.getSource() == ventana.btnGestionQuejas){
            irGestionQuejas();
        }
        if(e.getSource() == ventana.btnRegistro){
            irRegistroQuejas();
        }
    }
    
    private void guardarConductor(){
        
        String nombre = ventana.txtnombre.getText().trim();
        String licencia = ventana.txtlicencia.getText().trim();
        String telefono = ventana.txtTelefono.getText().trim();
        String edad = ventana.spnedad.getValue().toString();
        String ruta = ventana.cmbruta.getSelectedItem().toString();
        
        conductor conductor = new conductor(nombre, licencia, telefono, edad, ruta);
        
        boolean resultado = conductorbd.insertar(conductor);
        
        if(resultado){
            JOptionPane.showMessageDialog(ventana, "Registro exitoso");
            limpiarCampos();
            mostrarConductor();
        }else{
            JOptionPane.showMessageDialog(ventana, "Error al registrar");
        }
    }
    
    private void mostrarConductor(){
        DefaultTableModel modelo = new DefaultTableModel();
         
        modelo.addColumn("ID");
        modelo.addColumn("Nombre");
        modelo.addColumn("Licencia");
        modelo.addColumn("Telefono");
        modelo.addColumn("Edad");
        modelo.addColumn("Ruta"); 
        
        List<conductor> listaConductores = conductorbd.consultarConductores();
        
        for(conductor conductor : listaConductores){
            Object[] fila = {
                
                conductor.getId(),
                conductor.getNombre(),
                conductor.getLicencia(),
                conductor.getTelefono(),
                conductor.getEdad(),
                conductor.getRuta()
            };
            modelo.addRow(fila);
        }
        
        JTable tablaCon = new JTable(modelo);
        
        ventana.panetabla.setViewportView(tablaCon);
    }   
    
    private void limpiarCampos(){
        ventana.txtnombre.setText("");
        ventana.txtlicencia.setText("");
        ventana.txtTelefono.setText("");
        ventana.spnedad.setValue(0);
        ventana.cmbruta.setSelectedIndex(0);
    }
    
    private void irGestionConductores(){
        FRNGestionConductores ventanaSig = new FRNGestionConductores();
        conductorBD conductordb = new conductorBD();
        
        GestionConductorController controlGestion = new GestionConductorController(ventanaSig, conductordb);    
        
        ventanaSig.setLocationRelativeTo(null);
        ventanaSig.setVisible(true);
                
        ventana.dispose();
    }
    
    private void irGestionQuejas(){
        FRNGestionQuejas ventanaSig = new FRNGestionQuejas();
        quejaBD quejadb = new quejaBD();
        
        GestionQuejaController controlGestion = new GestionQuejaController(ventanaSig, quejadb);    
        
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