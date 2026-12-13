package CadenaMontaje;

public class Pintor implements Runnable {

    private final Mesa mesa;
    private final int totalSillas = 100;
    private final long tiempoPinturaMs = 20;
    private int sillasPintadas = 0;

    public Pintor(Mesa mesa) {
        this.mesa = mesa;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalSillas; i++) {
                String silla = mesa.cogerSilla();
                System.out.println("Pintor pinta " + silla);
                Thread.sleep(tiempoPinturaMs);
                sillasPintadas++;
            }
            System.out.println("Pintor termina. Total de sillas pintadas: " + sillasPintadas);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}