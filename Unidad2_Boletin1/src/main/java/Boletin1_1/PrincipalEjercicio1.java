package Boletin1_1;

public class PrincipalEjercicio1 {

    public static void main(String[] args) {
        HiloServicios hiloServicios = new HiloServicios();
        HiloProcesos hiloProcesos = new HiloProcesos();

        hiloServicios.start();
        hiloProcesos.start();
    }
}