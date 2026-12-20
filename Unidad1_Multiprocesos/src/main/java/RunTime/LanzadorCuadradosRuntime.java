package RunTime;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class LanzadorCuadradosRuntime {

    private final String dirClasses = "target/classes";
    private final String rutaFuente = "src/main/java/ContadorFinal/CalculadoraCuadrado.java";

    public int compila(String rutaFicheroFuente, String dirSalida) {
        int codigoSalida = 1;

        try {
            File destino = new File(dirSalida);
            if (!destino.exists()) {
                destino.mkdirs();
            }

            // Con Runtime se le pasa un array de String directamente a exec()
            String[] comando = { "javac", "-d", dirSalida, rutaFicheroFuente };
            Process proceso = Runtime.getRuntime().exec(comando);

            // Runtime NO tiene inheritIO(). Si hay errores de compilación, se leen con getErrorStream()
            leerFlujo(proceso.getErrorStream(), true);

            codigoSalida = proceso.waitFor();
        } catch (IOException | InterruptedException e) {
            System.err.println("Error al compilar: " + e.getMessage());
        }

        return codigoSalida;
    }

    public Process ejecuta(int numero) {
        Process proceso = null;

        try {
            String[] comando = {
                    "java", "-cp", dirClasses, "ContadorFinal.CalculadoraCuadrado", String.valueOf(numero)
            };
            // Lanza el subproceso usando la instancia única de Runtime
            proceso = Runtime.getRuntime().exec(comando);
        } catch (IOException e) {
            System.err.println("Error al lanzar el hijo para " + numero + ": " + e.getMessage());
        }

        return proceso;
    }

    // Método auxiliar para leer salida estándar o de error del proceso
    public String leerSalidaProceso(Process proceso) {
        StringBuilder salida = new StringBuilder();

        if (proceso != null) {
            try (BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()))) {
                String linea;
                while ((linea = br.readLine()) != null) {
                    if (salida.length() > 0) {
                        salida.append("\n");
                    }
                    salida.append(linea);
                }
            } catch (IOException e) {
                System.err.println("Error al leer la salida del hijo: " + e.getMessage());
            }
        }

        return salida.toString().trim();
    }

    private void leerFlujo(java.io.InputStream flujo, boolean esError) {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(flujo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (esError) {
                    System.err.println(linea);
                } else {
                    System.out.println(linea);
                }
            }
        } catch (IOException e) {
            System.err.println("Error leyendo el flujo: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        LanzadorCuadradosRuntime lanzador = new LanzadorCuadradosRuntime();
        int[] numeros = { 2, 4, 6, 8 };

        // 1. Compilar
        int codigoCompilacion = lanzador.compila(lanzador.rutaFuente, lanzador.dirClasses);
        if (codigoCompilacion != 0) {
            System.err.println("Error de compilación: " + codigoCompilacion);
            System.exit(codigoCompilacion);
        }

        // 2. Lanzar todos los procesos en paralelo
        List<Process> procesos = new ArrayList<>();
        for (int numero : numeros) {
            procesos.add(lanzador.ejecuta(numero));
        }

        // 3. Leer salida de cada proceso y esperar a que termine
        int sumaTotal = 0;
        for (int i = 0; i < procesos.size(); i++) {
            Process hijo = procesos.get(i);
            String textoResultado = lanzador.leerSalidaProceso(hijo);

            if (hijo != null) {
                try {
                    int codigo = hijo.waitFor();
                    if (codigo != 0) {
                        System.err.println("El hijo para " + numeros[i] + " falló con código " + codigo);
                    }
                } catch (InterruptedException e) {
                    System.err.println("Espera interrumpida: " + e.getMessage());
                }
            }

            if (!textoResultado.isEmpty()) {
                int valor = Integer.parseInt(textoResultado);
                sumaTotal += valor;
                System.out.println("Cuadrado de " + numeros[i] + " = " + valor);
            }
        }

        System.out.println("Suma total: " + sumaTotal);
    }
}
