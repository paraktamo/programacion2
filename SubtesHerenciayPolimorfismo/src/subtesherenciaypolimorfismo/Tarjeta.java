package subtesherenciaypolimorfismo;

public abstract class Tarjeta {

    private CentralSubte central;

    public Tarjeta(CentralSubte central) {
        this.central = central;
    }

    protected abstract void descontarViaje();

    public void viajar() {
        if (!puedoViajar()) {
            throw new NoPuedoViajarException("No more rides exception");
        }
        descontarViaje();
        System.out.println("Viajando...");
    }
}
