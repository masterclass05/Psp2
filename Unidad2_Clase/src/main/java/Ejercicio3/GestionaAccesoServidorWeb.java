package Ejercicio3;

public class GestionaAccesoServidorWeb {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		PeticionWeb pet1 = new PeticionWeb();
		
		for (int i = 0; i < 20; i++) {
			Thread h1 = new Thread(pet1);
			h1.start();
		}

	}

}
