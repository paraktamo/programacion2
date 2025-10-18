package empresaconempleados;

import java.time.LocalDate;

public class EmpleadoSalarioFijo extends Empleado {

    private final double PORC1 = 0.05;
    private final double PORC2 = 0.1;
    private final int ANIO1 = 2;
    private final int ANIO2 = 5;
    private double sueldoBasico;

    public EmpleadoSalarioFijo(String DNI, String nombre, String apellido, LocalDate anioIngreso, double sueldoBasico) {
        super(DNI, nombre, apellido, anioIngreso);
        this.sueldoBasico = sueldoBasico;
    }

    @Override
    public double getSalario() {
        return sueldoBasico + porcAdicional();
    }

    private double porcAdicional() {
        double porcentaje = 0;
        int ant = calcularAntiguedad();
        if (ant > ANIO2) {
            porcentaje = PORC2;
        } else if (ant > ANIO1) {
            porcentaje = PORC1;
        }
        return this.sueldoBasico * porcentaje;

    }
}
