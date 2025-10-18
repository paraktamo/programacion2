package primerospasos;

import java.util.Scanner;

public class TercerosPasos {

    public static void main(String[] args) {

// altura del arbol
        int altura = 16;

        // bucle para recorrer filas
        for (int fila = 0; fila < altura; fila++) {

            // bucle para los espacios
            for (int espacio = 0; espacio < (altura - fila - 1); espacio++) {
                // en cada vuelta de fila, se le va restar a la altura
                // y se le va a restar uno, ya que sabemos que la ultima fila
                // no va a tener ningun espacio
                System.out.print(" ");
            }

            // bucle para los asteriscos
            for (int asterisco = 0; asterisco < (fila * 2 + 1); asterisco++) {
                // a fila le multiplico 2 porque salta de dos en dos
                // y le sumo 1 por que es impar 

                System.out.print("*");
            }
            System.out.println("");
        }

        // tronco
        int largoTronco = 3;
        for (int base = 0; base < largoTronco; base++) {

            // espacios en blanco
            for (int espacioblanco = 0; espacioblanco < (altura - 2); espacioblanco++) {
                // a altura le resto dos, porque proporcionalmente siempre
                // los espacios van a ser el total de mts menos 2

                System.out.print(" ");
            }

            // barritas del tronco
            for (int barritas = 0; barritas < 3; barritas++) {
                System.out.print("|");
            }
            
            System.out.println("");
        }
    }
}
