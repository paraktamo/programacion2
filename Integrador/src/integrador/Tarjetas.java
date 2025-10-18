
package integrador;


public class Tarjetas {
    
    private final Financiera financiera;
    private final Banco banco;
    private final long nroTarjeta;
    private double limite;
    private Titulares titular;

    public Tarjetas(Financiera financiera, Banco banco, long nroTarjeta, double limite, Titulares titular) {
        this.financiera = financiera;
        this.banco = banco;
        this.nroTarjeta = nroTarjeta;
        this.limite = limite;
        this.titular = titular;
    }

    public boolean checkLimite(double monto) {
        return monto <= limite;
    }
    
    //private void

    public void informarVenta(double monto) {
        if(!checkLimite(monto)){
            throw new IllegalStateException("No tiene limete disponible");
           }
        limite -= monto;
   
    }
    
    public String getNombreCompletodelTitular(){
        return titular.nombreCompleto(); //viene de cliente
    }
    
      
}
