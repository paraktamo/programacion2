package subtesherenciaypolimorfismo;

public class NoPuedoViajarException extends RuntimeException {

    private static final String MENSAJE = "No more rides exception";

    public NoPuedoViajarException() {
        this(MENSAJE);
    }

    public NoPuedoViajarException(String mensaje) {
        super(mensaje);
    }
}