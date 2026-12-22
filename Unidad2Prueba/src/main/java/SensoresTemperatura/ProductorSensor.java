package SensoresTemperatura;

import java.util.Random;

//Clase de productores: genera lecturas y las inserta en la cola compartida
public class ProductorSensor implements Runnable {
 private final String nombre;
 private final ColaLecturas cola;
 private final int numLecturas;
 private final Random random = new Random();

 public ProductorSensor(String nombre, ColaLecturas cola, int numLecturas) {
     this.nombre = nombre;
     this.cola = cola;
     this.numLecturas = numLecturas;
 }

 @Override
 public void run() {
     Thread.currentThread().setName(nombre);
     try {
         for (int i = 0; i < numLecturas; i++) {
             // SECCIÓN CRÍTICA (delegada): generar valor y meterlo en el monitor
             int temperatura = random.nextInt(20) + 15; // Entre 15 y 34 inclusive
             System.out.println(nombre + " genera: " + temperatura);
             cola.poner(temperatura);
             Thread.sleep(500);
         }
     } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
     }
 }
}