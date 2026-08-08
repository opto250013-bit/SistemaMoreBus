package controlador;
 
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.usuario;
import modelo.usuarioDB;
import vista.FRNLogin;
import vista.FRNRegistro;
 
/**
 *
 * @author fckdn
 */
public class registroControl implements ActionListener{
    private FRNRegistro ventana;
    private usuarioDB usuariodb;
    
    public registroControl(FRNRegistro ventana, usuarioDB usuariodb){
        this.ventana = ventana;
        this.usuariodb = usuariodb;
        this.ventana.btnInicio.addActionListener(this);
    }
    
    @Override
    public void actionPerformed(ActionEvent e){
        if(e.getSource() == ventana.btnInicio){
            registrarUsuario();
        }
    }
    
    private void registrarUsuario(){
        String usuarioTexto = ventana.txtUsuario.getText().trim();
        String passwordTexto = new String(ventana.txtPass.getPassword());
        String rolTexto = ventana.txtRol.getText().trim();
        
        if(usuarioTexto.isEmpty() || passwordTexto.isEmpty() || rolTexto.isEmpty()){
            JOptionPane.showMessageDialog(ventana, "Ingresa todos los campos");
            return;
        }
        
        if(usuariodb.existeUsuario(usuarioTexto)){
            JOptionPane.showMessageDialog(ventana, "Ese usuario ya existe, elige otro nombre");
            return;
        }
        
        usuario nuevoUsuario = new usuario(0, usuarioTexto, passwordTexto, rolTexto);
        boolean registrado = usuariodb.registrarUsuario(nuevoUsuario);
        
        if(registrado){
            JOptionPane.showMessageDialog(ventana, "Cuenta creada con éxito");
            
            FRNLogin ventanaLogin = new FRNLogin();
            loginControl controladorLogin = new loginControl(ventanaLogin, usuariodb);
            
            ventanaLogin.setLocationRelativeTo(null);
            ventanaLogin.setVisible(true);
            
            ventana.dispose();
        }else{
            JOptionPane.showMessageDialog(ventana, "Ocurrió un error al crear la cuenta");
        }
    }
}