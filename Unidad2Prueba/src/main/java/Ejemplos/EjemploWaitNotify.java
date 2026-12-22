package Ejemplos;

public class EjemploWaitNotify {

    // Monitor compartido con array circular (capacidad máxima 3)
    static class Bandeja {
        private final int[] platos = new int[3];
        private int entrada = 0;
        private int salida = 0;
        private int cantidad = 0;

        // Productor: espera si está llena, añade y avisa
        public synchronized void poner(int plato) throws InterruptedException {
            while (cantidad == platos.length) {
                wait(); // Suelta el lock y espera hasta que haya hueco
            }
            platos[entrada] = plato;
            entrada = (entrada + 1) % platos.length;
            cantidad++;
            System.out.println("Puesto plato " + plato + " (total: " + cantidad + ")");
            notifyAll(); // Despierta a hilos en espera
        }

        // Consumidor: espera si está vacía, saca y avisa
        public synchronized int retirar() throws InterruptedException {
            while (cantidad == 0) {
                wait(); // Suelta el lock y espera hasta que haya algún plato
            }
            int plato = platos[salida];
            salida = (salida + 1) % platos.length;
            cantidad--;
            System.out.println("Retirado plato " + plato + " (total: " + cantidad + ")");
            notifyAll(); // Despierta a hilos en espera
            return plato;
        }
    }

    public static void main(String[] args) {
        Bandeja bandeja = new Bandeja();

        Thread cocinero = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    bandeja.poner(i);
                    Thread.sleep(200);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        Thread comensal = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    bandeja.retirar();
                    Thread.sleep(400);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        cocinero.start();
        comensal.start();
    }
}