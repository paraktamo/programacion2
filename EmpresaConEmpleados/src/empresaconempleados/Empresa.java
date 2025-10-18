package empresaconempleados;

import java.util.ArrayList;

public class Empresa {

    private ArrayList<Empleado> empleados;

    public Empresa() {
        this.empleados = new ArrayList<>();
    }

    public void agregarEmpleado(Empleado empleado) {
        this.empleados.add(empleado);
    }

    public void mostrarSalarios() {
        for (Empleado e : empleados) {
            System.out.println(e.getSalario());
        }
    }

    public Empleado empleadoConMasClientes() {

        EmpleadoAComision maxCliente = null;
        int maximo = 0;

        for (Empleado e : empleados) {
            if (e instanceof EmpleadoAComision ea) {

                if (ea.getCantClientesCaptados() > maximo) {
                    maximo = ea.getCantClientesCaptados();
                    maxCliente = ea;
                }
            }
        }

        return maxCliente;
    }

}
