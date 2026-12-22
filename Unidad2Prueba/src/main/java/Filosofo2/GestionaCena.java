package Filosofo2;

import java.util.concurrent.Semaphore;

public class GestionaCena {
    private static final int NUM_FILOSOFOS = 3;
    private static final int COMIDAS = 3;

    public static void main(String[] args) throws InterruptedException {
        Tenedor[] tenedores = new Tenedor[NUM_FILOSOFOS];
        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            tenedores[i] = new Tenedor(i);
        }

        // Máximo 2 filósofos intentando comer a la vez
        Semaphore comedor = new Semaphore(2);

        Thread[] hilos = new Thread[NUM_FILOSOFOS];
        for (int i = 0; i < NUM_FILOSOFOS; i++) {
            Tenedor izq = tenedores[i];
            Tenedor der = tenedores[(i + 1) % NUM_FILOSOFOS];
            hilos[i] = new Thread(new Filosofo(i, izq, der, comedor, COMIDAS));
            hilos[i].start();
        }

        for (Thread h : hilos) {
            h.join();
        }
        System.out.println("La cena ha terminado");
    }
}