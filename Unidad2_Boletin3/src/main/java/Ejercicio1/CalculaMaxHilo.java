package Ejercicio1;

//Tarea que calcula el valor máximo dentro de un subrango [inicio, fin] de la tabla compartida
public class CalculaMaxHilo implements Runnable {

	 private int[] tabla;
	 private int inicio;
	 private int fin;
	 private int maximoTramo;
	
	 public CalculaMaxHilo() {
	 }
	
	 public CalculaMaxHilo(int[] tabla, int inicio, int fin) {
	     this.tabla = tabla;
	     this.inicio = inicio;
	     this.fin = fin;
	 }
	
	 private int calculaMax() {
	     int maxLocal = tabla[inicio];
	     // Se recorre hasta fin inclusive para cubrir todo el tramo asignado
	     for (int i = inicio + 1; i <= fin; i++) {
	         if (tabla[i] > maxLocal) {
	             maxLocal = tabla[i];
	         }
	     }
	     System.out.println("Maximo del rango " + inicio + " - " + fin + ": " + maxLocal);
	     return maxLocal;
	 }
	
	 @Override
	 public void run() {
	     maximoTramo = calculaMax();
	 }
	
	 public int[] getTabla() {
	     return tabla;
	 }
	
	 public void setTabla(int[] tabla) {
	     this.tabla = tabla;
	 }
	
	 public int getInicio() {
	     return inicio;
	 }
	
	 public void setInicio(int inicio) {
	     this.inicio = inicio;
	 }
	
	 public int getFin() {
	     return fin;
	 }
	
	 public void setFin(int fin) {
	     this.fin = fin;
	 }
	
	 public int getMaximoTramo() {
	     return maximoTramo;
	 }
	
	 public void setMaximoTramo(int maximoTramo) {
	     this.maximoTramo = maximoTramo;
	 }
}