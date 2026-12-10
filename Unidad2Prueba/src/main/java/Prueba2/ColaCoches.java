package Prueba2;

public class ColaCoches {
		private final int totalCoches;
		private int cochesPendientes;

		public ColaCoches(int totalCoches) {
		if (totalCoches < 0) {
		throw new IllegalArgumentException("EL numero de coches no puede ser");
		}
		this. totalCoches = totalCoches;
		this. cochesPendientes = totalCoches;
		}

		public synchronized int asignarSiguienteCoche() {
		int numeroCoche = 1;
		if (cochesPendientes > 0) {
		numeroCoche = (totalCoches - cochesPendientes) + 1;
		cochesPendientes --;

		}
		return numeroCoche;
		}
}
