package Semaforo;

import java.util.concurrent.Semaphore;

public class Coche implements Runnable { // Implementa Runnable para ejecutarse en un Thread

    // Semáforos compartidos entre coches y mecánicos
    Semaphore colaCoches;
    Semaphore mecanico;

    // Constructor que recibe los semáforos creados en Taller
    public Coche(Semaphore colaCoches, Semaphore mecanico) {
        this.colaCoches = colaCoches;
        this.mecanico = mecanico;
    }

    @Override
    public void run() {
        // Obtiene el nombre del hilo actual por ejemplo "1", "2", ...
        String nombre = Thread.currentThread().getName();

        try {
            // Añade 1 permiso a colaCoches para indicar que hay un coche esperando
            colaCoches.release(1);
            System.out.println("El coche " + nombre + " esta en cola.");

            // Espera hasta que un mecánico libere un permiso en el semáforo mecanico
            mecanico.acquire();
            System.out.println("El coche " + nombre + " sale del taller.");
        } catch (InterruptedException e) {
            // Restaura el estado de interrupción si el hilo es interrumpido mientras espera
            Thread.currentThread().interrupt();
        }
    }
}