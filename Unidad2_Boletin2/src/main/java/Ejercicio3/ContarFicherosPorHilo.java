package Ejercicio3;

import java.util.ArrayList;
import java.util.List;

public class ContarFicherosPorHilo {

    public static void main(String[] args) {
        String rutaDirectorio = "src//main//resources//";
        List<String> ficheros = new ArrayList<String>();
        long t_comienzo = 0;
        long t_fin = 0;
        int caracteresTotales = 0;

        ficheros.add(rutaDirectorio + "app.log");
        ficheros.add(rutaDirectorio + "concurrencia.txt");
        ficheros.add(rutaDirectorio + "app.log");
        ficheros.add(rutaDirectorio + "concurrencia.txt");

        List<Thread> hilos = new ArrayList<Thread>();
        List<ContadorCaracteresHilo> contadores = new ArrayList<ContadorCaracteresHilo>();

        t_comienzo = System.currentTimeMillis();

        for (String archivo : ficheros) {
            // Crear y ejecutar un hilo para cada archivo
            ContadorCaracteresHilo contador = new ContadorCaracteresHilo(archivo);
            contadores.add(contador);
            Thread hilo = new Thread(contador);

            hilos.add(hilo);
            hilo.start();
        }

        // Todos los hilos están creados y en estado RUNNABLE
        for (Thread h : hilos) {
            try {
                h.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            }
        }

        t_fin = System.currentTimeMillis();
        long tiempototal = t_fin - t_comienzo;
        System.out.println("El proceso total ha tardado= " + tiempototal + "mseg");

        for (ContadorCaracteresHilo c : contadores) {
            caracteresTotales = caracteresTotales + c.getContador();
        }

        System.out.println("Total de caracteres: "+caracteresTotales);
    }
}