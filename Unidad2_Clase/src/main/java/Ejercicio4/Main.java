package Ejercicio4;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {
		Reuniones reunion = new Reuniones("sala1", 700, false);
		List<Thread> lista = new ArrayList<Thread>();
		Empleados e = new Empleados("Ana", reunion, false);
		lista.add(new Thread(e));
		e = new Empleados("Luis", reunion, false);
		lista.add(new Thread(e));
		e = new Empleados("Marta", reunion, false);
		lista.add(new Thread(e));
		e = new Empleados("Pepe", reunion, false);
		lista.add(new Thread(e));
		e = new Empleados("Sara", reunion, false);
		lista.add(new Thread(e));
		
		for (Thread thread : lista) {
			thread.start();
		}
		
	}

}
