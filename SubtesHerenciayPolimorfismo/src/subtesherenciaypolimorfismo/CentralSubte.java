package subtesherenciaypolimorfismo;

public class CentralSubte {

    private double precioViaje;

    public CentralSubte(double precioViaje) {
        this.precioViaje = precioViaje;
    }

    public void setPrecioViaje(double precioViaje) {
        validarPrecio(precioViaje);
        this.precioViaje = precioViaje;
    }

    private void validarPrecio(double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("Precio negativo");
        }
    }

    public double consultarPrecioViaje() {
        return precioViaje;
    }
}
