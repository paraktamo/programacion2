package estacionamiento;

public class Moto extends Vehiculo {

    private boolean bloqueada;

    public Moto(String patente, String marca, int modelo) {
        super(patente, marca, modelo);
        this.bloqueada = false;
    }

    public void bloquear() {
        bloqueada = true;
        System.out.println("Moto bloqueada");
    }

    @Override
    public void acelerar() {
        System.out.println("Moto acelerando");
    }

    @Override
    public void frenar() {
        System.out.println("Moto frenando");
    }

    @Override
    public String toString() {
        return nombreClase() + super.toString() + ((bloqueada) ? "Asegurada" : "Desbloqueada");
        
    }

}
