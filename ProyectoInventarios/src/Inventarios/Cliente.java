package Inventarios;

public class Cliente {
    private int idCliente;
    private String NombreCliente;
    private String ApellidoCliente;
    private String Cedula;
    private String Telefono;
    private String Mail;
    private int estado;
    
    public Cliente() {
        this.idCliente = 0;
        this.NombreCliente = "";
        this.Cedula = "";
        this.ApellidoCliente = "";
        this.Telefono = "";
        this.Mail = "";
    }
    public Cliente(int idCliente, String NombreCliente, String ApellidoCliente,String Cedula, String Telefono, String Mail, int estado) {
        this.idCliente = idCliente;
        this.NombreCliente = NombreCliente;
        this.ApellidoCliente = ApellidoCliente;
        this.Cedula = Cedula;
        this.Telefono = Telefono;
        this.Mail = Mail;
        this.estado = estado;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNombreCliente() {
        return NombreCliente;
    }

    public void setNombreCliente(String NombreCliente) {
        this.NombreCliente = NombreCliente;
    }

    public String getApellidoCliente() {
        return ApellidoCliente;
    }

    public void setApellidoCliente(String ApellidoCliente) {
        this.ApellidoCliente = ApellidoCliente;
    }

    public String getTelefono() {
        return Telefono;
    }

    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public String getMail() {
        return Mail;
    }

    public void setMail(String Mail) {
        this.Mail = Mail;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
 
}
    