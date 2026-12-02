package Ejercicio5;

//Hilo que invoca el método estático para los múltiplos de 3
public class MultiploEstaticoDe3 extends Thread {

 public MultiploEstaticoDe3() {
     super("MultiploEstaticoDe3");
 }

 @Override
 public void run() {
     MultiplosCooperativosEstaticos.imprimeMultiplos(3);
 }
}