package SalaReuniones;

public class Empleados implements Runnable { // Representa a un empleado como tarea ejecutable por un hilo

    private final String nombre; // Nombre del empleado
    private final Reuniones reuniones; // Objeto compartido que controla la sala

    // Constructor que recibe el nombre del empleado y el gestor de reuniones
    public Empleados(String nombre, Reuniones reuniones) {
        this.nombre = nombre;
        this.reuniones = reuniones;
    }

    @Override
    public void run() {
        // Llama al método que intenta reservar la sala o pasa a videollamada
        reuniones.realizarReunion(nombre);
    }
}