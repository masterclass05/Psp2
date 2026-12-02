package Ejercicio1;

import java.util.ArrayList;
import java.util.List;

// Clase principal que asigna prioridades escalonadas por tramos a los 100 cuidadores
public class GestionaMascotas {

    public static void main(String[] args) {
        long tiempo_comienzo = System.currentTimeMillis();

        Mascota lulu = new Mascota("Lulú");

        int numCuidadores = 100;
        List<Thread> cuidadores = new ArrayList<>();

        // Creamos los 100 hilos y asignamos prioridad según el tramo de 10
        for (int i = 1; i <= numCuidadores; i++) {
            Thread hiloCuidador = new Thread(lulu, "Cuidador-" + i);
            int prioridad = (i - 1) / 10 + 1; // Rango de 1 (MIN_PRIORITY) a 10 (MAX_PRIORITY)
            hiloCuidador.setPriority(prioridad);
            cuidadores.add(hiloCuidador);
        }

        // Arrancamos los 100 hilos
        for (Thread cuidador : cuidadores) {
            cuidador.start();
        }

        // Esperamos a que todos los hilos hijos terminen antes de mostrar el resumen
        for (Thread cuidador : cuidadores) {
            try {
                cuidador.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        long tiempo_fin = System.currentTimeMillis();
        long duracion_ms = tiempo_fin - tiempo_comienzo;

        System.out.println("Veces que ha comido " + lulu.getNombre() + ": " + lulu.getVecesComido());
        System.out.println("Tiempo total de ejecución: " + duracion_ms + " ms (" + (duracion_ms / 1000.0) + " s)");
    }
}