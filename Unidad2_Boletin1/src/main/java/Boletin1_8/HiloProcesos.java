package Boletin1_8;

//Hilo que imprime PROCESOS cada 500 ms hasta que sea interrumpido
public class HiloProcesos extends Thread {

 @Override
 public void run() {
     // Se ejecuta mientras el hilo actual no tenga activada la marca de interrupción
     while (!Thread.currentThread().isInterrupted()) {
         System.out.println("PROCESOS");
         try {
             // Pausa de 500 ms; si recibe interrupt() aquí, lanza InterruptedException
             Thread.sleep(500);
         } catch (InterruptedException e) {
             // Restauramos la marca de interrupción y salimos del bucle
             Thread.currentThread().interrupt();
             break;
         }
     }
     System.out.println("Hilo PROCESOS finalizado.");
 }
}