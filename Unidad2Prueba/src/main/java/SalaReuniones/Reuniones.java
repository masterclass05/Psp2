package SalaReuniones;

import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Reuniones { // Recurso compartido que controla el acceso a la única sala

    // Semáforo binario (1 permiso): solo 1 empleado puede estar en la sala a la vez
    private final Semaphore sala = new Semaphore(1);
    private final long duracionReunionMs; // Duración de cada reunión en milisegundos

    // Constructor que recibe la duración de la reunión (por ejemplo 700 o 300 ms)
    public Reuniones(long duracionReunionMs) {
        this.duracionReunionMs = duracionReunionMs;
    }

    // Gestiona si el empleado entra a la sala o se va a videollamada tras esperar 1 segundo
    public void realizarReunion(String nombreEmpleado) {
        try {
            System.out.println(nombreEmpleado + " intenta entrar a la sala (espera máxima: 1s).");

            // Espera como máximo 1 segundo a que quede un permiso libre
            boolean tieneSala = sala.tryAcquire(1, TimeUnit.SECONDS);

            if (tieneSala) {
                try {
                    System.out.println(nombreEmpleado + " ENTRA a la sala de reuniones.");
                    // Simula el tiempo que dura la reunión en la sala
                    Thread.sleep(duracionReunionMs);
                    System.out.println(nombreEmpleado + " SALE de la sala y la deja libre.");
                } finally {
                    // Libera siempre el permiso de la sala al terminar o si hay una excepción
                    sala.release();
                }
            } else {
                // Pasado 1 segundo sin conseguir la sala, pasa a videollamada
                System.out.println(nombreEmpleado + " no consiguió la sala a tiempo -> hace VIDEOLLAMADA.");
            }
        } catch (InterruptedException e) {
            // Restaura la marca de interrupción si el hilo es interrumpido
            Thread.currentThread().interrupt();
            System.out.println(nombreEmpleado + " fue interrumpido.");
        }
    }
}