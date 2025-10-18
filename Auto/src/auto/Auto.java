package auto;

public class Auto {

    public static void main(String[] args) {

        Estacionamiento garage = new Estacionamiento("Parking VIP");
        
        Motor motor1 = new Motor(1884, Combustible.DIESEL, 16.1);
        Motor motor2 = new Motor(2021, Combustible.GAS, 12.1);

        Auto_1 a1 = new Auto_1("ABC123", "Honda", 2023, Color.BLANCO, motor1);
        Auto_1 a2 = new Auto_1("HAS455", "Fiat", 2022, Color.NEGRO, motor2);
        Auto_1 a3 = new Auto_1("GHR456", "Citroen", 2023, Color.AZUL, motor1);
        Auto_1 a4 = new Auto_1("KKN800", "Peugeot", 2020, Color.NEGRO, motor2);
        Auto_1 a5 = new Auto_1("QWA878", "Ford", 2024, Color.ROJO,  motor1);
        
        System.out.println(a1);
        System.out.println(a2);
        System.out.println(a3);
        System.out.println(a4);
        System.out.println(a5);
        
        
        garage.agregarAuto(a1);
        
        System.out.println(motor1);
        
        Auto_1 a6 = new Auto_1("EFG234", "Ford", 2023 , Color.BLANCO, 
                  new Motor(123456, Combustible.NAFTA, 2.0));
        
        System.out.println(a6);
        
        a6.acelerar();
        System.out.println(a6);
        
        a6.acelerar();
        System.out.println(a6);
                
        System.out.println(garage.getNombreEstacionamiento());
    }
}
