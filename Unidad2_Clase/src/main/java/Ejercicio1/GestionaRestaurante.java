package Ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class GestionaRestaurante {
	
	public static void main(String[] args) {
		
		long inicio = System.currentTimeMillis();
		
		Bandeja bandeja = new Bandeja();
		
		Cocinero cocinero = new Cocinero(bandeja);
		
		Comensal comensal1 = new Comensal(bandeja, "Ismael + Sergio Love");
		Comensal comensal2 = new Comensal(bandeja, "Jesus + Adrian Love");
		Comensal comensal3 = new Comensal(bandeja, "Puerto + Alex Love");
		
		Thread th1 = new Thread(comensal1);
		Thread th2 = new Thread(comensal2);
		Thread th3 = new Thread(comensal3);
		Thread th4 = new Thread(cocinero);
		
		th4.start();
		th1.start();
		th2.start();
		th3.start();
		
		try {
			th4.join();
			th1.join();
			th2.join();
			th3.join();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		long fin = System.currentTimeMillis();
		
		System.out.println("Esto ha tardado: " + (fin - inicio));
	}
}
