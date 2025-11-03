package Inventarios;



public class Categoria {

    private int id_categorias;
    private String Nombre_categoria;
    private int estado;

    public Categoria() {
        this.id_categorias = 0;
        this.Nombre_categoria = "";
        this.estado = 0;
    }

    public Categoria(int id_categorias, String Nombre_categoria) {
        this.id_categorias = id_categorias;
        this.Nombre_categoria = Nombre_categoria;
    }

    public int getId_categorias() {
        return id_categorias;
    }

    public void setId_categorias(int id_categorias) {
        this.id_categorias = id_categorias;
    }

    public String getNombre_categoria() {
        return Nombre_categoria;
    }

    public void setNombre_categoria(String Nombre_categoria) {
        this.Nombre_categoria = Nombre_categoria;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
}
