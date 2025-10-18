package integradorlistas;

import java.util.ArrayList;

public class DispositivoElectronico {

    private final String id;
    private final TipoDispositivo tipo;
    private double precio;

    public DispositivoElectronico(String id, TipoDispositivo tipo, double precio) {
        this.id = id;
        this.tipo = tipo;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "DispositivoElectronico{" + "id=" + id + ", tipo=" + tipo + ", precio=" + precio + '}';
    }

    private String toTableRow() {
// estoy usando una mascara, meto caracteres dentro de mi String
        // %s: string
        // %10s: string justificado a la der
        // %-10s: string justificado a la izq
        // %f: float - double
        // %d: int
        // %.2f: dos decimales
        // %7.2f: dos decimales 7 caracteres
        // %010.2f: dos decimales 10 caracteres completa la totalidad con ceros
        return "|%8s|%8s|%7.2f|\n".formatted(id, tipo, precio);
    }

    public TipoDispositivo getTipoDispositivo() {
        return tipo;
    }

    public boolean esTipo(TipoDispositivo tipo) {
        return this.tipo == tipo;
    }

    private static String getHeaderRow() {
        // no depende de una instancia, asi que es estatico
        return "|   ID  |   TIPO    |   PRECIO  |\n";
    }

    public static String toTable(ArrayList<DispositivoElectronico> lista) {
        StringBuilder sb = new StringBuilder();
        String header = getHeaderRow();
        sb.append(Utils.separador(header.length()));
        sb.append(getHeaderRow());
        sb.append("---\n");
        for (DispositivoElectronico d : lista) {
            sb.append(d.toTableRow());
        }
        sb.append("---\n");
        return sb.toString();

    }

}
