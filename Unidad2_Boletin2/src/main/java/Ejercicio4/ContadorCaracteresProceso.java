package Ejercicio4;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// Proceso independiente que cuenta los caracteres de un fichero y los imprime por salida estándar
public class ContadorCaracteresProceso {

    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Uso: java ContadorCaracteresProceso <rutaFichero>");
            System.exit(1);
        }

        Path ruta = Paths.get(args[0]);
        try {
            byte[] bytes = Files.readAllBytes(ruta);
            String contenido = new String(bytes, StandardCharsets.UTF_8);
            System.out.println(contenido.length());
        } catch (IOException e) {
            System.err.println("Error al leer " + ruta + ": " + e.getMessage());
            System.exit(2);
        }
    }
}