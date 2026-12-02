package Ejercicio3;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// Tarea que cuenta los caracteres de un fichero en su propio hilo
public class ContadorCaracteresHilo implements Runnable {

    private final String rutaArchivo;
    private int contador;

    public ContadorCaracteresHilo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.contador = 0;
    }

    public int getContador() {
        return contador;
    }

    @Override
    public void run() {
        try {
            Path path = Paths.get(rutaArchivo);
            byte[] bytes = Files.readAllBytes(path);
            String contenido = new String(bytes, StandardCharsets.UTF_8);
            contador = contenido.length();
        } catch (IOException e) {
            System.err.println("Error al leer " + rutaArchivo + ": " + e.getMessage());
        }
    }
}