package SensoresTemperatura;

import java.util.LinkedList;
import java.util.Locale;
import java.util.Queue;

// Clase gestora: crea el recurso compartido, lanza hilos, espera sensores y envía -1
public class GestionaSensores {
    private static final int NUM_SENSORES = 3;
    private static final int LECTURAS_POR_SENSOR = 4;
    private static final int NUM_PROCESADORES = 2;
    private static final int CAPACIDAD_COLA = 5;
    private static final int FIN = -1;

    public static void main(String[] args) {
        ColaLecturas cola = new ColaLecturas(CAPACIDAD_COLA);

        Thread[] hilosSensores = new Thread[NUM_SENSORES];
        for (int i = 0; i < NUM_SENSORES; i++) {
            Runnable productor = new ProductorSensor("Sensor-" + (i + 1), cola, LECTURAS_POR_SENSOR);
            hilosSensores[i] = new Thread(productor);
            hilosSensores[i].start();
        }

        ConsumidorProcesador[] consumidores = new ConsumidorProcesador[NUM_PROCESADORES];
        Thread[] hilosProcesadores = new Thread[NUM_PROCESADORES];
        for (int i = 0; i < NUM_PROCESADORES; i++) {
            consumidores[i] = new ConsumidorProcesador("Procesador-" + (i + 1), cola, FIN);
            hilosProcesadores[i] = new Thread(consumidores[i]);
            hilosProcesadores[i].start();
        }

        try {
            // Esperar a que terminen todos los sensores antes de poner los avisos de fin
            for (Thread s : hilosSensores) {
                s.join();
            }

            // SECCIÓN CRÍTICA (coordinación): un -1 por cada consumidor
            for (int i = 0; i < NUM_PROCESADORES; i++) {
                cola.poner(FIN);
            }

            for (Thread p : hilosProcesadores) {
                p.join();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        int totalLecturas = 0;
        int sumaProcesada = 0;
        for (ConsumidorProcesador c : consumidores) {
            totalLecturas += c.getTotalLecturas();
            sumaProcesada += c.getSumaProcesada();
        }

        int sumaProducida = cola.getSumaProducida();
        double media = totalLecturas == 0 ? 0.0 : (double) sumaProcesada / totalLecturas;

        System.out.println("Total lecturas: " + totalLecturas);
        System.out.println("Suma producida: " + sumaProducida + " | Suma procesada: " + sumaProcesada);
        System.out.printf(Locale.US, "Temperatura media: %.1f%n", media);
    }
}

// Monitor compartido: encapsula la cola acotada, wait/notifyAll y suma producida
class ColaLecturas {
    private final Queue<Integer> cola = new LinkedList<>();
    private final int capacidad;
    private int sumaProducida = 0;

    public ColaLecturas(int capacidad) {
        this.capacidad = capacidad;
    }

    // SECCIÓN CRÍTICA: protege inserción, espera por cola llena y notificación
    public synchronized void poner(int lectura) throws InterruptedException {
        while (cola.size() == capacidad) {
            wait();
        }
        cola.add(lectura);
        if (lectura != -1) {
            sumaProducida += lectura;
        }
        notifyAll();
    }

    // SECCIÓN CRÍTICA: protege extracción, espera por cola vacía y notificación
    public synchronized int tomar() throws InterruptedException {
        while (cola.isEmpty()) {
            wait();
        }
        int lectura = cola.remove();
        notifyAll();
        return lectura;
    }

    public synchronized int getSumaProducida() {
        return sumaProducida;
    }
}