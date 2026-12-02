package Boletin1_2;

//Tarea concurrente que imprime SERVICIOS de forma indefinida cada 500 ms
public class TareaServicios implements Runnable {

 @Override
 public void run() {
     // Bucle infinito que define la tarea del hilo
     while (true) {
         System.out.println("SERVICIOS");
         try {
             // Pausa el hilo durante 500 ms y pasa a TIMED_WAITING
             Thread.sleep(500);
         } catch (InterruptedException e) {
             // Restaura la marca de interrupción y sale del bucle
             Thread.currentThread().interrupt();
             break;
         }
     }
 }
}