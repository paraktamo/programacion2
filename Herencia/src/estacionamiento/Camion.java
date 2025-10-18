package estacionamiento;

public class Camion extends VehiculodeCarga {

   public Camion(String patente, String marca, int modelo, double maxCarga) {
        super(patente, marca, modelo, carga, maxCarga);
    }

   @Override
    protected double calcularCarga(double carga) {
        double cargaFinal = getCarga() + carga;
        validarCarga(cargaFinal);
        return cargaFinal;
    }

    @Override
    public void acelerar() {
        System.out.println(nombreClase() + " acelerando");
    }

    @Override
    public void frenar() {
        System.out.println(nombreClase() + " frenando");
    }

    @Override
    public String toString() {
        return nombreClase() + super.toString() + "carga: " + carga;

    }
}
