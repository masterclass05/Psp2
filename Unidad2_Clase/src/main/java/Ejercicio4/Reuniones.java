package Ejercicio4;

public class Reuniones {
	// Esto es el monitor, Jesus es la puta cabra
	//
	private String sala;
	private int tiempoReunion;
	private boolean estaOcupada;

	public Reuniones(String sala, int tiempoReunion, boolean estaOcupada) {
		super();
		this.sala = sala;
		this.tiempoReunion = tiempoReunion;
		this.estaOcupada = estaOcupada;
	}

	// el sincrosais hace que dos hilos no puedan ocupar esto a la vez, en este caso
	// 2 empleados

	public synchronized void ocuparReunion(String nombre) {
		boolean haceVideollamada = false;
		while (estaOcupada && haceVideollamada == false) {
			try {
				wait(1000); // sleep pararia la ejecucion del hilo por eso se usa wait, al no dar tiempo no entraria el hilo de vuelta y entonces no haria ningun syso 
				if (estaOcupada) {
					haceVideollamada = true;
				}

			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		if (haceVideollamada == true) {
			System.out.println(nombre + " hace videollamada");
		} 
		
		else {
			estaOcupada = true;
			System.out.println("Empieza la reunion de: " + nombre);
			try {
				wait(tiempoReunion); // sleep pararia la ejecucion del hilo por eso se usa wait, al no dar tiempo no entraria el hilo de vuelta y entonces no haria ningun syso 
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			System.out.println("Ha acabado la reunion de: " + nombre);
			estaOcupada = false;
			notifyAll();
		}
	}

}
