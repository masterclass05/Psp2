package SalaProfesores;

import java.util.concurrent.Semaphore;

public class Fotocopiadora { // Recurso compartido gestionado exclusivamente con semáforos

    // Semáforo binario (1 permiso): controla si la fotocopiadora está libre u ocupada
    private final Semaphore permiso = new Semaphore(1);
    // Semáforo binario (1 permiso): protege el acceso exclusivo a los contadores
    private final Semaphore mutexContadores = new Semaphore(1);

    private final long tiempoCopiaMs = 150; // Duración de cada copia en milisegundos
    private final long tiempoVueltaMs = 200; // Tiempo que da una vuelta si la ve ocupada
    private final int maxIntentos = 3; // Número máximo de intentos por profesor

    // Contadores compartidos
    private int fotocopiasHechas = 0;
    private int seRinden = 0;

    // Suma 1 a fotocopiasHechas usando el semáforo de contadores
    private void registrarFotocopia() throws InterruptedException {
        mutexContadores.acquire();
        try {
            fotocopiasHechas++;
        } finally {
            mutexContadores.release();
        }
    }

    // Suma 1 a seRinden usando el semáforo de contadores
    private void registrarRendicion() throws InterruptedException {
        mutexContadores.acquire();
        try {
            seRinden++;
        } finally {
            mutexContadores.release();
        }
    }

    // Lee cuántas fotocopias se han hecho
    public int getFotocopiasHechas() throws InterruptedException {
        mutexContadores.acquire();
        try {
            return fotocopiasHechas;
        } finally {
            mutexContadores.release();
        }
    }

    // Lee cuántos profesores se han rendido
    public int getSeRinden() throws InterruptedException {
        mutexContadores.acquire();
        try {
            return seRinden;
        } finally {
            mutexContadores.release();
        }
    }

    // Intenta fotocopiar hasta 3 veces sin hacer cola si está ocupada
    public void fotocopiar(String quien) {
        boolean haFotocopiado = false;

        try {
            for (int intento = 1; intento <= maxIntentos; intento++) {
                // Comprueba al instante si hay permiso libre sin quedarse esperando en cola
                if (permiso.tryAcquire()) {
                    try {
                        System.out.println(quien + " (intento " + intento + "): fotocopia.");
                        Thread.sleep(tiempoCopiaMs);
                        registrarFotocopia();
                        haFotocopiado = true;
                    } finally {
                        // Devuelve siempre el permiso de la fotocopiadora
                        permiso.release();
                    }
                    break;
                } else {
                    System.out.println(quien + " (intento " + intento + "): la ve ocupada.");
                    if (intento < maxIntentos) {
                        Thread.sleep(tiempoVueltaMs);
                    }
                }
            }

            if (!haFotocopiado) {
                registrarRendicion();
                System.out.println(quien + " se rinde.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(quien + " fue interrumpido.");
        }
    }
}