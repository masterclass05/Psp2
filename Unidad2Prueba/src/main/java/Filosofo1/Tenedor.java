package Filosofo1;

import java.util.concurrent.Semaphore;

public class Tenedor {
    private final int id;
    private final Semaphore semaforo;

    public Tenedor(int id) {
        this.id = id;
        this.semaforo = new Semaphore(1);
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