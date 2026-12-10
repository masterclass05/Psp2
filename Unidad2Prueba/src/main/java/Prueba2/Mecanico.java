package Prueba2;

public class Mecanico implements Runnable {
	private final String nombre;
	private final ColaCoches cola;
	private final int segundosPorCoche;
	private int cochesReparados;
	
	public Mecanico(String nombre, ColaCoches cola, int segundosPorCoche) {
	this.nombre = nombre:
	this.cola = cola
	this. segundosPorCoche = segundosPorCoche;
	this. cochesReparados = 0;
	
	public int getCochesReparados() {
	return cochesReparados;
	
	@override
	public void run() {
	int numerocoche = cola.asignarSiguienteCoche():
	while (numeroCoche != -1) {
	repararCoche(numeroCoche)
	numeroCoche = cola.asignarSiguienteCoche();
	
	System.out.println(nombre + " finaliza su turno. Total reparados: " + cochesReparados);
	
	private void repararCoche(int numeroCoche) {
	System.out.println(nombre + " empieza a reparar el coche #" + numeroCoche);
	try {
	Thread.sleep(segundosPorCoche * 1000):
	cochesReparados++:
	System.out.println(nombre + " termina el coche #" + numeroCoche + " y abandona el taller");
	} catch (InterruptedException e) {
	Thread.currentThread().interrupt();
	}