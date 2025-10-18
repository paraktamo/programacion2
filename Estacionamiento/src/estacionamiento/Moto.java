package estacionamiento;

public class Moto {

    private String patente;
    private String marca;
    private int modelo;
    private boolean tieneGPS;

    public Moto(String patente, String marca, int modelo, boolean tieneGPS) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.tieneGPS = tieneGPS;
    }

    public String getPatente() {
        return patente;
    }

    public boolean tienePatente(String patenteABuscar) {
        return this.patente.equals(patenteABuscar);
    }
    
    public boolean equals(Object o) {
        if (o == null || !(o instanceof Moto a)) {
            return false;
        }
// Este EQUALS es de STRING
        return patente.equals(a.patente) && marca.equals(a.marca) && modelo == a.modelo;

    }

    @Override
    public String toString() {
        return "Auto{"
                + "marca='" + marca + '\''
                + ", modelo='" + modelo + '\''
                + ", TieneGPS=" + tieneGPS + '\''
                + ", patente='" + patente + '\''
                + '}';
    }


}
