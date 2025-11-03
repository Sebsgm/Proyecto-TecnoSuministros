package Inventarios;


import java.sql.Connection;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet; 

public class Ctrl_Categoria {
    
    // Método para registrar categoría
    public boolean guardar(Categoria objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Categorias VALUES (?,?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getNombre_categoria());
            consulta.setInt(3, objeto.getEstado());
            
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
            
        } catch (SQLException e) {
            System.out.println("Error al guardar categoría: " + e);
        }
        
        return respuesta;
    }

    // Método para consultar si existe la categoría
    public boolean ExisteCategoria(String categoria) {
        boolean respuesta = false;
        String sql = "SELECT Nombre_categoria FROM Categorias WHERE Nombre_categoria = '" + categoria + "';";
        Statement st;
        
        try {
            Connection cn = Conexion.conectar();
            st = cn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                respuesta = true;
            }
            
        } catch (SQLException e) {
            System.out.println("Error al consultar categoría: " + e);
        }
        
        return respuesta;
    }

    // Método actualizar
    public boolean actualizar(Categoria objeto, int id_categorias) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Categorias SET Nombre_categoria = ?, estado = ? WHERE id_categorias = '" + id_categorias + "'");
            consulta.setString(1, objeto.getNombre_categoria());
            consulta.setInt(2, objeto.getEstado());
            
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar categoria: " + e);
        }
        
        return respuesta;
    }

    // Método para eliminar categoría
    public boolean eliminar(int id_categorias) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Categorias SET estado = ? WHERE id_categorias = ''" + id_categorias + "'");
            consulta.setInt(1, 0);
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar categori�a: " + e);
        }
        
        return respuesta;
    }
}

