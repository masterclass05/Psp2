package Filosofo0;

import java.util.Random;

public class Filosofo implements Runnable {
    private final String nombre;
    private final Tenedor primero;
    private final Tenedor segundo;
    private final int comidas;
    private final Random random = new Random();

    public Filosofo(String nombre, Tenedor primero, Tenedor segundo, int comidas) {
        this.nombre = nombre;
        this.primero = primero;
        this.segundo = segundo;
        this.comidas = comidas;
    }

    @Override
    public void run() {
        Thread.currentThread().setName(nombre);
        try {
            for (int i = 1; i <= comidas; i++) {
                System.out.println(nombre + " está pensando.");
                Thread.sleep(200 + random.nextInt(300));

                // Adquisición anidada con liberación garantizada en finally
                primero.coger(nombre);
                try {
                    segundo.coger(nombre);
                    try {
                        // SECCIÓN CRÍTICA: comer usando ambos tenedores
                        System.out.println(nombre + " come (ración " + i + ").");
                        Thread.sleep(200 + random.nextInt(300));
                    } finally {
                        segundo.soltar(nombre);
                    }
                } finally {
                    primero.soltar(nombre);
                }
            }
            System.out.println(nombre + " termina su cena.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}