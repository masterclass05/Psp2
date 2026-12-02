package Ejercicio1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GestionaCalculaMaxHilo {

    public static void main(String[] args) {
        int tamTabla = 10000000;
        int numHilos = 10;

        // Si se pasan argumentos por línea de comandos: tamTabla y numHilos
        if (args.length >= 1) {
            tamTabla = Integer.parseInt(args[0]);
        }
        if (args.length >= 2) {
            numHilos = Integer.parseInt(args[1]);
        }

        if (numHilos <= 0 || tamTabla <= 0) {
            System.err.println("El tamaño de la tabla y el número de hilos deben ser mayores que 0.");
            return;
        }

        // Si hay más hilos que elementos, limitamos numHilos a tamTabla
        int hilosEfectivos = Math.min(numHilos, tamTabla);

        long tComienzo = System.currentTimeMillis();

        GestionaCalculaMaxHilo gestion = new GestionaCalculaMaxHilo();
        int[] tabla = gestion.construyeTablaNotas(tamTabla);

        List<Thread> hilos = new ArrayList<Thread>();
        List<CalculaMaxHilo> objetosHilos = new ArrayList<CalculaMaxHilo>();

        try {
            for (int i = 0; i < hilosEfectivos; i++) {
                int[] limites = gestion.calcularLimitesHilo(tamTabla, hilosEfectivos, i);
                int limiteMin = limites[0];
                int limiteMax = limites[1];

                CalculaMaxHilo c = new CalculaMaxHilo(tabla, limiteMin, limiteMax);
                objetosHilos.add(c);

                Thread hilo = new Thread(c, "Hilo-Max-" + (i + 1));
                hilos.add(hilo);
            }

            for (Thread h : hilos) {
                h.start();
            }

            // Esperamos a que todos los hilos terminen antes de consolidar el máximo global
            for (Thread h : hilos) {
                h.join();
            }

            int maximoGlobal = Integer.MIN_VALUE;
            for (CalculaMaxHilo c : objetosHilos) {
                if (c.getMaximoTramo() > maximoGlobal) {
                    maximoGlobal = c.getMaximoTramo();
                }
            }

            long tFin = System.currentTimeMillis();
            long tiempoTotal = tFin - tComienzo;

            System.out.println("Calificación máxima global: " + maximoGlobal);
            System.out.println("El proceso total ha tardado= " + tiempoTotal + "mseg");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

    // Construye y rellena el array con valores enteros aleatorios entre 1 y 500
    public int[] construyeTablaNotas(int tamanyo) {
        int[] tabla = new int[tamanyo];
        Random r = new Random();
        for (int i = 0; i < tabla.length; i++) {
            tabla[i] = r.nextInt(500) + 1;
        }
        return tabla;
    }

    // Calcula [limiteMin, limiteMax] inclusivos para el hilo indicedHilo
    public int[] calcularLimitesHilo(int tamTabla, int numHilos, int indiceHilo) {
        int tamBase = tamTabla / numHilos;
        int resto = tamTabla % numHilos;

        // Los primeros 'resto' hilos reciben 1 elemento adicional para repartir el sobrante
        int inicio = indiceHilo * tamBase + Math.min(indiceHilo, resto);
        int fin = inicio + tamBase + (indiceHilo < resto ? 1 : 0) - 1;

        return new int[]{inicio, fin};
    }
}