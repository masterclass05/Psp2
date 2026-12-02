package Ejercicio2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

// Clase principal que lanza un hilo por cada fichero dentro de la carpeta resources
public class ContarCaracteresResources {

    public static void main(String[] args) {
        // Ruta habitual a la carpeta resources del proyecto
        Path carpetaResources = Paths.get("src//main//resources");

        if (!Files.exists(carpetaResources) || !Files.isDirectory(carpetaResources)) {
            System.err.println("No existe la carpeta resources en: " + carpetaResources.toAbsolutePath());
            return;
        }

        List<ContadorCaracteresFichero> tareas = new ArrayList<>();
        List<Thread> hilos = new ArrayList<>();

        // Recorremos los elementos dentro de resources y filtramos solo ficheros regulares
        try (Stream<Path> elementos = Files.list(carpetaResources)) {
            elementos.filter(Files::isRegularFile).forEach(fichero -> {
                ContadorCaracteresFichero tarea = new ContadorCaracteresFichero(fichero);
                Thread hilo = new Thread(tarea, "Hilo-" + fichero.getFileName());
                tareas.add(tarea);
                hilos.add(hilo);
            });
        } catch (IOException e) {
            System.err.println("Error al recorrer la carpeta resources: " + e.getMessage());
            return;
        }

        if (hilos.isEmpty()) {
            System.out.println("No se encontraron ficheros en la carpeta resources.");
            return;
        }

        // Arrancamos todos los hilos para que procesen los ficheros en paralelo
        for (Thread hilo : hilos) {
            hilo.start();
        }

        // Esperamos con join() a que todos los hilos terminen su trabajo
        for (Thread hilo : hilos) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        long sumaTotal = 0;
        for (ContadorCaracteresFichero tarea : tareas) {
            sumaTotal += tarea.getTotalCaracteres();
        }

        System.out.println("Procesamiento finalizado. Total de caracteres entre todos los ficheros: " + sumaTotal);
    }
}