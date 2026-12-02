package Boletin1_7;

import java.util.ArrayList;
import java.util.List;

// Clase principal que espera con join() a los 100 hilos antes de imprimir el resultado final
public class GestionaMascotas {

    public static void main(String[] args) {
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

        // Se imprime al final cuando todos los hilos han completado su ejecución
        System.out.println("Veces que ha comido " + lulu.getNombre() + ": " + lulu.getVecesComido());
    }
}