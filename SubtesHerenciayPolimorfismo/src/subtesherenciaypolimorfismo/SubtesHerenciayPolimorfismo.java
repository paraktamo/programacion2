
package subtesherenciaypolimorfismo;

public class SubtesHerenciayPolimorfismo {

    
    public static void main(String[] args) {

    CentralSubte central = new CentralSubte(1000);

    Tarjeta tarjeta = new Tarjeta(central);

    System.out.println("Saldo: " + tarjeta.getSaldo());

    tarjeta.recargar(3000);

    System.out.println("Saldo: " + tarjeta.getSaldo());

}
    
}
