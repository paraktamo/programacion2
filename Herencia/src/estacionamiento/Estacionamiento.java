package estacionamiento;

import java.util.ArrayList;

public class Estacionamiento {

    public static void main(String[] args) {

        int x = 20;
        int y = 30;
        int z;

        if ((z = x + y) <= 60) {
            System.out.println("Ok");
        } else {
            System.out.println("Te pasaste");
        }

        System.out.println("z vale: " + z);

        System.out.println("*****************************");

        Estacionamientos garage = new Estacionamientos("Parking VIP");

        System.out.println(garage.cantidadVehiculos());

        cargarEstacionamiento(garage);

        System.out.println(garage.cantidadVehiculos());

        /*for (Vehiculo v : garage.getVehiculos()) {
            System.out.println(v);
        } */
        for (Vehiculo v : garage.getVehiculos()) {
            if (v instanceof Moto moto) {
                moto.bloquear();
            }
        }

        for (Vehiculo v : garage.getVehiculos()) {
            if (v instanceof VehiculodeCarga vc) {
                vc.cargar(5000);
            }
        }
    }
        //System.out.println(garage.autosString());
    

    public static void cargarEstacionamiento(Estacionamientos e) {
        Auto auto1 = new Auto("ABC123", "Honda", 2023);
        Auto auto2 = new Auto("GJF789", "Honda", 2023);
        Auto auto3 = new Auto("DSE456", "Honda", 2023);
        Auto auto4 = new Auto("BMLF45", "Honda", 2023);
        Auto auto5 = new Auto("DSF963", "Honda", 2023);

        Moto m1 = new Moto("ASD456", "Honda", 2019);
        Moto m2 = new Moto("FDS789", "Suzuki", 2021);
        Moto m3 = new Moto("NHT456", "Kawazaki", 2021);

        e.agregarVehiculo(auto1);
        e.agregarVehiculo(auto2);
        e.agregarVehiculo(auto3);
        e.agregarVehiculo(auto4);
        e.agregarVehiculo(auto5);
        e.agregarVehiculo(m1);
        e.agregarVehiculo(m2);
        e.agregarVehiculo(m3);
        
        
    }

}
