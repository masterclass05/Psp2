package Filosofo0;

public class GestionaFilosofos {
    public static void main(String[] args) {
        Tenedor t1 = new Tenedor(1);
        Tenedor t2 = new Tenedor(2);
        Tenedor t3 = new Tenedor(3);

        // Tabla: Aristóteles (1->2), Platón (2->3), Sócrates (3->1).
        // Sócrates toma primero t1 y luego t3 para romper la espera circular.
        Thread aristoteles = new Thread(new Filosofo("Aristóteles", t1, t2, 3));
        Thread platon = new Thread(new Filosofo("Platón", t2, t3, 3));
        Thread socrates = new Thread(new Filosofo("Sócrates", t1, t3, 3));

        aristoteles.start();
        platon.start();
        socrates.start();

        try {
            aristoteles.join();
            platon.join();
            socrates.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Todos los filósofos han terminado.");
    }
}