package Monitor;

public class Mecanico implements Runnable { // Define una tarea ejecutable por un Thread
    private final String nombre; // Nombre descriptivo del mecánico
    private final ColaCoches cola; // Cola compartida de donde obtiene los coches
    private final int segundosPorCoche; // Tiempo de reparación por coche en segundos
    private int cochesReparados; // Contador de coches reparados por este mecánico

    // Constructor que inicializa los datos del mecánico
    public Mecanico(String nombre, ColaCoches cola, int segundosPorCoche) {
        this.nombre = nombre;
        this.cola = cola;
        this.segundosPorCoche = segundosPorCoche;
        this.cochesReparados = 0;
    }

    // Devuelve cuántos coches ha terminado de reparar este mecánico
    public int getCochesReparados() {
        return cochesReparados;
    }

    @Override
    public void run() {
        // Pide el primer coche de forma segura al monitor ColaCoches
        int numeroCoche = cola.asignarSiguienteCoche();

        // Repite mientras haya coches disponibles (cuando no hay más, devuelve -1)
        while (numeroCoche != -1) {
            repararCoche(numeroCoche);
            // Solicita el siguiente coche al terminar el actual
            numeroCoche = cola.asignarSiguienteCoche();
        }

        // Muestra el resumen final cuando el mecánico ya no tiene más coches
        System.out.println(nombre + " finaliza su turno. Total reparados: " + cochesReparados);
    }

    // Simula el tiempo de reparación de un coche concreto
    private void repararCoche(int numeroCoche) {
        System.out.println(nombre + " empieza a reparar el coche #" + numeroCoche);
        try {
            // Pausa el hilo los segundos indicados convertidos a milisegundos
            Thread.sleep(segundosPorCoche * 1000L);
            // Suma uno al contador tras completar la espera
            cochesReparados++;
            System.out.println(nombre + " termina el coche #" + numeroCoche + " y abandona el taller");
        } catch (InterruptedException e) {
            // Restaura el estado de interrupción si el hilo es interrumpido mientras duerme
            Thread.currentThread().interrupt();
        }
    }
}