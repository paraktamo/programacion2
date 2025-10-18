package auto;

import java.util.ArrayList;

public class Estacionamiento {

    private final String nombre;
    private final ArrayList<Auto_1> autos;

    public Estacionamiento(String nombre) {
        this.nombre = nombre;
        this.autos = new ArrayList<>();
    }

    public String getNombreEstacionamiento() {
        return nombre;
    }
    

    public void agregarAuto(Auto_1 nuevoAuto) {
        if (nuevoAuto != null) {
            autos.add(nuevoAuto);
        } else {
            throw new NullPointerException();
        }
    }

}
