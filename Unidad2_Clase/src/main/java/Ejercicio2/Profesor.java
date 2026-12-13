package Ejercicio2;

public class Profesor implements Runnable {

	private String nombre;
	private Fotocopiadora fotocopiadora;
	
	public Profesor(String nombre,Fotocopiadora fotocopiadora) {
		super();
		this.nombre = nombre;
		this.fotocopiadora=fotocopiadora;
	}

	public String getNombre() {
		return nombre;
	}




	public void setNombre(String nombre) {
		this.nombre = nombre;
	}




	@Override
	public void run() {
		// TODO Auto-generated method stub
		fotocopiadora.fotocopiar(this.nombre);
		
	}

}
