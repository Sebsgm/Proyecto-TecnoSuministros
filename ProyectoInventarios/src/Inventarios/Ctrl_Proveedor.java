package Inventarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ctrl_Proveedor {
    public boolean guardar(Proveedor objeto){
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try{
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Proveedores VALUES (?,?,?,?,?,?,?,?)");
            consulta.setInt(1, 1);
            consulta.setString(2, objeto.getNom_Proveed());
            consulta.setString(3, objeto.getRef_Proveed());
            consulta.setString(4, objeto.getTelMovil_proveed());
            consulta.setString(5, objeto.getEmail_Proveed());
            consulta.setString(6, objeto.getContacto_Proveed());
            consulta.setString(7, objeto.getDir_Proveed());
            consulta.setInt(8, objeto.getEstado());

         
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar el proveedor" + e);
        }
        return respuesta;
    }
    
    public boolean ExisteProveedor(String idProveed){
        boolean respuesta = false;
        String sql = "SELECT 1 from Proveedores where Referencia_Proveedor = '"+idProveed+"';";
        Statement st;
        
        try{
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                respuesta = true;
            }
            
        }catch(SQLException e){
            System.out.println("Error al consultar el proveedor" + e);
        }
        return respuesta;
    }
    
    public boolean actualizar(Proveedor objeto, int idProveed) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Proveedores SET  Nombre_Proveedor = ?, Referencia_Proveedor = ?, Telefono_Proveedor = ?, Email_Proveedor = ?, Contacto_Proveedor = ?, Dirreccion_Proveedor = ?, estado = ? WHERE idProveedor = '" + idProveed + "'");
            consulta.setString(1, objeto.getNom_Proveed());
            consulta.setString(2, objeto.getRef_Proveed());
            consulta.setString(3, objeto.getTelMovil_proveed());
            consulta.setString(4, objeto.getEmail_Proveed());
            consulta.setString(5, objeto.getContacto_Proveed());
            consulta.setString(6, objeto.getDir_Proveed());
            consulta.setInt(7, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar el proveedor:" + e);
        }

        return respuesta;
    }
    
    public boolean eliminar(int idProveedor) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Proveedores SET estado = ? WHERE idProveedor = '" + idProveedor + "'");
            
            consulta.setInt(1, 0);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar el proveedor:" + e);
        }

        return respuesta;
    }
}
