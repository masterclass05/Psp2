package Boletin1_5;

//Representa a una mascota compartida entre varios cuidadores e implementa Runnable
public class Mascota implements Runnable {

 private final String nombre;
 private int vecesComido;

 public Mascota(String nombre) {
     this.nombre = nombre;
     this.vecesComido = 0;
 }

 public String getNombre() {
     return nombre;
 }

 public int getVecesComido() {
     return vecesComido;
 }

 // Acción que realiza cada hilo cuidador al alimentar a la mascota
 public void comer() {
     // 1. Incrementa el número de veces que come (operación no atómica: leer, sumar y escribir)
     vecesComido++;

     // 2. Indica que la mascota ha comenzado a comer
     System.out.println("La mascota con nombre " + nombre + " ha comenzado a comer.");

     // 3. Duerme al hilo 1 segundo * número de veces que ha comido
     try {
         Thread.sleep(1000L * vecesComido);
     } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
     }

     // 4. Indica que la mascota ha terminado de comer
     System.out.println("La mascota con nombre " + nombre + " ha terminado de comer.");
 }

 @Override
 public void run() {
     comer();
 }
}