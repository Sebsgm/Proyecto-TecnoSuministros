package Inventarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Ctrl_Producto {

    // Método para registrar productos
    public boolean guardar(Producto objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO Producto VALUES (?,?,?,?,?,?,?,?)");
            consulta.setInt(1, 0);
            consulta.setString(2, objeto.getNombre_producto());
            consulta.setInt(3, objeto.getId_categorias());
            consulta.setString(4, objeto.getPrecio());
            consulta.setInt(5, objeto.getCantidad());
            consulta.setInt(6, objeto.getCantidad_minima());
            consulta.setString(7, objeto.getDescripcion());
            consulta.setInt(8,1);
            
            

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar producto: " + e);
        }

        return respuesta;
    }

    // Método actualizar
    public boolean actualizar(Producto objeto, int id_producto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement(
                "UPDATE Producto SET Nombre_producto = ?, Cantidad = ?, Descripcion = ?, Precio = ?, Cantidad_minima = ?, id_categorias = ?, estado = ? WHERE id_producto = '" + id_producto + "'"
            );
            consulta.setString(1, objeto.getNombre_producto());
            consulta.setInt(2, objeto.getCantidad());
            consulta.setString(3, objeto.getDescripcion());
            consulta.setString(4, objeto.getPrecio());
            consulta.setInt(5, objeto.getCantidad_minima());
            consulta.setInt(6, objeto.getId_categorias());
            consulta.setInt(7, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e);
        }

        return respuesta;
    }

    // Método para eliminar producto
    public boolean eliminar(int id_producto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Producto SET estado = ? WHERE id_producto = '" + id_producto + "'");
            consulta.setInt(1, 0);
            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e);
        }

        return respuesta;
    }

    // Actualizar stock de producto
    public boolean actualizarStock(Producto producto, int id_producto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE Producto SET Cantidad = ? WHERE id_producto = '" + id_producto + "'");
            consulta.setInt(1, producto.getCantidad());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar stock de producto: " + e);
        }

        return respuesta;
    }
}
