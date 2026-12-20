package PruebaBasica;

import java.io.*;
import java.nio.file.Paths;

public class Padre {
	private static final String DIR_CLASSES = "target/classes";
    public static void main(String[] args) {
        try {
        	
            // 1. Preparar el comando Java con paquete.Clase
            ProcessBuilder pb = new ProcessBuilder(
                "java", "-cp", DIR_CLASSES, "PruebaBasica.Hijo", "1", "100"
            );

            // 2. Iniciar el proceso
            Process p = pb.start();

            // 3. Leer stdout del hijo antes de waitFor() para evitar bloqueos de buffer
            BufferedReader br = new BufferedReader(
                new InputStreamReader(p.getInputStream())
            );
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("Resultado recibido del hijo: " + linea);
            }

            // 4. Leer stderr del hijo
            BufferedReader brError = new BufferedReader(
                new InputStreamReader(p.getErrorStream())
            );
            String lineaError;
            while ((lineaError = brError.readLine()) != null) {
                System.err.println("Error del hijo: " + lineaError);
            }

            // 5. Esperar fin y comprobar código de salida
            int exitCode = p.waitFor();
            System.out.println("El hijo terminó con código: " + exitCode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}