/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.conductorBD;
import modelo.usuario;
import modelo.usuarioDB;
import vista.FRNConductores;
import vista.FRNLogin;
import vista.FRNRegistro;

/**
 *
 * @author fckdn
 */
public class loginControl implements ActionListener{
    private FRNLogin ventana;
    private usuarioDB usuariodb;
    
    public loginControl(FRNLogin ventana, usuarioDB usuariodb){
        this.ventana = ventana;
        this.usuariodb = usuariodb;
        this.ventana.btnInicio.addActionListener(this);
        this.ventana.btnRegistroLog.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == ventana.btnInicio){
            iniciarSesion();
        }else if(e.getSource() == ventana.btnRegistroLog){
            registro();
        }
        
    }
    
    private void iniciarSesion(){
        String usuario = ventana.txtUsuario.getText().trim();
        String password = new String(ventana.txtPass.getText());
        
        if(usuario.isEmpty() || password.isEmpty()){
            JOptionPane.showMessageDialog(ventana, "Ingresa todos los campos");
            return;
        }
        
        usuario usuarioEncontrado = usuariodb.validarLogin(usuario, password);
        
        if(usuarioEncontrado != null){
            JOptionPane.showMessageDialog(ventana, "Bienvenido " + usuarioEncontrado.getUsuario());
            iniciarSistema();
            
        }else{
            JOptionPane.showMessageDialog(ventana, "Contraseña o usuario incorrecto");
        }
    }
    
    private void registro(){
        FRNRegistro ventanaRegistro = new FRNRegistro();
        registroControl controladorRegistro = new registroControl(ventanaRegistro, usuariodb);
        
        ventanaRegistro.setLocationRelativeTo(null);
        ventanaRegistro.setVisible(true);
        
        ventana.dispose();
    }
    private void iniciarSistema(){
        FRNConductores vistaMenu = new FRNConductores();
        conductorBD conductordb = new conductorBD();
        
        conductorControl controladorConductor = new conductorControl(vistaMenu, conductordb);
        
                
        vistaMenu.setLocationRelativeTo(null);
        vistaMenu.setVisible(true);
                
        ventana.dispose();
    }
}
