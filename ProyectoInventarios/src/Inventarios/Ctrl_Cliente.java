package Inventarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Ctrl_Cliente {
    public boolean guardar(Cliente objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Clientes VALUES (?,?,?,?,?,?,?)");
            consulta.setInt(1, objeto.getIdCliente());
            consulta.setString(2, objeto.getNombreCliente());
            consulta.setString(3, objeto.getApellidoCliente());
            consulta.setString(4, objeto.getCedula());
            consulta.setString(5, objeto.getTelefono());
            consulta.setString(6, objeto.getMail());
            consulta.setInt(7, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar cliente" + e);
        }

        return respuesta;
    }
    
    public boolean ExisteCliente(String Cedula){
        boolean respuesta = false;
        String sql = "SELECT Cedula from Clientes where Cedula = '"+Cedula+"';";
        Statement st;
        
        try{
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while(rs.next()){
                respuesta = true;
            }
            
        }catch(SQLException e){
            System.out.println("Error al consultar cliente" + e);
        }
        
        return respuesta;
    }
    
    // Metodo actualizar
    public boolean actualizar(Cliente objeto, int idCliente) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Clientes SET NombreCliente = ?, ApellidoCliente = ?, Cedula = ?, Telefono = ?, Mail = ?, estado = ? WHERE idCliente = '" + idCliente + "'");
            consulta.setString(1, objeto.getNombreCliente());
            consulta.setString(2, objeto.getApellidoCliente());
            consulta.setString(3, objeto.getCedula());
            consulta.setString(4, objeto.getTelefono());
            consulta.setString(5, objeto.getMail());
            consulta.setInt(6, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente:" + e);
        }

        return respuesta;
    }

    // Metodo para eliminar suela
    public boolean eliminar(int idCliente) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Clientes SET estado = ? WHERE idCliente = '" + idCliente + "'");
            consulta.setInt(1, 0);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente:" + e);
        }

        return respuesta;
    }
}