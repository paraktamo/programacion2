package auto;

public class Auto_1 {

    private final String patente;
    private final String marca;
    private final int modelo;
    private final Color color;
    private Motor motor;

    public Auto_1(String patente, String marca, int modelo, Color color, Motor motor) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.motor = motor;
    }

    @Override
     public String toString() {
        return "Auto{" + "patente=" + patente + ", marca=" + marca + ", modelo=" + modelo + 
               ", color=" + color + ", rpm=" + motor.getRpm() + "}";
    }
     
    public void acelerar() {
       motor.acelerar();
    }

    public String getPatente() {
        return patente;
    }
}
