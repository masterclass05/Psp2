package SalaReuniones;

import java.util.ArrayList;
import java.util.List;

public class Gestiona { // Clase principal que crea los hilos y arranca la simulación

    public static void main(String[] args) {
        // Cambia a 700 o a 300 para probar ambos casos del enunciado
        long duracionReunionMs = 700;

        // Crea el recurso compartido para la sala de reuniones
        Reuniones reuniones = new Reuniones(duracionReunionMs);

        // Lista con los 5 empleados del ejercicio
        String[] nombresEmpleados = {"Ana", "Luis", "Marta", "Pepe", "Sara"};
        List<Thread> hilosEmpleados = new ArrayList<>();

        // Crea un hilo por cada empleado y lo pone en marcha
        for (String nombre : nombresEmpleados) {
            Thread hilo = new Thread(new Empleados(nombre, reuniones), nombre);
            hilosEmpleados.add(hilo);
            hilo.start();
        }

        // Espera a que todos los hilos de empleados terminen antes de mostrar el cierre
        for (Thread hilo : hilosEmpleados) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Fin de la gestión de reuniones del día.");
    }
}