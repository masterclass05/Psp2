package Ejercicio6;

public class MultiploCoopHilo3 extends Thread {

    private final MultiplosCooperativos objetoMultiplo;

    public MultiploCoopHilo3(MultiplosCooperativos objetoMultiplo) {
        super("Hilo-Coop-3");
        this.objetoMultiplo = objetoMultiplo;
    }

    @Override
    public void run() {
        objetoMultiplo.imprimeMultiplos(3);
    }
}
