package Boletin1_1;

public class HiloProcesos extends Thread {

    @Override
    public void run() {
        while (true) {
            System.out.println("PROCESOS");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}