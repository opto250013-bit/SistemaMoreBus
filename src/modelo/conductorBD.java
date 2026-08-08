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

public class conductorBD {
    
    public boolean insertar(conductor conductor){
        String sql_query = "INSERT INTO conductor(nombre, licencia, telefono, edad, ruta) VALUES (?, ?, ?, ?, ?)";
      
        try{
           Connection conn = conexionbd.conexion();
           
           PreparedStatement stmt = conn.prepareStatement(sql_query);
           
           stmt.setString(1, conductor.getNombre());
           stmt.setString(2, conductor.getLicencia());
           stmt.setString(3, conductor.getTelefono());
           stmt.setString(4, conductor.getEdad());
           stmt.setString(5, conductor.getRuta());
           
           stmt.executeUpdate();
           
           stmt.close();
            conn.close();
            
           return true;
        }catch(SQLException e){
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        }
        
    }
    public List<conductor> consultarConductores(){
            
            List<conductor> listaConductores = new ArrayList<>();
            
            String query_sql = "SELECT * FROM conductor";
            
            try{
            Connection conn = conexionbd.conexion();
            PreparedStatement stmt = conn.prepareStatement(query_sql);
            ResultSet result = stmt.executeQuery();
            
                while(result.next()){
                    
                    int id = result.getInt("id_conductor");
                    String nombre = result.getString("nombre");
                    String licencia = result.getString("licencia");
                    String telefono = result.getString("telefono");
                    String edad = result.getString("edad");
                    String ruta = result.getString("ruta");
                    
                    conductor conductor = new conductor(id, nombre, licencia, telefono, edad, ruta);
                    
                    listaConductores.add(conductor);
                    
                }
            }catch(SQLException e){
                    System.out.println("Error em consulta: " + e.getMessage());
                }
                    return listaConductores;
        }



    public boolean actualizar(conductor conductor){
        String sql_query = "UPDATE conductor SET nombre = ?, licencia = ?, telefono = ?, edad = ?, ruta = ? WHERE id_conductor = ?";
 
        try{
            Connection conn = conexionbd.conexion();
 
            PreparedStatement stmt = conn.prepareStatement(sql_query);
 
            stmt.setString(1, conductor.getNombre());
            stmt.setString(2, conductor.getLicencia());
            stmt.setString(3, conductor.getTelefono());
            stmt.setString(4, conductor.getEdad());
            stmt.setString(5, conductor.getRuta());
            stmt.setInt(6, conductor.getId());
 
            stmt.executeUpdate();
 
            stmt.close();
            conn.close();
 
            return true;
        }catch(SQLException e){
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        }
    }
 
    
    public boolean eliminar(int id){
        String sql_query = "DELETE FROM conductor WHERE id_conductor = ?";
 
        try{
            Connection conn = conexionbd.conexion();
 
            PreparedStatement stmt = conn.prepareStatement(sql_query);
 
            stmt.setInt(1, id);
 
            stmt.executeUpdate();
 
            stmt.close();
            conn.close();
 
            return true;
        }catch(SQLException e){
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        }
    }
}