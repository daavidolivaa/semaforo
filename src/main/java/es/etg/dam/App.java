package es.etg.dam;

public class App {

    private static final String ALFARERO = "David";
    private static final String VENDEDOR = "Juan";

    public static void main(String[] args) {

        Exposicion exposicion = new Exposicion();

        Alfarero alfarero = new Alfarero(exposicion);
        Thread hiloAlfarero = new Thread(alfarero, ALFARERO);
        hiloAlfarero.start();

        Vendedor vendedor = new Vendedor(exposicion);
        Thread hiloVendedor = new Thread(vendedor, VENDEDOR);
        hiloVendedor.start();
    }
}
