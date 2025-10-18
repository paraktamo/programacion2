package integradorlistas;

import java.util.ArrayList;
import java.util.Objects;

public class Sucursal {

    private final String nombre;

    private final ArrayList<DispositivoElectronico> dispositivos;

    public Sucursal(String nombre) {
        this.nombre = nombre;
        this.dispositivos = new ArrayList<>();
    }

    public void agregarDispositivo(DispositivoElectronico dispositivo) {
        if (dispositivo == null) {
            throw new IllegalArgumentException("Dispositivo invalido");
        }
        dispositivos.add(dispositivo);
    }

    public ArrayList<DispositivoElectronico> getDispositivos() {
        return new ArrayList<>(dispositivos);
    }

    public ArrayList<DispositivoElectronico> getDispositivos(TipoDispositivo tipo) {
        ArrayList<DispositivoElectronico> toReturn = new ArrayList<>();
        for (DispositivoElectronico disp : dispositivos) {
            if (disp.esTipo(tipo)) {
                toReturn.add(disp);
            }
        }
        return toReturn;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Sucursal s)) {
            return false;
        }
        return nombre.equals(s.nombre);
    }
    
    public DispositivoElectronico borrarDispositivo(String idDisposiivo){
        
    }

}
