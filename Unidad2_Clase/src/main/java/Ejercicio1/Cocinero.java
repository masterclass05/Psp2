package Ejercicio1;

public class Cocinero implements Runnable {
	
	private Bandeja bandeja;
	private int platosCocinados; //max 12 y para casa
	
	public Cocinero(Bandeja bandeja) {
		super();
		this.bandeja = bandeja;
		this.platosCocinados = 0;
	}



	@Override
	public void run() {
		
		while(platosCocinados < 12) {
		
			bandeja.ponerPlato();
			platosCocinados++;
		}
		
		System.out.println("La jornada del cocinero ha terminado");
	}
}

