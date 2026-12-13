package Ejercicio4;

public class Empleados implements Runnable {
	private String nombre;
	private Reuniones reunion;
	private boolean haceVideollamada;
	

	public Empleados(String nombre, Reuniones reunion, boolean haceVideollamada) {
		super();
		this.nombre = nombre;
		this.reunion = reunion;
		this.haceVideollamada = haceVideollamada;
	}

	public void setVideollamadaTrue(){
		this.haceVideollamada = true;
	}


	public boolean isHaceVideollamada() {
		return haceVideollamada;
	}


	@Override
	public void run() {
		reunion.ocuparReunion(this.nombre);
		

		
	}

	
}
