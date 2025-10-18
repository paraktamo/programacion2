package primerospasos;

import java.util.Scanner;

public class PrimerosPasos0 {

    public static void main(String[] args) {
        // TODO code application logic here
        /*System.out.println("hola mundo");
        
        int num1 = 35;
        int num2 = 20;
        
        int flag;
        
        flag = num1;
        num1 = num2;
        
        num2 = flag;
                
        System.out.println(num1);
        System.out.println(num2); */

        double repositores = 15890.00;
        double cajeros = 25630.89;
        double supervisores = 35560.20;

        double sueldo = 0;

        int categoria;

        int descuento = 11;
        int bonificacion = 10;

        System.out.println("Ingrese la categoria");

        Scanner teclado = new Scanner(System.in);

        categoria = teclado.nextInt();

        if (categoria == 1) {
            sueldo = repositores + (repositores * bonificacion / 100);
        } else if (categoria == 2) {
            sueldo = cajeros;
        } else if (categoria == 3) {
            sueldo = supervisores - (supervisores * descuento / 100);
        } else {
            System.out.println("Debe ingresar numero valido");
        }

        if (categoria == 1 || categoria == 2 || categoria == 3) {
            System.out.println("El total del sueldo es " + sueldo);
        } else {
            System.out.println("shut the fuck up");
        }
    }
}
