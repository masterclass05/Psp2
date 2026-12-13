package Semaforo; // Paquete donde se agrupan las clases del ejercicio

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore; // Clase para sincronizar hilos mediante permisos

public class Taller { // Clase principal con el método main
    public static void main(String[] args) {
        // Semáforo inicializado a 0: representa los coches que esperan en cola
        Semaphore colaCoches = new Semaphore(0);
        // Semáforo inicializado a 0: avisa a un coche cuando un mecánico termina de reparar
        Semaphore mecanico = new Semaphore(0);

        // Guarda el instante inicial en milisegundos para medir la duración total
        long inicio = System.currentTimeMillis();

        // Crea dos hilos de mecánicos con distinta duración de reparación en segundos
        Thread m1 = new Thread(new Mecanico(colaCoches, mecanico, "Pedro", 5));
        Thread m2 = new Thread(new Mecanico(colaCoches, mecanico, "Juan", 8));
        m1.start(); // Inicia el hilo del mecánico Pedro
        m2.start(); // Inicia el hilo del mecánico Juan

        // Lista para almacenar los 20 hilos de coches y poder esperarlos luego
        List<Thread> coches = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            // Crea un hilo Coche pasando los semáforos y asignando el número como nombre del hilo
            Thread t = new Thread(new Coche(colaCoches, mecanico), String.valueOf(i));
            coches.add(t);
            t.start(); // Inicia el hilo del coche
        }

        // Espera a que todos los hilos de coches terminen antes de continuar
        for (Thread t : coches) {
            try {
                t.join(); // Bloquea el hilo main hasta que termine el coche t
            } catch (InterruptedException e) {
                e.printStackTrace(); // Muestra el error si la espera es interrumpida
            }
        }

        // Envía señal de interrupción a los mecánicos porque ya no quedan coches
        m1.interrupt();
        m2.interrupt();

        // Espera a que ambos mecánicos cierren su jornada limpiamente
        try {
            m1.join(); // Espera a que finalice m1
            m2.join(); // Espera a que finalice m2
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Calcula y muestra el tiempo total transcurrido en segundos
        long fin = System.currentTimeMillis();
        System.out.println("Tiempo total: " + (fin - inicio) / 1000.0 + " segundos");
    }
}