package Ejercicio5;

//Clase de utilidad con método estático para imprimir los 10 primeros múltiplos cada medio segundo
public class MultiplosCooperativosEstaticos {

 public static void imprimeMultiplos(int numero) {
     for (int i = 1; i <= 10; i++) {
         int multiplo = numero * i;
         System.out.println("[" + Thread.currentThread().getName() + "] Múltiplo de "
                 + numero + " (" + i + "º): " + multiplo);

         try {
             Thread.sleep(500);
         } catch (InterruptedException e) {
             Thread.currentThread().interrupt();
             System.err.println("Hilo interrumpido al calcular múltiplos de " + numero);
             return;
         }
     }
 }
}