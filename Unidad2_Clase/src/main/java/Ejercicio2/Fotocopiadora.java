package Ejercicio2;

import java.util.Iterator;

public class Fotocopiadora {

	private boolean estaOcupado;
	private int contadorFotocopiasRealizadas;
	private int contadorFotocopiasFallidas;
	
	public Fotocopiadora(boolean estaOcupado) {
		super();
		this.estaOcupado=false;
		this.contadorFotocopiasRealizadas=0;
		this.contadorFotocopiasFallidas=0;
		
	}

	public synchronized void fotocopiar(String nombre) {
		int numIntento=1;
		while(estaOcupado == true && numIntento <= 3) {
			
			try {
				System.out.println(nombre+" lo ha intentado: "+numIntento+" veces");
				
				wait(200);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			numIntento++;
		}
		
		if(numIntento > 3) {
			System.out.println(nombre + " se ha rendido ");
			
			contadorFotocopiasFallidas++;
		}
		else {
			estaOcupado=true;
			contadorFotocopiasRealizadas++;
			try {
				wait(150);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			estaOcupado=false;
			System.out.println(nombre + " ha realizado la fotocopia correctamente. ");
			notifyAll();
		}
		
	}

	public int getContadorFotocopiasRealizadas() {
		return contadorFotocopiasRealizadas;
	}

	public void setContadorFotocopiasRealizadas(int contadorFotocopiasRealizadas) {
		this.contadorFotocopiasRealizadas = contadorFotocopiasRealizadas;
	}

	public int getContadorFotocopiasFallidas() {
		return contadorFotocopiasFallidas;
	}

	public void setContadorFotocopiasFallidas(int contadorFotocopiasFallidas) {
		this.contadorFotocopiasFallidas = contadorFotocopiasFallidas;
	}

	
	
}
