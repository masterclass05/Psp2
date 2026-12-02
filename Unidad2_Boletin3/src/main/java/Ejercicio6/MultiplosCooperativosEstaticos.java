package Ejercicio6;

//Sincronización a nivel de clase: solo un hilo puede ejecutar el método estático a la vez
public class MultiplosCooperativosEstaticos {

 public static synchronized void imprimeMultiplos(int numero) {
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