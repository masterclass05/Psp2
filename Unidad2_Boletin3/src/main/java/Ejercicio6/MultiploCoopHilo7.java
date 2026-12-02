package Ejercicio6;

public class MultiploCoopHilo7 extends Thread {

    private final MultiplosCooperativos objetoMultiplo;

    public MultiploCoopHilo7(MultiplosCooperativos objetoMultiplo) {
        super("Hilo-Coop-7");
        this.objetoMultiplo = objetoMultiplo;
    }

    @Override
    public void run() {
        objetoMultiplo.imprimeMultiplos(7);
    }
}