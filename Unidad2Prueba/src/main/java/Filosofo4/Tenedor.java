package Filosofo4;

import java.util.concurrent.Semaphore;

public class Tenedor {
    private final int id;
    private final Semaphore semaforo;

    public Tenedor(int id) {
        this.id = id;
        // Política justa (FIFO) para evitar inanición
        this.semaforo = new Semaphore(1, true);
    }

    public int getId() {
        return id;
    }

    public void coger() throws InterruptedException {
        semaforo.acquire();
    }

    public void soltar() {
        semaforo.release();
    }
}