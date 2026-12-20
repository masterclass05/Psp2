package ContadorFinal;

import java.io.File;
import java.io.IOException;

public class LanzadorContadoresPalabras {

    // Rutas de trabajo relativas al directorio de ejecución (user.dir) del proceso padre
    private final String dirClasses = "target/classes";
    private final String dirResources = "src/main/resources";
    private final String rutaFuente = "src/main/java/ContadorFinal/ContadorPalabras.java";

    // Compila el código fuente del hijo en dirSalida y devuelve el código de salida de javac (0 = OK)
    public int compila(String rutaFicheroFuente, String dirSalida) {
        int codigoSalida = 1; // Único punto de retorno: se asume error salvo que waitFor() devuelva otro código

        try {
            File destino = new File(dirSalida);
            if (!destino.exists()) {
                destino.mkdirs(); // Crea carpetas intermedias si no existen
            }

            ProcessBuilder pb = new ProcessBuilder("javac", "-d", dirSalida, rutaFicheroFuente);
            pb.inheritIO(); // Conecta salida/errores de javac a la consola del padre
            Process proceso = pb.start();
            codigoSalida = proceso.waitFor(); // Espera a que termine la compilación
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al compilar: " + e.getMessage());
        }

        return codigoSalida;
    }

    // Lanza un subproceso hijo para contar una palabra y devuelve el objeto Process sin bloquear aquí
    public Process Ejecuta(String rutaFichero, String palabra, String ficheroSalida) {
        Process proceso = null; // Único punto de retorno

        try {
            // Se invoca la clase cualificada con -cp apuntando a los .class compilados
            ProcessBuilder pb = new ProcessBuilder(
                    "java", "-cp", dirClasses, "ContadorFinal.ContadorPalabras", rutaFichero, palabra, ficheroSalida
            );
            pb.inheritIO(); // Evita que se llene el buffer del hijo y muestra sus trazas en consola
            proceso = pb.start();
        } catch (IOException e) {
            System.err.println("Error al lanzar el proceso para '" + palabra + "': " + e.getMessage());
        }

        return proceso;
    }

    public static void main(String[] args) {
        LanzadorContadoresPalabras lanzador = new LanzadorContadoresPalabras();
        String ficheroEntrada = lanzador.dirResources + File.separator + "texto.txt";
        String[] palabras = { "servicio", "hilo", "proceso", "multihilo", "concurrencia" };

        // Garantiza que exista la carpeta donde se leerá texto.txt y se escribirán los resultados
        File carpetaResources = new File(lanzador.dirResources);
        if (!carpetaResources.exists()) {
            carpetaResources.mkdirs();
        }

        // Paso 1: compilar antes de lanzar hijos
        int codigoCompilacion = lanzador.compila(lanzador.rutaFuente, lanzador.dirClasses);
        if (codigoCompilacion != 0) {
            System.err.println("La compilación falló con código: " + codigoCompilacion);
            System.exit(codigoCompilacion);
        }

        // Paso 2: lanzar un proceso hijo por palabra y esperar a que termine
        for (String palabra : palabras) {
            String ficheroSalida = lanzador.dirResources + File.separator + palabra + ".txt";
            Process hijo = lanzador.Ejecuta(ficheroEntrada, palabra, ficheroSalida);
            if (hijo != null) {
                try {
                    hijo.waitFor(); // Sincronización básica: espera el fin del hijo actual
                } catch (InterruptedException e) {
                    System.err.println("Espera interrumpida para '" + palabra + "': " + e.getMessage());
                }
            }
        }
        
    }
}