package Filosofo0;

import java.util.concurrent.Semaphore;

//SECCIÓN CRÍTICA: cada tenedor solo puede usarlo un filósofo a la vez
public class Tenedor {
 private final int id;
 private final Semaphore permiso = new Semaphore(1, true);

 public Tenedor(int id) {
     this.id = id;
 }

 public int getId() {
     return id;
 }

 public void coger(String filosofo) throws InterruptedException {
     permiso.acquire();
     System.out.println(filosofo + " coge el tenedor " + id);
 }

 public void soltar(String filosofo) {
     System.out.println(filosofo + " suelta el tenedor " + id);
     permiso.release();
 }
}