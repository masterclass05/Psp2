package Ejercicio2;

import java.util.ArrayList;
import java.util.List;

import Ejercicio1.CalculaMaxHilo;
import Ejercicio1.GestionaCalculaMaxHilo;

// Ejecuta las pruebas de rendimiento con 10.000.000 de elementos para distintos números de hilos
public class PruebasRendimientoMaximo {

    public static void main(String[] args) {
        int tamTabla = 10000000;
        GestionaCalculaMaxHilo helper = new GestionaCalculaMaxHilo();
        CalculaMaximoSecuencia secuencialHelper = new CalculaMaximoSecuencia();

        // Generamos una tabla compartida para comparar en igualdad de condiciones
        int[] tabla = helper.construyeTablaNotas(tamTabla);

        long tSecIni = System.currentTimeMillis();
        int maxSecuencial = secuencialHelper.calculaMax(tabla);
        long tSecFin = System.currentTimeMillis();
        long tiempoSecuencial = tSecFin - tSecIni;

        long tiempo10Hilos = ejecutarConHilos(helper, tabla, 10);
        long tiempo100Hilos = ejecutarConHilos(helper, tabla, 100);
        long tiempo1000Hilos = ejecutarConHilos(helper, tabla, 1000);

        System.out.println("Máximo calculado: " + maxSecuencial);
        System.out.println("----------------------------------------");
        System.out.println("Secuencial : " + tiempoSecuencial + " mseg");
        System.out.println("Con 10 hilos : " + tiempo10Hilos + " mseg");
        System.out.println("Con 100 hilos : " + tiempo100Hilos + " mseg");
        System.out.println("Con 1000 hilos: " + tiempo1000Hilos + " mseg");
    }

    private static long ejecutarConHilos(GestionaCalculaMaxHilo helper, int[] tabla, int numHilos) {
        long tIni = System.currentTimeMillis();

        List<Thread> hilos = new ArrayList<Thread>();
        List<CalculaMaxHilo> tareas = new ArrayList<CalculaMaxHilo>();

        try {
            for (int i = 0; i < numHilos; i++) {
                int[] limites = helper.calcularLimitesHilo(tabla.length, numHilos, i);
                CalculaMaxHilo tarea = new CalculaMaxHilo(tabla, limites[0], limites[1]);
                tareas.add(tarea);

                Thread hilo = new Thread(tarea);
                hilos.add(hilo);
                hilo.start();
            }

            for (Thread hilo : hilos) {
                hilo.join();
            }

            int maxGlobal = Integer.MIN_VALUE;
            for (CalculaMaxHilo tarea : tareas) {
                if (tarea.getMaximoTramo() > maxGlobal) {
                    maxGlobal = tarea.getMaximoTramo();
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }

        long tFin = System.currentTimeMillis();
        return tFin - tIni;
    }
}