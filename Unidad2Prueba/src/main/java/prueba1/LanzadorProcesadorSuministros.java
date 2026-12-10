package prueba1;

public class LanzadorProcesadorSuministros {
	public static void main(String[] args) {

		ProcesadorSuministrosPorPunto p = new ProcesadorSuministrosPorPunto();

		System.out.println(" --- Resumen de facturacion");
		p.leeFichero();
}

}