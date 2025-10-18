
package empresaconempleados;


public class EmpleadoAComision extends Empleado {
    private double salarioMinimo;
    private int cantClientesCaptados;
    private double montoPorCliente;

    public EmpleadoAComision(double salarioMinimo, int cantClientesCaptados, double montoPorCliente, String DNI, String nombre, String apellido, LocalDate anioIngreso) {
        super(DNI, nombre, apellido, anioIngreso);
        this.salarioMinimo = salarioMinimo;
        this.cantClientesCaptados = cantClientesCaptados;
        this.montoPorCliente = montoPorCliente;
    }

    
    @Override
    public double getSalario(){
        double salario = cantClientesCaptados * montoPorCliente;
        return salario < salarioMinimo ? salarioMinimo : salario;
    };
    
    public int getCantClientesCaptados(){
        return cantClientesCaptados;
    };
    
}
