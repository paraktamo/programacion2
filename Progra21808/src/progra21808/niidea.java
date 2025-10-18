package progra21808;

/**
 *
 * @author pukky
 */
public class niidea {

    public static void duplicar(int numero) {
        numero = numero * 3;
        System.out.println("Dentro " + numero);
    }

    public static void main(String[] args) {
        
        int numero = 10;

        System.out.println("Antes " + numero);

        duplicar(numero);
        
        System.out.println("Despues " + numero);

    }
}
