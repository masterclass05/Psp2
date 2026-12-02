package Ejercicio5;

//Hilo que invoca el método estático para los múltiplos de 7
public class MultiploEstaticoDe7 extends Thread {

 public MultiploEstaticoDe7() {
     super("MultiploEstaticoDe7");
 }

 @Override
 public void run() {
     MultiplosCooperativosEstaticos.imprimeMultiplos(7);
 }
}