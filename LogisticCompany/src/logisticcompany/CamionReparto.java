package logisticcompany;

public class CamionReparto implements TransportadorPaquete {

    private boolean cargado;

    public CamionReparto(boolean cargado) {
        this.cargado = cargado;
    }
    
    public void cargarPaquete(){
        System.out.println("Cargando Paquete");
    }

}
