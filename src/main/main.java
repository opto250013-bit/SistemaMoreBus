/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author Usuario
 */
import controlador.loginControl;
import vista.FRNLogin;
import modelo.usuarioDB;


public class main {
    public static void main(String[] args){
        FRNLogin ventana = new FRNLogin();
        usuarioDB usuariodb = new usuarioDB();
        
        loginControl controlador = new loginControl(ventana, usuariodb);
        
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
   
    }
    
    
        
}