package progra21808;

/**
 *
 * @author pukky
 */
public class Televisor {
        
    private final String marca;
    private final double tamanio;
    private int canal = INIT_CANAL;
    private int volumen;
    private boolean encendido;
    private final static int MAX_CANAL = 10;
    private final static int MIN_CANAL = 1;
    private final static int INIT_CANAL = 1;

    public Televisor(String marca, double tamanio) {
        validarTamanio(tamanio);
        this.marca = marca;
        this.tamanio = tamanio;
  
    }
    
    public void power(){
       encendido = !encendido;
       System.out.println((encendido) ? "On" : "Off");
}
    
    public void validarTamanio(double tamanio){
        if (tamanio <= 0 ) {
            throw new IllegalArgumentException("Tamaño invalido");
        }
    }
    
    private void validarEncendido(){
        if(!encendido){
            throw new IllegalStateException("Apagado");
        }
    }
    
    public void mostrarInfo(){
        validarEncendido();
        System.out.println("Marca: " + this.marca);
        System.out.println("Tamaño: " + this.tamanio);
        System.out.println("Canal: " + this.canal);
        System.out.println("Volumen: " + this.volumen);
        System.out.println("Encendido: " + this.encendido);
    }
    
    public void subirCanal(){

        if ( canal < MAX_CANAL){
            canal++;
        } else {
            canal = MIN_CANAL;
        }
        mostrarCanal();
    }
    public void bajarCanal(){

        if (canal> MIN_CANAL ){
            canal--;
        } else {
            canal = MAX_CANAL;
        }
        mostrarCanal();
    }
    
    private void mostrarCanal(){
        System.out.println("Canal: " + canal);
    }
    
}
