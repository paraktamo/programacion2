package logisticcompany;

public class EmpresaLogistica implements TransportadorPaquete {

    private String nombre;

    public EmpresaLogistica(String nombre) {
        this.nombre = nombre;
    }
    
    public void iniciarEntrega(){
        System.out.println("Inicia entrega");
    }
    
    public void agregarTransportador(){
        System.out.println("Agrega Transportador");
    }

}
