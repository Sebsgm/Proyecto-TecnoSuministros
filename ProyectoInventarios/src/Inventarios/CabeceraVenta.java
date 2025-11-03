package Inventarios;

public class CabeceraVenta {
    private int idCabeceraVenta;
    private int idCliente;
    private double valorPagar;
    private String Fecha_venta;
    private int estado;
    
    public CabeceraVenta(){
        this.idCabeceraVenta = 0;
        this.idCliente = 0;
        this.valorPagar = 0.0;
        this.Fecha_venta = "";
        this.estado = 0;
    }

    public int getIdCabeceraVenta() {
        return idCabeceraVenta;
    }

    public void setIdCabeceraVenta(int idCabeceraVenta) {
        this.idCabeceraVenta = idCabeceraVenta;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public double getValorPagar() {
        return valorPagar;
    }

    public void setValorPagar(double valorPagar) {
        this.valorPagar = valorPagar;
    }

    public String getFecha_venta() {
        return Fecha_venta;
    }

    public void setFecha_venta(String Fecha_venta) {
        this.Fecha_venta = Fecha_venta;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    
    
}
