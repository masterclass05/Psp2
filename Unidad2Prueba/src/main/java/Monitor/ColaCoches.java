package Monitor; // Paquete donde se agrupan las clases de este ejercicio

public class ColaCoches { // Recurso compartido que actúa como monitor mediante synchronized
    private final int totalCoches; // Cantidad total de coches asignados al inicio
    private int cochesPendientes; // Cantidad de coches que aún faltan por repartir

    // Constructor que valida y guarda el número inicial de coches
    public ColaCoches(int totalCoches) {
        if (totalCoches < 0) {
            // Evita crear una cola con un número negativo de coches
            throw new IllegalArgumentException("El numero de coches no puede ser negativo");
        }
        this.totalCoches = totalCoches;
        this.cochesPendientes = totalCoches;
    }

    // Método sincronizado: solo un hilo puede ejecutarlo a la vez sobre la misma instancia
    public synchronized int asignarSiguienteCoche() {
        // CUIDADO: Mecanico sale del bucle con -1, pero aquí empieza en 1 y devuelve 1 si no hay más
        int numeroCoche = -1;
        if (cochesPendientes > 0) {
            // Calcula el número correlativo del coche (1, 2, 3...)
            numeroCoche = (totalCoches - cochesPendientes) + 1;
            // Descuenta un coche pendiente para que otro hilo no lo tome
            cochesPendientes--;
        }
        return numeroCoche;
    }
}