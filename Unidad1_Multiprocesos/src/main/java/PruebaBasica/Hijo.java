package PruebaBasica;

//Ejemplo de Hijo que calcula una suma
public class Hijo {
 public static void main(String[] args) {
     try {
         int inicio = Integer.parseInt(args[0]); // Argumento 1
         int fin = Integer.parseInt(args[1]);    // Argumento 2

         int suma = 0;
         for (int i = inicio; i <= fin; i++) {
             suma += i;
         }

         // Envía el resultado al Padre por stdout
         System.out.println(suma);
         System.exit(0); // Código 0 = Éxito
     } catch (Exception e) {
         System.err.println("Error en el hijo: " + e.getMessage());
         System.exit(1); // Código != 0 = Error
     }
 }
}