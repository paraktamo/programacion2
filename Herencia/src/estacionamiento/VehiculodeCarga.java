package estacionamiento;

public abstract class VehiculodeCarga extends Vehiculo {

    protected double carga;
    protected final double maxCarga;

    public VehiculodeCarga(String patente, String marca, int modelo, double carga, double maxCarga) {
        super(patente, marca, modelo);
        this.maxCarga = maxCarga;
        this.carga = carga;
    }

    public double getMaxCarga() {
        return this.maxCarga;
    }
    
    private void validarCargaNegativa(double carga){
        if(carga < 0 ){
            throw new IllegalArgumentException ("carga negativa");
        }
    }

    protected void validarCarga(double carga) {
        if (carga > maxCarga) {
            throw new IllegalArgumentException("Carga excedida");
        }
    }

    public void cargar(double carga) {
        validarCargaNegativa(carga);
        double nuevaCarga = calcularCarga(carga);
        // calcularCarga(carga); se va a elaborar en las hijas
        validarCarga(nuevaCarga);
        this.carga = nuevaCarga;
        System.out.println(nombreClass() + " cargado");
    }

    protected abstract double calcularCarga(double carga);

    protected void setCarga(double carga) {
        this.carga = carga;
    }

    public double getCarga() {
        return this.carga;
    }
}
