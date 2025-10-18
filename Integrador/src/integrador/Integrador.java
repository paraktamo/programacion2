package integrador;

public class Integrador {

    public static void main(String[] args) {
        /* Desarrollar el método main del proyecto y
    generar las instancias necesarias para poder
    efectuar un pago de $20000 en 5 cuotas, 
    usando una tarjeta de crédito con saldo 
    disponible de $30000 (el resto de los datos,
    pueden inventarse a gusto).  */

        Titulares titular = new Titulares("123456789", "juan", "perez", "1121223456", "asd@asd.com");

        Posnet posnet = new Posnet();
        
        Tarjetas tarjeta = new Tarjetas(Financiera.MASTERCARD, titular, "1234 5678 9123 2234", 30_000);

        Ticket t = posnet.efectuarPago(tarjeta, 20_000, 5);

        System.out.println(t);

    }

}
