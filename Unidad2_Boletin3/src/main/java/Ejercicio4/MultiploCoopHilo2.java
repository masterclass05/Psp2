package Ejercicio4;

//Hilo dedicado a imprimir los múltiplos de 2 sobre el objeto compartido
public class MultiploCoopHilo2 extends Thread {

 private final MultiplosCooperativos objetoMultiplo;

 public MultiploCoopHilo2(MultiplosCooperativos objetoMultiplo) {
     super("Hilo-Coop-2");
     this.objetoMultiplo = objetoMultiplo;
 }

 @Override
 public void run() {
     objetoMultiplo.imprimeMultiplos(2);
 }
}