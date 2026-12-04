/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploClase1;

/**
 *
 * @author josema
 */
public class PrimerHilo extends Thread {

    private String nombre;
    private int x;

    public PrimerHilo(String nombre, int x) {
        this.nombre = nombre;
        this.x = x;
    }

    @Override
    public void run() {
        System.out.println("Prioridad hilo " + this.getName() + " " + this.nombre + " prioridad " + this.getPriority());
        for (int i = 0; i < x; i++) {
            System.out.println("En el hilo " + nombre + " - Contador: " + i);
//            try {
//                Thread.sleep(250);
//            } catch (InterruptedException e) {
//                System.out.println("Hilo interrumpido " + e.getMessage());
//            }
            if (i > 10) {
                this.interrupt();
            }
        }
        System.out.println("Dentro del hilo: " + Thread.activeCount());
        System.out.println("Hilo " + nombre + " finaliza.");

    }

    public static void main(String[] args) {
        PrimerHilo p0 = new PrimerHilo("Antonio", 7);
        PrimerHilo p1 = new PrimerHilo("Denis", 7);
        PrimerHilo p2 = new PrimerHilo("Manuel", 13);
        PrimerHilo p3 = new PrimerHilo("Alejandro", 7);
        try {

            p2.start();
            System.out.println("P2: " + p2.isAlive());
            System.out.println("Hilos activos: " + Thread.activeCount());
            p2.join();

            p1.setPriority(MAX_PRIORITY);
            p0.setPriority(MIN_PRIORITY);
            p3.setPriority(MIN_PRIORITY);
            System.out.println("P3: " + p3.isAlive());
            p3.start();
            p0.start();
            p1.start();
            System.out.println("Hilos activos: " + Thread.activeCount());
            p3.join();
            System.out.println("P1: " + p1.isAlive());
            p0.join();
            p1.join();
            System.out.println("Todos los trabajos han finalizado. Finalizo yo.");
        } catch (InterruptedException ex) {
            System.out.println("Proceso interrumpido");
        }
    }

}
