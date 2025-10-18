package impresiones;

public class Impresora {

    private boolean online;

    public Impresora() {

    }

    public void setOnline() {
        online = true;
    }

    private void validarOnline() {
        if (!online) {
            throw new IllegalStateException("Impresora Offline");
        }
    }

    public void imprimir(Documento doc) {
        validarOnline();
        System.out.println(doc.getTitulo());
        System.out.println(doc.getCuerpo());
    }
    
    public Documento escanear(){
        validarOnline();
        return new Documento ("Titulo Escaneado", "Cuerpo del escaneado");
    }
    
    public void copiar(){
        imprimir(escanear());
    }
    
}
