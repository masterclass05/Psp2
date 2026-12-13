package Monitor;

public class GestionaTaller { // Clase principal que arranca y coordina la simulación
    private static final int TOTAL_COCHES = 20; // Número total de coches a reparar
    private static final int TIEMPO_MECANICO_RAPIDO_SEGUNDOS = 5; // Segundos por coche del mecánico rápido
    private static final int TIEMPO_MECANICO_LENTO_SEGUNDOS = 8; // Segundos por coche del mecánico lento

    public static void main(String[] args) {
        // Crea la cola compartida con los 20 coches iniciales
        ColaCoches cola = new ColaCoches(TOTAL_COCHES);

        // Crea las dos instancias de Mecanico con distintos tiempos de trabajo
        Mecanico mecanicoRapido = new Mecanico("Mecánico Rápido", cola, TIEMPO_MECANICO_RAPIDO_SEGUNDOS);
        Mecanico mecanicoLento = new Mecanico("Mecánico Lento", cola, TIEMPO_MECANICO_LENTO_SEGUNDOS);

        // Envuelve cada Runnable en un Thread con nombre propio
        Thread hiloMecanicoRapido = new Thread(mecanicoRapido, "Hilo-Mecanico-Rapido");
        Thread hiloMecanicoLento = new Thread(mecanicoLento, "Hilo-Mecanico-Lento");

        // Marca el inicio del cronómetro en milisegundos
        long inicio = System.currentTimeMillis();

        // Arranca ambos hilos para que trabajen en paralelo
        hiloMecanicoRapido.start();
        hiloMecanicoLento.start();

        try {
            // Espera a que ambos mecánicos terminen de procesar todos los coches
            hiloMecanicoRapido.join();
            hiloMecanicoLento.join();
        } catch (InterruptedException e) {
            // Restaura la interrupción si el hilo principal es interrumpido
            Thread.currentThread().interrupt();
        }

        // Calcula el tiempo total invertido en segundos
        long tiempoTotalSegundos = (System.currentTimeMillis() - inicio) / 1000;

        // Muestra el resumen final de resultados
        System.out.println(" --- Resumen Apartado B --- ");
        System.out.println("Reparados por Mecánico Rápido (5s): " + mecanicoRapido.getCochesReparados());
        System.out.println("Reparados por Mecánico Lento (8s): " + mecanicoLento.getCochesReparados());
        System.out.println("Tiempo total del taller: " + tiempoTotalSegundos + " segundos");
    }
}