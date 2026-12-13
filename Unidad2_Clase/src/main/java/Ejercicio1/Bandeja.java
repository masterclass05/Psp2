package Ejercicio1;

public class Bandeja {

	private int capacidadMaxima;
	private int platosEnBandeja;
	
	
	public Bandeja() {
		super();
		this.capacidadMaxima = 3;
		this.platosEnBandeja = 0;
	}

	public synchronized void ponerPlato() {
		
		while (platosEnBandeja == capacidadMaxima) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		System.out.println("Empieza ha cocinar un plato");
		
		try {
			Thread.currentThread().sleep(5000);
			platosEnBandeja++;
			notifyAll();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Termina de cocinar un plato");
	}
	
	public synchronized void retirarPlato() {
		
		while (platosEnBandeja == 0) {
			try {
				wait();
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		System.out.println("Empieza ha comer/retirar un plato");
		
		try {
			platosEnBandeja--;
			Thread.currentThread().sleep(3000);
			notifyAll();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		System.out.println("Termina de comer/retirar un plato");
		
	}
}
