package primerospasos;

//import java.util.Scanner;
public class Alumno {

    int id;
    String nombre;
    String apellido;

    public Alumno() {
    }

    public Alumno(int id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public int getAlumnoId() {
        return id;
    }

    public void setAlumnoId(int id) {
        this.id = id;
    }

    public String getAlumnoNombre() {
        return nombre;
    }

    public void setAlumnoNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getAlumnoApellido() {
        return apellido;
    }

    public void setAlumnoApellido(String apellido) {
        this.apellido = apellido;
    }

    public void mostrarNombre() {
        System.out.println("Hola, soy alumno " + nombre);
    }

    public void saberAprobado(double calificacion) {
        if (calificacion >= 6) {
            System.out.println("aprobe");
        } else {
            System.out.println("lpm!");
        }
    }

}
