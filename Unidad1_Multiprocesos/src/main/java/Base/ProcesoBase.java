package Base;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ProcesoBase {

    // [FIJO] Compila un .java en dirSalida y devuelve el código de salida de javac (0 = OK)
    public int compilarJava(String rutaFuente, String dirSalida) {
        int codigoSalida = 1; // [FIJO] Único punto de retorno; se asume error salvo éxito en waitFor()

        try {
            File destino = new File(dirSalida);
            if (!destino.exists()) {
                destino.mkdirs(); // [FIJO] Crea carpetas intermedias si no existen
            }

            // [ADAPTAR] Añade flags como "--release 21" solo si necesitas forzar compatibilidad de versión
            ProcessBuilder pb = new ProcessBuilder("javac", "-d", dirSalida, rutaFuente);
            pb.inheritIO(); // [FIJO en compilación] Muestra errores/avisos de javac en la consola del padre
            Process proceso = pb.start();
            codigoSalida = proceso.waitFor(); // [FIJO] Bloquea hasta que termina la compilación
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al compilar: " + e.getMessage());
        }

        return codigoSalida;
    }

    // [FIJO] Lanza una clase Java en otro proceso usando -cp y devuelve su Process
    public Process lanzarClaseJava(String dirClasses, String claseCualificada, String[] argumentos, boolean heredarIO) {
        Process proceso = null; // [FIJO] Único punto de retorno

        try {
            List<String> comando = new ArrayList<>();
            comando.add("java"); // [ADAPTAR] Si hay mezcla de JDKs, cámbialo por System.getProperty("java.home") + .../bin/java
            comando.add("-cp");
            comando.add(dirClasses); 
            comando.add(claseCualificada); // [ADAPTAR] Formato "Paquete.ClaseHija"

            if (argumentos != null) {
                for (String arg : argumentos) {
                    comando.add(arg); // [ADAPTAR] Orden y número de argumentos según el main del hijo
                }
            }

            ProcessBuilder pb = new ProcessBuilder(comando);
            if (heredarIO) {
                pb.inheritIO(); // [ADAPTAR] true para salida a consola/fichero; false si vas a leer getInputStream()
            }
            proceso = pb.start();
        } catch (IOException e) {
            System.err.println("Error al lanzar " + claseCualificada + ": " + e.getMessage());
        }

        return proceso;
    }

    // [FIJO] Espera a que termine un proceso hijo y devuelve su código de salida
    public int esperarProceso(Process proceso) {
        int codigoSalida = 1; // [FIJO] Único punto de retorno

        if (proceso != null) {
            try {
                codigoSalida = proceso.waitFor(); // [FIJO] Sincronización básica entre padre e hijo
            } catch (InterruptedException e) {
                System.err.println("Espera interrumpida: " + e.getMessage());
            }
        }

        return codigoSalida;
    }
}