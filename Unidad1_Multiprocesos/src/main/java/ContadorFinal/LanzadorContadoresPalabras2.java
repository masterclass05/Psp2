package ContadorFinal;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class LanzadorContadoresPalabras2 {

    private final String dirClasses = "target/classes";
    private final String dirResources = "src/main/resources/";
    private final String rutaFuente = "src/main/java/ContadorFinal/ContadorPalabras.java";

    public int compila(String rutaFicheroFuente, String dirSalida) {
        int codigoSalida = 1;

        try {
            File destino = new File(dirSalida);
            if (!destino.exists()) {
                destino.mkdirs();
            }

            ProcessBuilder pb = new ProcessBuilder("javac", "-d", dirSalida, rutaFicheroFuente);
            pb.inheritIO();
            Process proceso = pb.start();
            codigoSalida = proceso.waitFor();
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al compilar: " + e.getMessage());
        }

        return codigoSalida;
    }

    public Process Ejecuta(String rutaFichero, String palabra, String ficheroSalida) {
        Process proceso = null;

        try {
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp", dirClasses, "ContadorFinal.ContadorPalabras", rutaFichero, palabra, ficheroSalida
            );
            pb.inheritIO();
            proceso = pb.start();
        } catch (IOException e) {
            System.err.println("Error al lanzar el proceso para '" + palabra + "': " + e.getMessage());
        }

        return proceso;
    }

    public int leerContadorDesdeFichero(String rutaFichero) {
        int valor = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(rutaFichero))) {
            String linea = br.readLine();
            if (linea != null) {
                valor = Integer.parseInt(linea.trim());
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error al leer '" + rutaFichero + "': " + e.getMessage());
        }

        return valor;
    }

    public static void main(String[] args) {
        LanzadorContadoresPalabras2 lanzador = new LanzadorContadoresPalabras2();
        String ficheroEntrada = lanzador.dirResources + "texto.txt";
        String[] palabras = { "servicio", "hilo", "proceso", "multihilo", "concurrencia" };

        File carpetaResources = new File(lanzador.dirResources);
        if (!carpetaResources.exists()) {
            carpetaResources.mkdirs();
        }

        int codigoCompilacion = lanzador.compila(lanzador.rutaFuente, lanzador.dirClasses);
        if (codigoCompilacion != 0) {
            System.err.println("La compilación falló con código: " + codigoCompilacion);
            System.exit(codigoCompilacion);
        }

        List<Process> procesos = new ArrayList<>();
        List<String> ficherosSalida = new ArrayList<>();

        for (String palabra : palabras) {
            String ficheroSalida = lanzador.dirResources + palabra + ".txt";
            ficherosSalida.add(ficheroSalida);
            procesos.add(lanzador.Ejecuta(ficheroEntrada, palabra, ficheroSalida));
        }

        for (int i = 0; i < procesos.size(); i++) {
            Process hijo = procesos.get(i);
            if (hijo != null) {
                try {
                    int codigo = hijo.waitFor();
                    if (codigo != 0) {
                        System.err.println("El proceso para '" + palabras[i] + "' terminó con código: " + codigo);
                    }
                } catch (InterruptedException e) {
                    System.err.println("Espera interrumpida para '" + palabras[i] + "': " + e.getMessage());
                }
            }
        }

        int total = 0;
        int[] conteos = new int[palabras.length];
        
        for (int i = 0; i < palabras.length; i++) {
            conteos[i] = lanzador.leerContadorDesdeFichero(ficherosSalida.get(i));
            total += conteos[i];
        }

        String frase = "Aparecen ";

        for (int i = 0; i < palabras.length; i++) {
            frase = frase + conteos[i] + " veces la palabra " + palabras[i];
            if (i < palabras.length - 1) {
                frase = frase + ", ";
            }
        }

        System.out.println("Todas las palabras aparecen un total de " + total + " veces");
        System.out.println(frase);
    }
}