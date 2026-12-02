package Ejercicio6;

//Cada instancia posee su propio monitor; al haber 3 objetos no se bloquean entre sí
public class Multiplos implements Runnable {

 private final int numero;

 public Multiplos(int numero) {
     this.numero = numero;
 }

 private synchronized void imprimirMultiplos() {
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

 @Override
 public void run() {
     imprimirMultiplos();
 }
}