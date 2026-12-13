package Ejercicio5;

public class Liberador implements Runnable {
	private Curso curso;
	

	public Liberador(Curso curso) {
		super();
		this.curso = curso;
	}


	@Override
	public void run() {
		try {
			Thread.currentThread().sleep(30000); 
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		curso.Liberador();
		System.out.println("Se ha liberado el curso " + curso.getNombreCurso());
	}
	

}
