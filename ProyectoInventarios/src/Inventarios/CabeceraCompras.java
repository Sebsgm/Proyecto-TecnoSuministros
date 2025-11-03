package Inventarios;

public class CabeceraCompras {
    private int idCabeceraCompra;
    private int idProveedor;
    private double valorPagar;
    private String fecha_compra;
    private int estado;
    
    public CabeceraCompras(){
        this.idCabeceraCompra = 0;
        this.idProveedor = 0;
        this.valorPagar = 0.0;
        this.fecha_compra = "";
        this.estado = 0;
    }

    public int getIdCabeceraCompra() {
        return idCabeceraCompra;
    }

    public void setIdCabeceraCompra(int idCabeceraCompra) {
        this.idCabeceraCompra = idCabeceraCompra;
    }

    public int getIdProveedor() {
        return idProveedor;
    }

    public void setIdProveedor(int idProveedor) {
        this.idProveedor = idProveedor;
    }

    public double getValorPagar() {
        return valorPagar;
    }

    public void setValorPagar(double valorPagar) {
        this.valorPagar = valorPagar;
    }

    public String getFecha_compra() {
        return fecha_compra;
    }

    public void setFecha_compra(String fecha_compra) {
        this.fecha_compra = fecha_compra;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
    
}
