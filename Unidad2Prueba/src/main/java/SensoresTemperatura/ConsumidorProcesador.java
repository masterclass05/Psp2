package SensoresTemperatura;

//Clase de consumidores: extrae lecturas de la cola hasta recibir -1
public class ConsumidorProcesador implements Runnable {
 private final String nombre;
 private final ColaLecturas cola;
 private final int fin;
 private int totalLecturas = 0;
 private int sumaProcesada = 0;

 public ConsumidorProcesador(String nombre, ColaLecturas cola, int fin) {
     this.nombre = nombre;
     this.cola = cola;
     this.fin = fin;
 }

 @Override
 public void run() {
     Thread.currentThread().setName(nombre);
     try {
         while (true) {
             // SECCIÓN CRÍTICA (delegada): sacar elemento de forma sincronizada
             int lectura = cola.tomar();
             if (lectura == fin) {
                 System.out.println(nombre + " recibe aviso de fin (" + fin + ").");
                 break;
             }
             Thread.sleep(80);
             // Acumulador propio de este hilo (sin carrera entre consumidores)
             totalLecturas++;
             sumaProcesada += lectura;
             System.out.println(nombre + " procesa: " + lectura);
         }
     } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
     }
 }

 public int getTotalLecturas() {
     return totalLecturas;
 }

 public int getSumaProcesada() {
     return sumaProcesada;
 }
}