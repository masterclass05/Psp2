package Ejercicio1;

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
     Thread hiloActual = Thread.currentThread();

     // Incrementa el número de veces que come
     vecesComido++;

     // Muestra el nombre del cuidador, su prioridad y que la mascota comienza a comer
     System.out.println(hiloActual.getName() + " [prioridad: " + hiloActual.getPriority()
             + "] -> La mascota " + nombre + " ha comenzado a comer.");

     // Duerme al hilo 1 segundo * número de veces que ha comido
     try {
         Thread.sleep(1000L * vecesComido);
     } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
     }

     // Indica que la mascota ha terminado de comer
     System.out.println(hiloActual.getName() + " [prioridad: " + hiloActual.getPriority()
             + "] -> La mascota " + nombre + " ha terminado de comer.");
 }

 @Override
 public void run() {
     comer();
 }
}