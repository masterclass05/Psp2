package Filosofo4;

import java.util.concurrent.Semaphore;

public class Filosofo implements Runnable {
    private final int id;
    private final Tenedor izq;
    private final Tenedor der;
    private final Semaphore comedor;
    private final int comidas;

    public Filosofo(int id, Tenedor izq, Tenedor der, Semaphore comedor, int comidas) {
        this.id = id;
        this.izq = izq;
        this.der = der;
        this.comedor = comedor;
        this.comidas = comidas;
    }

    @Override
    public void run() {
        Thread.currentThread().setName("Filosofo-" + id);
        try {
            for (int ronda = 1; ronda <= comidas; ronda++) {
                System.out.println("Filósofo " + id + " piensa");
                Thread.sleep(200);

                comedor.acquire();
                try {
                    izq.coger();
                    try {
                        System.out.println("Filósofo " + id + " coge el tenedor izquierdo");
                        Thread.sleep(100);

                        der.coger();
                        try {
                            System.out.println("Filósofo " + id + " COME (" + ronda + "/" + comidas + ")");
                            Thread.sleep(300);
                        } finally {
                            der.soltar();
                        }
                    } finally {
                        izq.soltar();
                    }
                } finally {
                    comedor.release();
                }
            }
            System.out.println("Filósofo " + id + " ha terminado");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}