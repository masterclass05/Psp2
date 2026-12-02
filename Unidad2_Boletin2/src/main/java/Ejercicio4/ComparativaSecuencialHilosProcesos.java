package Ejercicio4;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class ComparativaSecuencialHilosProcesos {

    public static void main(String[] args) {
        String rutaDirectorio = "src//main//resources//";
        List<String> ficheros = new ArrayList<String>();
        ficheros.add(rutaDirectorio + "app.log");
        ficheros.add(rutaDirectorio + "concurrencia.txt");
        ficheros.add(rutaDirectorio + "app.log");
        ficheros.add(rutaDirectorio + "concurrencia.txt");

        // 1. Ejecución secuencial
        long tComienzoSecuencial = System.currentTimeMillis();
        int totalSecuencial = contarSecuencial(ficheros);
        long tFinSecuencial = System.currentTimeMillis();
        long tiempoSecuencial = tFinSecuencial - tComienzoSecuencial;
        System.out.println("[1. Secuencial] Total caracteres: " + totalSecuencial
                + " | Tiempo: " + tiempoSecuencial + " mseg");

        // 2. Ejecución con hilos
        long tComienzoHilos = System.currentTimeMillis();
        int totalHilos = contarConHilos(ficheros);
        long tFinHilos = System.currentTimeMillis();
        long tiempoHilos = tFinHilos - tComienzoHilos;
        System.out.println("[2. Hilos]      Total caracteres: " + totalHilos
                + " | Tiempo: " + tiempoHilos + " mseg");

        // 3. Ejecución lanzando un proceso por cada fichero
        long tComienzoProcesos = System.currentTimeMillis();
        int totalProcesos = contarConProcesos(ficheros);
        long tFinProcesos = System.currentTimeMillis();
        long tiempoProcesos = tFinProcesos - tComienzoProcesos;
        System.out.println("[3. Procesos]   Total caracteres: " + totalProcesos
                + " | Tiempo: " + tiempoProcesos + " mseg");
    }

    private static int contarSecuencial(List<String> ficheros) {
        int total = 0;
        for (String archivo : ficheros) {
            try {
                byte[] bytes = Files.readAllBytes(Paths.get(archivo));
                String contenido = new String(bytes, StandardCharsets.UTF_8);
                total += contenido.length();
            } catch (IOException e) {
                System.err.println("Error al leer " + archivo + ": " + e.getMessage());
            }
        }
        return total;
    }

    private static int contarConHilos(List<String> ficheros) {
        List<Thread> hilos = new ArrayList<Thread>();
        List<ContadorCaracteresHilo> contadores = new ArrayList<ContadorCaracteresHilo>();

        for (String archivo : ficheros) {
            ContadorCaracteresHilo tarea = new ContadorCaracteresHilo(archivo);
            contadores.add(tarea);
            Thread hilo = new Thread(tarea);
            hilos.add(hilo);
            hilo.start();
        }

        for (Thread h : hilos) {
            try {
                h.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        int total = 0;
        for (ContadorCaracteresHilo c : contadores) {
            total += c.getContador();
        }
        return total;
    }

    private static int contarConProcesos(List<String> ficheros) {
        String javaBin = System.getProperty("java.home") + File.separator + "bin" + File.separator + "java";
        String classpath = System.getProperty("java.class.path");
        int total = 0;

        for (String archivo : ficheros) {
            ProcessBuilder pb = new ProcessBuilder(
                    javaBin,
                    "-cp",
                    classpath,
                    "Ejercicio4.ContadorCaracteresProceso",
                    archivo
            );
            try {
                Process proceso = pb.start();
                StringBuilder salida = new StringBuilder();

                try (BufferedReader reader = new BufferedReader(
                        new InputStreamReader(proceso.getInputStream(), StandardCharsets.UTF_8))) {
                    String linea;
                    while ((linea = reader.readLine()) != null) {
                        salida.append(linea.trim());
                    }
                }

                int exitCode = proceso.waitFor();
                if (exitCode == 0 && salida.length() > 0) {
                    total += Integer.parseInt(salida.toString());
                } else {
                    System.err.println("El proceso para " + archivo + " terminó con código: " + exitCode);
                }
            } catch (IOException e) {
                System.err.println("Error al lanzar proceso para " + archivo + ": " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        return total;
    }
}