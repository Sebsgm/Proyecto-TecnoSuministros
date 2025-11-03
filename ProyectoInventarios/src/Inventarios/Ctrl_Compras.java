package Inventarios;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Ctrl_Compras {
    
    public boolean guardar(CabeceraCompras objeto) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("INSERT INTO cabecera_Compra VALUES (?,?,?,?,?)");
            consulta.setInt(1, 0);
            consulta.setInt(2, objeto.getIdProveedor());
            consulta.setDouble(3, objeto.getValorPagar());
            consulta.setString(4, objeto.getFecha_compra());
            consulta.setBoolean(5, true);

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al guardar Compra" + e);
        }

        return respuesta;
    }
    
    public boolean actualizar(CabeceraCompras objeto, int idCabecera) {
        boolean respuesta = false;
        Connection cn = Conexion.conectar();
        try {
            PreparedStatement consulta = cn.prepareStatement("UPDATE cabecera_Compra SET idProveedor = ?, estado = ? WHERE idCabeceraCompra = '" + idCabecera + "'");
            consulta.setInt(1, objeto.getIdProveedor());
            consulta.setInt(2, objeto.getEstado());

            if (consulta.executeUpdate() > 0) {
                respuesta = true;
            }
            cn.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar cabecera de Compras:" + e);
        }

        return respuesta;
    }
}
