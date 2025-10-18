package impresiones;

public class Impresiones {

    public static void main(String[] args) {

        Impresora impresora1 = new Impresora();

        Documento d = new Documento("Titulo del doc", "Primera linea ");

        impresora1.setOnline();
        impresora1.imprimir(d);
        
        Documento escaneado1 = impresora1.escanear();
        
        impresora1.imprimir(escaneado1);
        
        escaneado1.copiar();
        
    }

}
