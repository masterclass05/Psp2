package Base;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public class FicheroBase {

    // [FIJO] Garantiza que exista el directorio antes de leer o volcar ficheros
    public void asegurarCarpeta(String rutaCarpeta) {
        File carpeta = new File(rutaCarpeta);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
    }

    // [FIJO] Lee todas las líneas cerrando el flujo automáticamente con try-with-resources
    public List<String> leerLineas(String rutaFichero) throws IOException {
        List<String> lineas = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaFichero))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                lineas.add(linea); // [ADAPTAR] Si el fichero es enorme, procesa línea a línea en el método del ejercicio
            }
        }

        return lineas;
    }

    // [FIJO] Escribe texto sobrescribiendo el fichero de destino y cerrando el flujo al acabar
    public void escribirTexto(String rutaFichero, String contenido) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter(rutaFichero))) {
            pw.println(contenido); // [ADAPTAR] Usa print/append o cambia el formato si el enunciado pide otra estructura
        }
    }
}