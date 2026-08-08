package modelo;
import java.sql.*;
import conexion.conexionbd;
 
/**
 *
 * @author fckdn
 */
public class usuarioDB {
    
    public usuario validarLogin(String usuario, String password){
        String query_sql = ("SELECT * FROM userconductor WHERE nombreConductor = ? AND pass = ?");
        
        try{
            
            Connection conn = conexionbd.conexion();
            PreparedStatement stmt = conn.prepareStatement(query_sql);
            
            stmt.setString(1, usuario);
            stmt.setString(2, password);
            
            ResultSet result = stmt.executeQuery();
            
            if(result.next()){
               
                usuario usuarioencontrado = new usuario(
                    result.getInt("id_userConductor"),
                    result.getString("nombreConductor"),
                    result.getString("pass"),
                    result.getString("rol")
                );
                return usuarioencontrado;
            }
            
        }catch(SQLException e){
            
            System.out.println("Error al consultar en la BD " + e.getMessage());
        }
        return null;
    }
   
    public boolean existeUsuario(String usuario){
        String query_sql = ("SELECT * FROM userconductor WHERE nombreConductor = ?");
        
        try{
            Connection conn = conexionbd.conexion();
            PreparedStatement stmt = conn.prepareStatement(query_sql);
            
            stmt.setString(1, usuario);
            
            ResultSet result = stmt.executeQuery();
            
            return result.next();
            
        }catch(SQLException e){
            System.out.println("Error al consultar en la BD " + e.getMessage());
        }
        return false;
    }
    
    public boolean registrarUsuario(usuario nuevoUsuario){
        String query_sql = ("INSERT INTO userconductor (nombreConductor, pass, rol) VALUES (?, ?, ?)");
        
        try{
            Connection conn = conexionbd.conexion();
            PreparedStatement stmt = conn.prepareStatement(query_sql);
            
            stmt.setString(1, nuevoUsuario.getUsuario());
            stmt.setString(2, nuevoUsuario.getPassword());
            stmt.setString(3, nuevoUsuario.getRol());
            
            int filasAfectadas = stmt.executeUpdate();
            
            return filasAfectadas > 0;
            
        }catch(SQLException e){
            System.out.println("Error al registrar en la BD " + e.getMessage());
        }
        return false;
    }
}
 
