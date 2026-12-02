package Ejercicio6;

//Al compartir el mismo objeto entre los 3 hilos, el monitor permite un hilo cada vez
public class MultiplosCooperativos {

 public synchronized void imprimeMultiplos(int numero) {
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