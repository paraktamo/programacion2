package auto;


public class Motor {

    private int nroSerie;
    private Combustible combustible;
    private double cilindrada;
    private int rpm;

    public Motor(int nroSerie, Combustible combustible, double cilindrada) {
        this.nroSerie = nroSerie;
        this.combustible = combustible;
        this.cilindrada = cilindrada;
    }

    public void acelerar() {
        rpm += 1000;
    }

    public int getRpm() {
        return rpm;
    }
    
    public int getNroSerie() {
        return nroSerie;
    }
    

    @Override
    public String toString() {
        return "Motor{" + "nroSerie=" + nroSerie + ", Combustible=" + combustible + ", cilindrada=" + cilindrada + ", rpm=" + rpm + "}";
    }
}
