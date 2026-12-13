package Ejercicio3;

import java.util.concurrent.Semaphore;

public class PeticionWeb implements Runnable{
	
	private int numMaxPeticiones;
	private Semaphore semaforo;
	
	
	
	public PeticionWeb() {
		super();
		this.numMaxPeticiones = 12;
		this.semaforo = new Semaphore(numMaxPeticiones);
	}
	@Override
	public void run() {
		// TODO Auto-generated method stub
		realizaQuest();
		
		
		
	}
	public void realizaQuest() {
		
		try {
			semaforo.acquire();
			System.out.println("Empieza la peticion ");
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			Thread.currentThread().sleep(2000);
			System.out.println("Termina peticion ");
			semaforo.release();
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

}
