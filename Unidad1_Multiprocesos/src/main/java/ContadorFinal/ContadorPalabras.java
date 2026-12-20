package ContadorFinal; // Paquete del proyecto; al ejecutarlo con java -cp se usa ContadorFinal.ContadorPalabras

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class ContadorPalabras {

    // Cuenta cuántas veces aparece "palabra" en "nombreFicheroEntrada" y vuelca el total en "nombreFicheroResultado"
    public void contarPalabras(String nombreFicheroEntrada, String palabra, String nombreFicheroResultado)
            throws FileNotFoundException, IOException {
        int contador = 0;

        // try-with-resources cierra automáticamente FileReader y BufferedReader al terminar
        try (BufferedReader br = new BufferedReader(new FileReader(nombreFicheroEntrada))) {
            String linea;
            // Lee el archivo línea a línea hasta llegar al final (null)
            while ((linea = br.readLine()) != null) {
                // Divide la línea por caracteres que no sean palabra (espacios, comas, puntos, etc.)
                String[] tokens = linea.split("\\W+");
                for (String token : tokens) {
                    // Comparación exacta (sensible a mayúsculas y tildes)
                    if (token.equals(palabra)) {
                        contador++;
                    }
                }
            }
        }

        // Sobrescribe o crea el fichero de salida con el número total encontrado
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreFicheroResultado))) {
            pw.println(contador);
        }
    }

    // Punto de entrada obligatorio de la JVM para cada subproceso hijo
    public static void main(String[] args) throws FileNotFoundException, IOException {
        // Se exigen 3 argumentos: ficheroEntrada, palabra y ficheroSalida
        if (args.length < 3) {
            System.err.println("Uso: java ContadorFinal.ContadorPalabras <ficheroEntrada> <palabra> <ficheroSalida>");
            System.exit(1);
        }

        String nombreFicheroEntrada = args[0];
        String palabra = args[1];
        String nombreFicheroResultado = args[2];

        // Se instancia la clase porque contarPalabras no es estático
        ContadorPalabras contador = new ContadorPalabras();
        contador.contarPalabras(nombreFicheroEntrada, palabra, nombreFicheroResultado);
    }
}