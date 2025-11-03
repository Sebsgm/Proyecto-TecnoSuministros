package Inventarios;

public class Producto {
    private int id_producto;
    private String Nombre_producto;
    private int id_categorias;
    private String descripcion;
    private String precio;
    private int cantidad;
    private int cantidad_minima;
    private int estado;

    public Producto() {
        this.id_producto = 0;
        this.Nombre_producto = "";
        this.id_categorias = 0;
        this.descripcion = "";
        this.precio = "";
        this.cantidad = 0;
        this.cantidad_minima = 0;
        this.estado = 0;
    }

    public int getId_producto() {
        return id_producto;
    }

    public void setId_producto(int id_producto) {
        this.id_producto = id_producto;
    }

    public String getNombre_producto() {
        return Nombre_producto;
    }

    public void setNombre_producto(String Nombre_producto) {
        this.Nombre_producto = Nombre_producto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public int getCantidad_minima() {
        return cantidad_minima;
    }

    public void setCantidad_minima(int cantidad_minima) {
        this.cantidad_minima = cantidad_minima;
    }
    
    public int getId_categorias(){
        return id_categorias;
    }
    
    public void setId_categorias(int id_categorias){
        this.id_categorias = id_categorias;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
}
