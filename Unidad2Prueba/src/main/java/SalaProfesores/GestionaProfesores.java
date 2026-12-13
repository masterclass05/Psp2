package SalaProfesores;

import java.util.ArrayList;
import java.util.List;

public class GestionaProfesores {

    public static void main(String[] args) {
        Fotocopiadora fotocopiadora = new Fotocopiadora();

        String[] nombresProfesores = {"Prof1", "Prof2", "Prof3", "Prof4", "Prof5", "Prof6"};
        List<Thread> hilosProfesores = new ArrayList<>();

        for (String nombre : nombresProfesores) {
            Thread hilo = new Thread(new Profesor(nombre, fotocopiadora), nombre);
            hilosProfesores.add(hilo);
            hilo.start();
        }

        for (Thread hilo : hilosProfesores) {
            try {
                hilo.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        try {
            System.out.println("--- Resumen final ---");
            System.out.println("Fotocopias hechas: " + fotocopiadora.getFotocopiasHechas());
            System.out.println("Profesores que se rinden: " + fotocopiadora.getSeRinden());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}