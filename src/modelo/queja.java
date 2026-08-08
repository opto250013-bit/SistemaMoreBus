/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class queja {
    
    private int id;
    private String nombreConductor;
    private String placa;
    private String ruta;
    private String fecha;
    private String comentario;
    
    public queja(){}
    
    public queja(String nombreConductor, String placa, String ruta, String fecha, String comentario){
        
        this.nombreConductor = nombreConductor;
        this.placa = placa;
        this.ruta = ruta;
        this.fecha = fecha;
        this.comentario = comentario;
       
    }
    
    public queja(int id, String nombreConductor, String placa, String ruta, String fecha, String comentario){
        
        this.id = id;
        this.nombreConductor = nombreConductor;
        this.placa = placa;
        this.ruta = ruta;
        this.fecha = fecha;
        this.comentario = comentario;
       
    }
    
        public int getId(){
            return id;
        }
                
        public void setId(int id){
            this.id = id;
        }
        
        public String getnombreConductor(){
            return nombreConductor;
        }
                
        public void setnombreConductor(String nombreConductor){
            this.nombreConductor = nombreConductor;
        }
        
        public String getplaca(){
            return placa;
        }
                
        public void setplaca(String placa){
            this.placa = placa;
        }
        
        public String getRuta(){
            return ruta;
        }
        
        public void setRuta(String ruta){
            this.ruta = ruta;
        }
        
        public String getfecha(){
            return fecha;
        }
                
        public void setfecha(String fecha){
            this.fecha = fecha;
        }
        
        public String getcomentario(){
            return comentario;
        }
                
        public void setcomentario(String comentario){
            this.comentario = comentario;
        }
        
        
}