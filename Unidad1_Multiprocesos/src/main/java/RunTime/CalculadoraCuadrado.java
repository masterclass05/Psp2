package RunTime;

public class CalculadoraCuadrado {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Falta el número");
            System.exit(1);
        }

        int numero = Integer.parseInt(args[0]);
        System.out.println(numero * numero);
    }
}