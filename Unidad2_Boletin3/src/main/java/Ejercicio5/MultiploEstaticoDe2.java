package Ejercicio5;

//Hilo que invoca el método estático para los múltiplos de 2
public class MultiploEstaticoDe2 extends Thread {

 public MultiploEstaticoDe2() {
     super("MultiploEstaticoDe2");
 }

 @Override
 public void run() {
     MultiplosCooperativosEstaticos.imprimeMultiplos(2);
 }
}