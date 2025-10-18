
package practica1;

public class Practica1 {

    public static void main(String[] args) {
        
        Televisor1 tv1 = new Televisor1("Hitachi", 100);
        Televisor1 tv2 = new Televisor1("Samsung", 55);
        
        System.out.println(tv1.mostrarInfo());
        System.out.println(tv1.getMarca());
    }
    
}
