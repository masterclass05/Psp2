package Boletin1_4;

import java.util.ArrayList;
import java.util.List;

// Clase principal que crea a Lulú y lanza los 5 hilos correspondientes a los cuidadores
public class GestionaMascotas {

    public static void main(String[] args) {
        // Objeto compartido por los 5 hilos
        Mascota lulu = new Mascota("Lulú");

        int numCuidadores = 5;
        List<Thread> cuidadores = new ArrayList<>();

        // Creamos 5 hilos asociados al mismo objeto Mascota
        for (int i = 1; i <= numCuidadores; i++) {
            Thread hiloCuidador = new Thread(lulu, "Cuidador-" + i);
            cuidadores.add(hiloCuidador);
        }

        // Arrancamos los 5 hilos
        for (Thread cuidador : cuidadores) {
            cuidador.start();
        }

        // Esperamos a que todos los hilos terminen antes de leer el resultado final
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