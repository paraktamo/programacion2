/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package progra21808;

/**
 *
 * @author pukky
 */
public class Progra21808 {

    /**
     * @param args the command line arguments
     
    static void mostrarTV(Televisor tv) {
        System.out.println(tv.estaEncendido);
        System.out.println(tv.marca);
        System.out.println(tv.canal);
        System.out.println(tv.tamanio);
        System.out.println(tv.caracter);
        System.out.println(tv.volume);
    }*/

    public static void main(String[] args) {

        Televisor tv1 = new Televisor("sony", 555);
        Televisor tv2 = new Televisor("kia", 405);

        //tv1.tamanio = 55;
        
        tv1.mostrarInfo();

        //System.out.println(tv1.estaEncendido);
        //System.out.println(tv1.marca);
        //System.out.println(tv1.canal);
        //System.out.println(tv1.tamanio);
        //System.out.println(tv1.caracter);
        //System.out.println(tv1.volume);

//_________________________________________________
        //Televisor tv2 = tv1;
// tengo un solo TV pero este apunta a la misma refe que tv1
        //System.out.println(tv1);
        //System.out.println(tv2);
//_________________________________________________

        //System.out.println(tv2.estaEncendido);
        //System.out.println(tv2.marca);
        //System.out.println(tv2.canal);
        //System.out.println(tv2.tamanio);
        //System.out.println(tv2.caracter);
        //System.out.println(tv2.volume);

        System.out.println(tv2);
        tv2.mostrarInfo();
        tv1.mostrarMarca();
        System.out.println(tv2.getMarca());
        
        //mostrarTV(tv1);
        //mostrarTV(tv2);
    }

}
