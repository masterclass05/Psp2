package Ejercicio4;

//Hilo dedicado a imprimir los múltiplos de 3 sobre el objeto compartido
public class MultiploCoopHilo3 extends Thread {

 private final MultiplosCooperativos objetoMultiplo;

 public MultiploCoopHilo3(MultiplosCooperativos objetoMultiplo) {
     super("Hilo-Coop-3");
     this.objetoMultiplo = objetoMultiplo;
 }

 @Override
 public void run() {
     objetoMultiplo.imprimeMultiplos(3);
 }
}