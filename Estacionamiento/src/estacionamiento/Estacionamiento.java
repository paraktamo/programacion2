package estacionamiento;

import java.util.ArrayList;

public class Estacionamiento {

    public static void main(String[] args) {
        
// creamos algunos autos
// creamos estacionamiento
// agregarAuto
// preguntar cant autos
// lista autos
// remover auto por patente
// preguntar si esta un auto
// vaciar el estacionamiento
        
        Estacionamientos garage = new Estacionamientos("Parking VIP");
        
        Auto a1 = new Auto("ABC123","Honda", 0001, 2015);
        Auto a2 = new Auto("ABC223", "Mitsubishi", 0001, 2015);
        Auto a3 = new Auto("ABC323","Toyota", 0001, 2015);
        Auto a4 = new Auto("ABC423","ford", 0001, 2015);
        Auto a5 = new Auto("ABC523","fiat", 0001, 2015);
        Auto a6 = new Auto("ABC623","Chevrolet", 0001, 2015);
        
        garage.agregarAuto(a6);
        garage.agregarAuto(a3);
        garage.agregarAuto(a5);
        garage.agregarAuto(a1);
        
        System.out.println(garage.cantidadAutos()); // 4
        System.out.println(garage.estaVacio());
        System.out.println(garage.autosString());// listar

        Moto m1 = new Moto("ABC123","Honda", 2030, true);
        
        Object o = new Object();
        
        // Moto m3 = o;
        // Todas las motos son Objetos
        // No todos los objetos son Motos
    }

}

