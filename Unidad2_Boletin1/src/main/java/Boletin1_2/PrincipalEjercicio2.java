package Boletin1_2;

//Clase principal que crea los hilos a partir de las tareas Runnable y los arranca
public class PrincipalEjercicio2 {

 public static void main(String[] args) {
     // Instanciamos las tareas separadas del hilo
     Runnable tareaServicios = new TareaServicios();
     Runnable tareaProcesos = new TareaProcesos();

     // Asociamos cada tarea a un objeto Thread
     Thread hiloServicios = new Thread(tareaServicios);
     Thread hiloProcesos = new Thread(tareaProcesos);

     // Arrancamos ambos hilos con start para ejecutar run en hilos nuevos
     hiloServicios.start();
     hiloProcesos.start();
 }
}