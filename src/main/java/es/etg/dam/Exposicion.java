package es.etg.dam;

import java.util.concurrent.Semaphore;

public class Exposicion {

    private static final String CREAR = "Se ha creado ";
    private static final String VENDER = "Se ha vendido ";

    private final Semaphore hayHueco = new Semaphore(1);
    private final Semaphore hayObra = new Semaphore(0);

    public void crear(String idObra) throws InterruptedException {
        hayHueco.acquire();
        System.out.println(CREAR + idObra);
        hayObra.release();
    }

    public void vender(String idObra) throws InterruptedException {
        hayObra.acquire();
        System.out.println(VENDER + idObra);
        hayHueco.release();
    }
}
