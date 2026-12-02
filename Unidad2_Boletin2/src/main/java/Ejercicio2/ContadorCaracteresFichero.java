package Ejercicio2;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

// Tarea que cuenta el número de caracteres de un fichero de forma independiente
public class ContadorCaracteresFichero implements Runnable {

    private final Path fichero;
    private long totalCaracteres;

    public ContadorCaracteresFichero(Path fichero) {
        this.fichero = fichero;
    }

    public long getTotalCaracteres() {
        return totalCaracteres;
    }

    @Override
    public void run() {
        try {
            // Compatible con Java 8 y versiones superiores
            byte[] bytes = Files.readAllBytes(fichero);
            String contenido = new String(bytes, StandardCharsets.UTF_8);
            totalCaracteres = contenido.length();

            System.out.println("[" + Thread.currentThread().getName() + "] "
                    + fichero.getFileName() + " -> " + totalCaracteres + " caracteres");
        } catch (IOException e) {
            System.err.println("Error al leer el fichero " + fichero.getFileName()
                    + ": " + e.getMessage());
        }
    }
}