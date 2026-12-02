package Ejercicio6;

import Ejercicio5.MultiploEstaticoDe2;
import Ejercicio5.MultiploEstaticoDe3;
import Ejercicio5.MultiploEstaticoDe7;

public class GestionaMultiplosEstaticosSincronizado {

    public static void main(String[] args) {
        long t_comienzo = System.currentTimeMillis();

        try {
            MultiploEstaticoDe2 hilo2 = new MultiploEstaticoDe2();
            MultiploEstaticoDe3 hilo3 = new MultiploEstaticoDe3();
            MultiploEstaticoDe7 hilo7 = new MultiploEstaticoDe7();

            hilo2.start();
            hilo3.start();
            hilo7.start();

            hilo2.join();
            hilo3.join();
            hilo7.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(e.getMessage());
        }

        long t_fin = System.currentTimeMillis();
        long tiempototal = t_fin - t_comienzo;
        System.out.println("El proceso total ha tardado= " + tiempototal + "mseg");
    }
}