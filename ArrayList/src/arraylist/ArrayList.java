package arraylist;

public class ArrayList {

    public static void main(String[] args) {

        java.util.ArrayList<Integer> lista = new java.util.ArrayList<>();
// no hace falta repetir Integer en el new

        lista.add(23);
        lista.add(24);
        lista.add(25);
        lista.add(26);
        lista.add(27);

        System.out.println(lista);
        System.out.println(lista.get(1));
// en JAVA no hay corchetes, pero se necesita si o si: get

//for each
        for (int valor : lista) {

            System.out.println("Caca " + valor);

        }

    }

}
