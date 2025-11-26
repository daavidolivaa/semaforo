package es.etg.dam;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class Alfarero implements Runnable {

    private final Exposicion exposicion;
    private static final String OBRA = "Obra";

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                exposicion.crear(OBRA + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }
}