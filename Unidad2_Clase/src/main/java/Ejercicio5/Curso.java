package Ejercicio5;

import java.time.LocalDateTime;
import java.util.concurrent.Semaphore;

public class Curso {
	private String nombreCurso;
	private int numeroPlaza;
	private LocalDateTime horaCurso;
	private Semaphore semaforoCurso;
	
	public Curso(String nombreCurso, int numeroPlaza, LocalDateTime horaCurso) {
		super();
		this.nombreCurso = nombreCurso;
		this.numeroPlaza = numeroPlaza;
		this.horaCurso = horaCurso;
		this.semaforoCurso = new Semaphore(this.numeroPlaza);
	}
	
	
	
	public String getNombreCurso() {
		return nombreCurso;
	}
	public void setNombreCurso(String nombreCurso) {
		this.nombreCurso = nombreCurso;
	}
	public int getNumeroPlaza() {
		return numeroPlaza;
	}
	public void setNumeroPlaza(int numeroPlaza) {
		this.numeroPlaza = numeroPlaza;
	}
	public LocalDateTime getHoraCurso() {
		return horaCurso;
	}
	public void setHoraCurso(LocalDateTime horaCurso) {
		this.horaCurso = horaCurso;
	}
	
	
	public void reservaCursoAFuturo(Reserva r) {
		LocalDateTime l = LocalDateTime.now();
		if(l.isBefore(this.horaCurso)) {
			try {
				semaforoCurso.acquire();
				r.setHoraReserva(l); 
				System.out.println(" El cliente " + r.getId() + " tiene reserva para el curso: " + this.getNombreCurso());
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		else {
			System.out.println("No se puede reservar un curso pasado");
		}
	}

		
	public void realizarReserva(Reserva r) {
		try {
			semaforoCurso.acquire();
			r.setHoraReserva(LocalDateTime.now()); 
			System.out.println(" El cliente " + r.getId() + " tiene reserva para el curso: " + this.getNombreCurso());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	public void Liberador() {
		semaforoCurso.release(this.numeroPlaza);
	
		
	}
	
}
