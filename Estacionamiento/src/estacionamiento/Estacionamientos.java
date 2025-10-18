package estacionamiento;

import java.util.ArrayList;

public class Estacionamientos {

    private String nombre;
    private final ArrayList<Object> objetos;

    public Estacionamientos(String nombre) {
        this.nombre = nombre;
        this.objetos = new ArrayList<>();

    }

    public void agregarObjeto(Object nuevoObjeto) {
        validarVehiculo(nuevoObjeto, null);
        if(objetos.contains(nuevoObjeto)){
            throw new IllegalArgumentException("Vehiculo Repetido");
            
        }
        objetos.add(nuevoObjeto);
    }

    private void validarVehiculo(Object o, String mensaje) {
        if (o == null) {
            throw new IllegalArgumentException((mensaje == null) ? "Objeto nulo" : mensaje);
        }
    }

    public int cantidadAutos() {
        return objetos.size();
    }

    public boolean estaVacio() {
        return objetos.isEmpty();
    }

    public ArrayList<Object> getObjetos() {
        return new ArrayList<>(objetos);
    }

    public String objetoString() {
        StringBuilder listaBuilder = new StringBuilder();
        for (Object a : objetos) {
            listaBuilder.append(a + "\n");
        }
        return listaBuilder.toString();
    }

    private Object buscarVehiculo(String patente) {
        for (Object objeto : objetos) {
            if (objeto.tienePatente(patente)) {
                return objeto;
            }
        }
        return null;  // No encontrado
    }

    public Object sacarVehiculo(String patente) {
        Object objetoEncontrado = buscarVehiculo(patente);
        if (objetoEncontrado != null) {
            return objetos.remove(objetos.indexOf(objetoEncontrado));
        }
        return null;  // Si no existe, devuelve null
    }

    // MÉTODO: Verificar si existe un auto
    public boolean existeVehiculo(String patente) {
        return buscarVehiculo(patente) != null;
    }

}
