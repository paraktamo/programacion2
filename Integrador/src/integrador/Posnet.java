package integrador;

/* Si el pago es en 1 cuota, no se genera ningún 
recargo, de lo contrario, el monto se incrementará
en un 3% por cada cuota superior a 1. 
(Ejemplo: Pagar en 4 cuotas representará un 9% 
de incremento).

El POSNET debe chequear que la tarjeta tenga saldo
suficiente para poder efectuar el pago junto con
el recargo, si hubiese. En caso de éxito, debe 
generar y retornar (no mostrar) un ticket donde 
consten los siguientes datos:

▪ Nombre y apellido del cliente.
▪ Monto total a pagar.
▪ Monto de cada cuota.

Si la operación no tuvo éxito, se retornará null.  */
public class Posnet {

    private static final int MIN_CUOTA = 1;
    private static final int MAX_CUOTA = 6;
    private static final double PORC_REC_CUOTA = 0.03;

    public Ticket efectuarPago(Tarjetas tarjeta, double monto, int cuotas) {
        validarArgumentos(tarjeta, monto, cuotas);
        // al construir se hace la validacion
        // por eso no tengo que hgacerlo todo el tiempo
        
        Ticket ticket = null;
        
        double total = calcularTotal(monto, cuotas);
        
        if (tarjeta.checkLimite(total)){
            tarjeta.informarVenta(total);
            ticket = new Ticket(tarjeta.getNombreCompletodelTitular(), total, cuotas);
        }
        return ticket;

    }

    private double calcularTotal(double monto, int cuotas) {
        return monto + calcularRecargo(monto, cuotas);
    }

    private double calcularRecargo(double monto, int cuotas) {
        return monto * PORC_REC_CUOTA * (cuotas - 1);
        /*
1 cuota: 0% recargo  → (1 - 1) = 0 → monto * 0.03 * 0 = 0
2 cuotas:3% recargo  → (2 - 1) = 1 → monto * 0.03 * 1 = 0.03
3 cuotas:6% recargo  → (3 - 1) = 2 → monto * 0.03 * 2 = 0.06
4 cuotas:9% recargo  → (4 - 1) = 3 → monto * 0.03 * 3 = 0.09
5 cuotas:12% recargo → (5 - 1) = 4 → monto * 0.03 * 4 = 0.12
6 cuotas:15% recargo → (6 - 1) = 5 → monto * 0.03 * 5 = 0.15
         */
    }

    private void validarArgumentos(Tarjetas tarjeta, double monto, int cuotas) {
        validarCuotas(cuotas);
        validarMonto(monto);
        validarTarjeta(tarjeta);
    }

    private void validarTarjeta(Tarjetas tarjeta) {
        if (tarjeta == null) {
            throw new IllegalArgumentException("Tarjeta Nula");
        }
    }

    private void validarMonto(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("monto invalido");
        }
    }

    private void validarCuotas(int cuotas) {
        if (cuotas < MIN_CUOTA || cuotas > MAX_CUOTA) {
            throw new IllegalArgumentException("cant cuotas invalidas");
        }
    }

}
