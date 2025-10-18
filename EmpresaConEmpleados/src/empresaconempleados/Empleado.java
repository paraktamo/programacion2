package empresaconempleados;

import java.time.LocalDate;
import java.time.Period;

public abstract class Empleado {

    private String DNI;
    private String nombre;
    private String apellido;
    private LocalDate fechaIngreso;

    public Empleado(String DNI, String nombre, String apellido, LocalDate anioIngreso) {
        this.DNI = DNI;
        this.nombre = nombre;
        this.apellido = apellido;
        this.fechaIngreso = fechaIngreso;
    }

    public abstract double getSalario();

    public String nombreCompleto() {
        return nombre + " " + apellido;
    }

    public LocalDate getIngreso() {
        return fechaIngreso;
    }

    public int calcularAntiguedad() { 
        return Period.between(getIngreso(), LocalDate.now()).getYears();
    }

    @Override
    public String toString() {
        return "Empleado{" + "DNI=" + DNI + ", nombre=" + nombre + ", apellido=" + apellido + ", fechaIngreso=" + fechaIngreso + '}';
    }
    
    
}
