package prueba1;

import java.util.ArrayList;
import java.util.List;

public class ProcesadorSuministrosPorPunto {
	

	public static double precioEnergia = 0.30;

	public static void main(String[] args) {
	String nombre = args [0];
	List<String> listaKwh = new ArrayList<String>();

	for (int i=1; i < args.length; i++) {
	listaKwh.add(args[i]);

	ProcesadorSuministrosPorPunto p = new ProcesadorSuministrosPorPunto();
	p.importeTotal(nombre, listaKwh);
	
	}

	public void importeTotal(String nombre, List<String> energia) {
	int total = 0;
	int totalFinal = 0;
	List<Integer> lista = new ArrayList<Integer>();
	for (String s : energia) {
	Integer nuevo = Integer.parseInt(s);
	lista.add(nuevo);
	total += nuevo;

	Double totalPrecio = total*precioEnergia;
	System.out.println(nombre+";"+total+";"+totalPrecio);
}
}
	}
	