package Ejercicio4;

//Recurso compartido por los hilos que imprime los 10 primeros múltiplos de un número dado
public class MultiplosCooperativos {

 public void imprimeMultiplos(int numero) {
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