package integrador;

public class Titulares {

    private final String DNI;
    private final String nombreTitular;
    private final String apellidoTitular;
    private final String telefonoTitular;
    private final String mailTitular;

    public Titulares(String DNI, String nombreTitular, String apellidoTitular, String telefonoTitular, String mailTitular) {
        //Hacer metodo para asignar e incrementar id
        this.DNI = DNI;
        this.nombreTitular = nombreTitular;
        this.apellidoTitular = apellidoTitular;
        this.telefonoTitular = telefonoTitular;
        this.mailTitular = mailTitular;
    }
    
    public String nombreCompleto(){
        return nombreTitular + " " + apellidoTitular;
    }
       
    
}
