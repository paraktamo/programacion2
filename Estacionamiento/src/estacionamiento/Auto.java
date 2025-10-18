package estacionamiento;

public class Auto {

    private String patente;
    private String marca;
    private int modelo;
    private final int anio;

    public Auto(String patente, String marca, int modelo, int anio) {
        this.patente = patente;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
    }

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public int getModelo() {
        return modelo;
    }

    public int getAnio() {
        return anio;
    }

    // Método para verificar si tiene una patente específica
// Este EQUALS es de STRING
    public boolean tienePatente(String patenteABuscar) {
        return this.patente.equals(patenteABuscar);
    }

    // Método equals moderno
    @Override
// Este EQUALS es de OBJECT
    public boolean equals(Object o) {
        if (o == null || !(o instanceof Auto a)) {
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
                + ", anio=" + anio
                + ", patente='" + patente + '\''
                + '}';
    }

}
