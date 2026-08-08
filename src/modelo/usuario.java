/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author fckdn
 */
public class usuario {
    
    private int idUsuario;
    private String usuario;
    private String password;
    private String rol;
    
    public usuario(){};
    
    public usuario(int idUsuario, String usuario, String password, String rol){
    this.idUsuario = idUsuario;
    this.usuario = usuario;
    this.password = password;
    this.rol = rol;
    
    }
    
    public int getIDusuario() {
        return idUsuario;
    }

    public void setIDusuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }
    
    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
    
    
}
