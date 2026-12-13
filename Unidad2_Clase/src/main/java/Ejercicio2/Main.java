package Ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Thread> listaHilos = new ArrayList<Thread>();
		Fotocopiadora fotocopiadora = new Fotocopiadora(false);
		
		for (int i = 1; i < 7; i++) {
			
			Profesor p = new Profesor("Profe"+i, fotocopiadora);
			Thread th = new Thread(p);
			listaHilos.add(th);
			th.start();
			
			
		}
		
		for (Thread thread : listaHilos) {
			
			try {
				thread.join();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println("Ha fallado "+fotocopiadora.getContadorFotocopiasFallidas()+" veces");
		System.out.println("Ha impreso "+fotocopiadora.getContadorFotocopiasRealizadas()+" veces");
		
		
	}

}
