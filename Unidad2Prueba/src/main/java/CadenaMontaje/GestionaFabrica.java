package CadenaMontaje;

public class GestionaFabrica {

    public static void main(String[] args) {
        Mesa mesa = new Mesa();

        Thread hiloCortador = new Thread(new Cortador(mesa), "Cortador");
        Thread hiloPintor = new Thread(new Pintor(mesa), "Pintor");

        hiloCortador.start();
        hiloPintor.start();

        try {
            hiloCortador.join();
            hiloPintor.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Cadena de montaje parada");
    }
}