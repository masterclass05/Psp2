package Boletin1_3;

import java.util.ArrayList;
import java.util.List;

// Clase principal que observa y almacena los estados Thread.State de los hilos
public class PrincipalEjercicio3 {

    // Método auxiliar que consulta getState() y añade el estado si cambia respecto al último guardado
    private static  void registrarEstado(Thread hilo, List<Thread.State> estados) {
        Thread.State estadoActual = hilo.getState();
        if (estados.isEmpty() || estados.get(estados.size() - 1) != estadoActual) {
            estados.add(estadoActual);
        }
    }

    public static void main(String[] args) {
        Runnable tareaServicios = new TareaServicios();
        Runnable tareaProcesos = new TareaProcesos();

        Thread hiloServicios = new Thread(tareaServicios);
        Thread hiloProcesos = new Thread(tareaProcesos);

        List<Thread.State> estadosServicios = new ArrayList<>();
        List<Thread.State> estadosProcesos = new ArrayList<>();

        // Antes de llamar a start(), el hilo está en NEW
        registrarEstado(hiloServicios, estadosServicios);
        registrarEstado(hiloProcesos, estadosProcesos);

        // Arrancamos ambos hilos
        hiloServicios.start();
        hiloProcesos.start();

        // Mientras alguno siga vivo, consultamos periódicamente su estado
        while (hiloServicios.isAlive() || hiloProcesos.isAlive()) {
            registrarEstado(hiloServicios, estadosServicios);
            registrarEstado(hiloProcesos, estadosProcesos);

            try {
                // Pequeña pausa en main para muestrear los estados sin saturar la CPU
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        // Esperamos a que ambos hilos terminen con join() y registramos el estado final TERMINATED
        try {
            hiloServicios.join();
            hiloProcesos.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        registrarEstado(hiloServicios, estadosServicios);
        registrarEstado(hiloProcesos, estadosProcesos);

        System.out.println("Estados de hiloServicios: " + estadosServicios);
        System.out.println("Estados de hiloProcesos: " + estadosProcesos);
    }
}