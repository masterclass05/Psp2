package Ejercicio5;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class GestionaGimnasio {
	public static void main(String[] args) {
		GestionaGimnasio gestiona = new GestionaGimnasio();
		LocalDateTime fechaCrossfit = gestiona.getFecha("2027-12-02 20:30");
		LocalDateTime fechaTonificacion = gestiona.getFecha("2027-12-02 18:30");
		Curso crossfit = new Curso("crossfit", 12, fechaCrossfit);
		Curso tonificacion = new Curso("tonificacion", 20, fechaTonificacion);
		List<Thread> lista30 = new ArrayList<Thread>();
		
		for (int i = 0; i < 30; i++) {
			Reserva reserva = new Reserva("Cliente" + i, crossfit);
			Reserva reserva2 = new Reserva("Cliente" + i, tonificacion);
			lista30.add(new Thread(reserva));
			lista30.add(new Thread(reserva2));
		}
		for (Thread thread : lista30) {
			thread.start();
			
		}
		Liberador liberadorCrossfit = new Liberador(crossfit);
		Liberador liberadorTonificacion = new Liberador(tonificacion);
		Thread th1= new Thread(liberadorCrossfit);
		Thread th2= new Thread(liberadorTonificacion);
		th1.start();
		th2.start();
		
		
	}
	
	private LocalDateTime getFecha(String cadenaFecha){
		DateTimeFormatter formato = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
		LocalDateTime fechaHora = LocalDateTime.parse(cadenaFecha, formato);
		return fechaHora;
		}    
	
}



