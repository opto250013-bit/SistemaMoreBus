/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class conductor {
    
    private int id;
    private String nombre;
    private String licencia;
    private String telefono;
    private String edad;
    private String ruta;
    
    public conductor (){}
    
    public conductor(String nombre, String licencia, String telefono, String edad, String ruta){
       
        this.nombre = nombre;
        this.licencia = licencia;
        this.telefono = telefono;
        this.edad = edad;
        this.ruta = ruta;
        
    }
    
     public conductor(int id, String nombre, String licencia, String telefono, String edad, String ruta){
        
        this.id = id;
        this.nombre = nombre;
        this.licencia = licencia;
        this.telefono = telefono;
        this.edad = edad;
        this.ruta = ruta;
        
    }
        
     
        public int getId(){
            return id;
        }
                
        public void setId(int id){
            this.id = id;
        }

         public String getNombre() {
            return nombre;
        }

         public void setNombre(String nombre) {
            this.nombre = nombre;
        }
         
        public String getLicencia(){
            return licencia;
        }
        
        public void setLicencia(String licencia){
            this.licencia = licencia;
        }
        
        public String getTelefono(){
            return telefono;
        }
        
        public void setTelefono(String telefono){
            this.telefono = telefono;
        }
        
        public String getEdad(){
            return edad;
        }
        
        public void setEdad(String edad){
            this.edad = edad;
        }
        public String getRuta(){
            return ruta;
        }
        
        public void setRuta(String ruta){
            this.ruta = ruta;
        }
        
}