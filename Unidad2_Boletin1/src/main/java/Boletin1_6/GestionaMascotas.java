package Boletin1_6;

import java.util.ArrayList;
import java.util.List;

// Clase principal que mide el tiempo total de ejecución del programa multihilo
public class GestionaMascotas {

    public static void main(String[] args) {
        // Registramos el instante de inicio en milisegundos
        long tiempo_comienzo = System.currentTimeMillis();

        // Objeto Mascota compartido entre los 100 hilos cuidadores
        Mascota lulu = new Mascota("Lulú");

        int numCuidadores = 100;
        List<Thread> cuidadores = new ArrayList<>();

        // Creamos y guardamos los 100 hilos asociados a Lulú
        for (int i = 1; i <= numCuidadores; i++) {
            Thread hiloCuidador = new Thread(lulu, "Cuidador-" + i);
            cuidadores.add(hiloCuidador);
        }

        // Arrancamos los 100 hilos
        for (Thread cuidador : cuidadores) {
            cuidador.start();
        }

        // El hilo principal espera a que terminen todos los hilos hijos con join()
        for (Thread cuidador : cuidadores) {
            try {
                cuidador.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        // Registramos el instante de finalización una vez concluidos todos los hilos
        long tiempo_fin = System.currentTimeMillis();
        long duracion_ms = tiempo_fin - tiempo_comienzo;

        System.out.println("Veces que ha comido " + lulu.getNombre() + ": " + lulu.getVecesComido());
        System.out.println("Tiempo total de ejecución: " + duracion_ms + " ms (" + (duracion_ms / 1000.0) + " s)");
    }
}