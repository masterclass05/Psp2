package CadenaMontaje;

public class Cortador implements Runnable {

    private final Mesa mesa;
    private final int totalSillas = 100;
    private final long tiempoCorteMs = 10;

    public Cortador(Mesa mesa) {
        this.mesa = mesa;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= totalSillas; i++) {
                String silla = "silla-" + i;
                mesa.reservarHueco(silla);
                System.out.println("Cortador corta " + silla);
                Thread.sleep(tiempoCorteMs);
                mesa.dejarSilla(silla);
            }
            System.out.println("Cortador termina las " + totalSillas + " sillas");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}