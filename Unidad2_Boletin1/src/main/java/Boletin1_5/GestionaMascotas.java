package Boletin1_5;

import java.util.ArrayList;
import java.util.List;

// Clase principal que lanza 100 hilos cuidadores sobre la misma instancia de Mascota
public class GestionaMascotas {

    public static void main(String[] args) {
        // Recurso compartido entre los 100 hilos
        Mascota lulu = new Mascota("Lulú");

        int numCuidadores = 100;
        List<Thread> cuidadores = new ArrayList<>();

        // Creamos 100 hilos asociados al mismo objeto Mascota
        for (int i = 1; i <= numCuidadores; i++) {
            Thread hiloCuidador = new Thread(lulu, "Cuidador-" + i);
            cuidadores.add(hiloCuidador);
        }

        // Arrancamos los 100 hilos concurrentemente
        for (Thread cuidador : cuidadores) {
            cuidador.start();
        }

        // Esperamos a que todos los hilos terminen antes de consultar el contador
        for (Thread cuidador : cuidadores) {
            try {
                cuidador.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Veces que ha comido " + lulu.getNombre() + ": " + lulu.getVecesComido());
    }
}