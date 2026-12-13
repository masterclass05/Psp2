package Semaforo;

import java.util.concurrent.Semaphore;

public class Mecanico implements Runnable { // Implementa Runnable para ejecutarse como hilo

    // Semáforos compartidos para recibir coches y avisar de que terminan
    private Semaphore colaCoches;
    private Semaphore mecanico;

    private String nombre; // Nombre del mecánico
    private int duracion; // Tiempo de reparación en milisegundos

    // Constructor que convierte la duración recibida de segundos a milisegundos
    public Mecanico(Semaphore colaCoches, Semaphore mecanico, String nombre, int duracion) {
        this.colaCoches = colaCoches;
        this.mecanico = mecanico;
        this.nombre = nombre;
        this.duracion = duracion * 1000;
    }

    @Override
    public void run() {
        System.out.println(nombre + " empieza a trabajar.");

        try {
            // Repite mientras el hilo no haya recibido una interrupción
            while (!Thread.currentThread().isInterrupted()) {
                // No hacer release aquí: añadiría coches falsos cuando la cola está vacía
                // Solicita 1 permiso de colaCoches; si vale 0, espera hasta que llegue un coche
                colaCoches.acquire(1);

                Thread.sleep(1); // Pequeña pausa de 1 ms
                System.out.println(nombre + " está reparando un coche.");

                // Simula el tiempo que tarda el mecánico en reparar el coche
                Thread.sleep(duracion);
                System.out.println(nombre + " acabo de reparar.");

                // Libera 1 permiso en mecanico para permitir que salga un coche
                mecanico.release(1);
            }
        } catch (InterruptedException e) {
            // Al lanzar InterruptedException se limpia el flag de interrupción; lo restauramos
            Thread.currentThread().interrupt();
        }

        // Mensaje final al salir del bucle y terminar el hilo
        System.out.println(nombre + " acaba su jornada.");
    }
}