package Boletin1_8;

import java.util.Scanner;

//Clase principal que espera un Enter del usuario para interrumpir los hilos hijos
public class PrincipalEjercicio8 {

 public static void main(String[] args) {
     HiloServicios hiloServicios = new HiloServicios();
     HiloProcesos hiloProcesos = new HiloProcesos();

     // Arrancamos los dos hilos hijos
     hiloServicios.start();
     hiloProcesos.start();

     // El hilo principal espera a que el usuario pulse Enter
     Scanner scanner = new Scanner(System.in);
     System.out.println("Pulsa ENTER para detener los hilos...");
     scanner.nextLine();

     // Solicitamos la interrupción de ambos hilos hijos
     hiloServicios.interrupt();
     hiloProcesos.interrupt();

     // Esperamos con join() a que ambos hilos concluyan su ejecución
     try {
         hiloServicios.join();
         hiloProcesos.join();
     } catch (InterruptedException e) {
         Thread.currentThread().interrupt();
     }

     scanner.close();
     System.out.println("Programa finalizado.");
 }
}
