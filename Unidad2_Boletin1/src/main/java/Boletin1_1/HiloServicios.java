package Boletin1_1;

public class HiloServicios extends Thread {

    @Override
    public void run() {
        while (true) {
            System.out.println("SERVICIOS");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}