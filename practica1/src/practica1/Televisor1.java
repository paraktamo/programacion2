package practica1;

public class Televisor1 {

    private String marca;
    private double precio;
    private int tamanio;
    private int canal;
    private int volumen;
    private boolean estaEncendido;
    
    Televisor1 (String marca, int tamanio){
        this.marca = marca;
        this.tamanio = tamanio;
    }
    
    public double mostrarInfo(){
        return this.precio;
    }
    
    public String getMarca(){
        return this.marca;
    }

}
