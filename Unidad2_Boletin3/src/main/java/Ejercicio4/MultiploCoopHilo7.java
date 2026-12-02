package Ejercicio4;

//Hilo dedicado a imprimir los múltiplos de 7 sobre el objeto compartido
public class MultiploCoopHilo7 extends Thread {

 private final MultiplosCooperativos objetoMultiplo;

 public MultiploCoopHilo7(MultiplosCooperativos objetoMultiplo) {
     super("Hilo-Coop-7");
     this.objetoMultiplo = objetoMultiplo;
 }

 @Override
 public void run() {
     objetoMultiplo.imprimeMultiplos(7);
 }
}