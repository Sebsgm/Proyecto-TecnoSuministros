package Inventarios;

public class Proveedor {
    private int idProveed;
    private String Nom_Proveed;
    private String Dir_Proveed;
    private String TelMovil_proveed;
    private String Contacto_Proveed;
    private String Ref_Proveed;
    private String Email_Proveed;
    private int estado;
    
    public Proveedor(){
        this.idProveed = 0;
        this.Nom_Proveed = "";
        this.Dir_Proveed = "";
        this.TelMovil_proveed = "";
        this.Contacto_Proveed = "";
        this.Ref_Proveed= "";
        this.Email_Proveed = "";
        this.estado = 0;
    }
    
    public Proveedor(int idProveed,String Nom_Proveed,String Dir_Proveed,String TelMovil_proveed,String Contacto_Proveed,String Ref_Proveed,String Email_Proveed, int estado){
        this.idProveed = idProveed;
        this.Nom_Proveed = Nom_Proveed;
        this.Dir_Proveed = Dir_Proveed;
        this.TelMovil_proveed = TelMovil_proveed;
        this.Contacto_Proveed = Contacto_Proveed;
        this.Ref_Proveed= Ref_Proveed;
        this.Email_Proveed = Email_Proveed;
        this.estado = estado;
    }
    
    public int getidProveed(){
        return idProveed;
    }
    
    public void setidProveed(int idProveed){
        this.idProveed = idProveed;
    }
    
    public String getNom_Proveed(){
        return Nom_Proveed;
    }
    
    public void setNom_Proveed(String Nom_Proveed){
        this.Nom_Proveed = Nom_Proveed;
    }

    public String getDir_Proveed() {
        return Dir_Proveed;
    }

    public void setDir_Proveed(String Dir_Proveed) {
        this.Dir_Proveed = Dir_Proveed;
    }

    public int getIdProveed() {
        return idProveed;
    }

    public void setIdProveed(int idProveed) {
        this.idProveed = idProveed;
    }

    public String getTelMovil_proveed() {
        return TelMovil_proveed;
    }

    public void setTelMovil_proveed(String TelMovil_proveed) {
        this.TelMovil_proveed = TelMovil_proveed;
    }

    public String getContacto_Proveed() {
        return Contacto_Proveed;
    }

    public void setContacto_Proveed(String Contacto_Proveed) {
        this.Contacto_Proveed = Contacto_Proveed;
    }
    
    
    
    public String getRef_Proveed(){
        return Ref_Proveed;
    }
    
    public void setRef_Proveed(String Ref_Proveed){
        this.Ref_Proveed = Ref_Proveed;
    }
    
    public String getEmail_Proveed(){
        return Email_Proveed;
    }
    
    public void setEmail_Proveed(String Email_Proveed){
        this.Email_Proveed = Email_Proveed;
    }   

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
    
}