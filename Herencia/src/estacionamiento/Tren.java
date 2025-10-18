package estacionamiento;

public class Tren extends VehiculodeCarga {

    private Combustible combustible;

    public Tren(String patente, String marca, int modelo, double carga, double maxCarga, Combustible combustible) {
        super(patente, marca, modelo, carga, maxCarga);
        this.combustible = combustible;
    }

    @Override
    protected double calcularCarga(double carga) {
        validarCarga(carga);
        return carga;
    }

    public void sonarSilbato() {
        System.out.println("ChuChu");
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
        return nombreClase() + super.toString() + "carga: " + this.carga;

    }

}
