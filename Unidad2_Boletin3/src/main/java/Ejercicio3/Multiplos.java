package Ejercicio3;

//Tarea que imprime los 10 primeros múltiplos de un número cada medio segundo
public class Multiplos implements Runnable {

 private final int numero;

 public Multiplos(int numero) {
     this.numero = numero;
 }

 private void imprimirMultiplos() {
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