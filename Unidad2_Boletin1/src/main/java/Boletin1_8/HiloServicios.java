package Boletin1_8;

//Hilo que imprime SERVICIOS cada 500 ms hasta que sea interrumpido
public class HiloServicios extends Thread {

 @Override
 public void run() {
     // Se ejecuta mientras el hilo actual no tenga activada la marca de interrupción
     while (!Thread.currentThread().isInterrupted()) {
         System.out.println("SERVICIOS");
         try {
             // Pausa de 500 ms; si recibe interrupt() aquí, lanza InterruptedException
             Thread.sleep(500);
         } catch (InterruptedException e) {
             // La excepción limpia la marca de interrupción, así que la restauramos para salir del bucle
             Thread.currentThread().interrupt();
             break;
         }
     }
     System.out.println("Hilo SERVICIOS finalizado.");
 }
}