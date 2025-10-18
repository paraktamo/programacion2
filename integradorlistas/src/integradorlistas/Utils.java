package integradorlistas;

public class Utils {

    public static String separador(int largo) {
        return separador(largo, '-');
    }

    public static String separador(int largo, char signo) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < largo; i++) {
            sb.append(signo);
        }
        sb.append('\n');
        return sb.toString();
    }
}
