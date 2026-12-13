package Ejercicio5;

import java.time.LocalDateTime;

public class Reserva implements Runnable {
	private String id;
	private Curso curso;
	private LocalDateTime horaReserva;

	public Reserva(String id, Curso curso) {
		super();
		this.id = id;
		this.curso = curso;
	}

	public String getId() {
		return id;
	}



	public void setId(String id) {
		this.id = id;
	}



	public Curso getCurso() {
		return curso;
	}



	public void setCurso(Curso curso) {
		this.curso = curso;
	}



	public LocalDateTime getHoraReserva() {
		return horaReserva;
	}



	public void setHoraReserva(LocalDateTime horaReserva) {
		this.horaReserva = horaReserva;
	}



	@Override
	public void run() {
		//curso.realizarReserva(this);
		curso.reservaCursoAFuturo(this);
		
		
	}
}



