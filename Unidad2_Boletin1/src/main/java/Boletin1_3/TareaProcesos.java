package Boletin1_3;

//Tarea que imprime PROCESOS cada 500 ms un número fijo de veces
public class TareaProcesos implements Runnable {

 @Override
 public void run() {
     // Ejecutamos 4 veces para observar su ciclo completo hasta TERMINATED
     for (int i = 0; i < 4; i++) {
         System.out.println("PROCESOS");
         try {
             // Pausa de 500 ms: el hilo pasa a TIMED_WAITING
             Thread.sleep(500);
         } catch (InterruptedException e) {
             Thread.currentThread().interrupt();
             break;
         }
     }
 }
}