package Ejercicio2;

import java.util.Random;

//Calcula la calificación máxima de forma secuencial en un solo hilo
public class CalculaMaximoSecuencia {

 public static void main(String[] args) {
     long tComienzo = System.currentTimeMillis();

     CalculaMaximoSecuencia calcula = new CalculaMaximoSecuencia();
     // Cambia este valor a 10000 para la prueba con 10.000 elementos
     int tamTabla = 10000000;

     int[] tabla = calcula.construyeTablaNotas(tamTabla);
     int maximo = calcula.calculaMax(tabla);

     long tFin = System.currentTimeMillis();
     long tiempoTotal = tFin - tComienzo;

     System.out.println("Calificación máxima: " + maximo);
     System.out.println("El proceso total ha tardado= " + tiempoTotal + "mseg");
 }

 int calculaMax(int[] tabla) {
     int maxTotal = tabla[0];
     for (int i = 0; i < tabla.length; i++) {
         if (tabla[i] > maxTotal) {
             maxTotal = tabla[i];
         }
     }
     return maxTotal;
 }

 int[] construyeTablaNotas(int tamanyo) {
     int[] tabla = new int[tamanyo];
     Random r = new Random();
     for (int i = 0; i < tabla.length; i++) {
         try {
             int aleatorio = r.nextInt(500) + 1;
             tabla[i] = aleatorio;
         } catch (Exception e) {
             e.printStackTrace();
         }
     }
     return tabla;
 }
}