package estacionamiento;

public class Auto extends Vehiculo {

    private boolean tieneGPS; //se crea inicializado en false

    public Auto(String patente, String marca, int modelo) {
        super(patente, marca, modelo);
    }
    
    public void calcularRuta(String destino){
        if (tieneGPS){
            System.out.println("Calcular ruta hacia " + destino);
            
        } else {
            System.out.println("Usa Waze");
        }
    }

    @Override
    public String toString() {
        return nombreClase() + super.toString() + " tieneGPS= " + tieneGPS + '}';
    }

    @Override
    public void acelerar() {
        System.out.println("Auto acelerando");
    }

    @Override
    public void frenar() {
        System.out.println("Auto frenando");
    }

}
