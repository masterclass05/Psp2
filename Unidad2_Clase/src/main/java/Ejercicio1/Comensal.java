package Ejercicio1;

public class Comensal implements Runnable{
	
	private String nombre;
	private Bandeja bandeja;
	private int platosConsumidos; // max 4 y para casa
	

	public Comensal(Bandeja bandeja, String nombre) {
		super();
		this.bandeja = bandeja;
		this.platosConsumidos = 0;
		this.nombre = nombre;
	}



	@Override
	public void run() {
		
		while(platosConsumidos < 4) {
			
			bandeja.retirarPlato();
			platosConsumidos++;
		}
		
		System.out.println("El comensal " + nombre + " se retira");
	}
}
