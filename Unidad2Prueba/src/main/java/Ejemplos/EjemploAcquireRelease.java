package Ejemplos;

import java.util.concurrent.Semaphore;

public class EjemploAcquireRelease {

    // 1 permiso: solo 1 hilo puede entrar a la vez
    private static final Semaphore semaforo = new Semaphore(1);

    public static void main(String[] args) {
        Runnable tarea = () -> {
            String hilo = Thread.currentThread().getName();
            try {
                // 1. Pedir permiso (si no hay, espera)
                semaforo.acquire();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return; // No se adquirió el permiso, no se debe liberar
            }

            try {
                // 2. Sección crítica
                System.out.println(hilo + " dentro de la sección crítica");
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                // 3. Liberar siempre el permiso al salir
                System.out.println(hilo + " libera el semáforo");
                semaforo.release();
            }
        };

        new Thread(tarea, "Hilo-1").start();
        new Thread(tarea, "Hilo-2").start();
    }
}