package CadenaMontaje;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.Semaphore;

public class Mesa {

    // Cola FIFO para mantener el orden en que se cortan y pintan las sillas
    private final Queue<String> sillas = new LinkedList<>();

    // Semáforos que controlan huecos, sillas listas y acceso exclusivo a la mesa
    private final Semaphore huecosLibres = new Semaphore(2);
    private final Semaphore sillasDisponibles = new Semaphore(0);
    private final Semaphore mutexMesa = new Semaphore(1);

    // Reserva un hueco en la mesa esperando si los 2 están ocupados
    public void reservarHueco(String silla) throws InterruptedException {
        if (huecosLibres.availablePermits() == 0) {
            System.out.println("Cortador espera hueco libre en la mesa para " + silla);
        }
        huecosLibres.acquire();
        System.out.println("Cortador reserva hueco libre para " + silla);
    }

    // Deja la silla cortada en la mesa con exclusión mutua y avisa al pintor
    public void dejarSilla(String silla) throws InterruptedException {
        mutexMesa.acquire();
        try {
            sillas.add(silla);
            System.out.println("Cortador deja " + silla + " en la mesa");
        } finally {
            mutexMesa.release();
        }
        sillasDisponibles.release();
    }

    // Espera si no hay sillas y coge la siguiente en orden FIFO
    public String cogerSilla() throws InterruptedException {
        if (sillasDisponibles.availablePermits() == 0) {
            System.out.println("Pintor espera silla disponible en la mesa");
        }
        sillasDisponibles.acquire();

        String silla;
        mutexMesa.acquire();
        try {
            silla = sillas.poll();
            System.out.println("Pintor coge " + silla + " de la mesa");
        } finally {
            mutexMesa.release();
        }

        // Libera el hueco en la mesa para que el cortador pueda usarla
        huecosLibres.release();
        System.out.println("Pintor libera un hueco en la mesa");
        return silla;
    }
}