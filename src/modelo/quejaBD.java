/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
import conexion.conexionbd;
import java.util.List;
import java.sql.*;
import java.util.ArrayList;

public class quejaBD {
     
    public boolean insertar(queja queja){
        
        String sql_query = "INSERT INTO queja(nombreConductor, placa, ruta, fecha, comentario) VALUES (?, ?, ?, ?, ?)";
        
        try{
            
            Connection conn = conexionbd.conexion();
            
            PreparedStatement stmt = conn.prepareStatement(sql_query);
            
            stmt.setString(1, queja.getnombreConductor());
            stmt.setString(2, queja.getplaca());
            stmt.setString(3, queja.getRuta());
            stmt.setString(4, queja.getfecha());
            stmt.setString(5, queja.getcomentario());
            
            stmt.executeUpdate();
            
            stmt.close();
            conn.close();
            
            return true;
            
        }catch(SQLException e){
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
        
        
    }
        public List<queja> consultarQuejas(){
            List<queja> listaQuejas = new ArrayList<>();
            
            String query_sql = "SELECT * FROM queja";
            
            try{
                Connection conn = conexionbd.conexion();
                PreparedStatement stmt = conn.prepareStatement(query_sql);
                ResultSet result = stmt.executeQuery();
                
                while(result.next()){
                    
                    int id = result.getInt("id_queja");
                    String nombreConductor = result.getString("nombreConductor");
                    String placa = result.getString("placa");
                    String ruta = result.getString("ruta");
                    String fecha = result.getString("fecha");
                    String comentario = result.getString("comentario");
                    
                    queja queja = new queja(id, nombreConductor, placa, ruta, fecha, comentario);
                    
                    listaQuejas.add(queja);
                    
                }
            }catch(SQLException e){
            System.out.println("Error en consulta: " + e.getMessage());
            }
            return listaQuejas;
        }

    public boolean actualizar(queja queja){
        String sql_query = "UPDATE queja SET nombreConductor = ?, placa = ?, ruta = ?, fecha = ?, comentario = ? WHERE id_queja = ?";
 
        try{
            Connection conn = conexionbd.conexion();
 
            PreparedStatement stmt = conn.prepareStatement(sql_query);
 
            stmt.setString(1, queja.getnombreConductor());
            stmt.setString(2, queja.getplaca());
            stmt.setString(3, queja.getRuta());
            stmt.setString(4, queja.getfecha());
            stmt.setString(5, queja.getcomentario());
            stmt.setInt(6, queja.getId());
 
            stmt.executeUpdate();
 
            stmt.close();
            conn.close();
 
            return true;
        }catch(SQLException e){
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }
 
    
}