package Boletin1_3;

//Tarea que imprime SERVICIOS cada 500 ms un número fijo de veces para poder observar el final del hilo
public class TareaServicios implements Runnable {

 @Override
 public void run() {
     // Ejecutamos 4 veces para que el hilo complete su tarea y llegue a TERMINATED
     for (int i = 0; i < 4; i++) {
         System.out.println("SERVICIOS");
         try {
             // Pausa de 500 ms: el hilo pasa a TIMED_WAITING
             Thread.sleep(500);
         } catch (InterruptedException e) {
             // Si se interrumpe durante la espera, restauramos la marca y salimos
             Thread.currentThread().interrupt();
             break;
         }
     }
 }
}