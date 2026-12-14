/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploSincronizada2;

/**
 *
 * @author josema
 */
public class CompartirInfo2 {
    public static void main(String[] args) {
        Contar contar = new Contar();
        
        Thread[] hilos = new Thread[1000];
        for (int i = 0; i< 1000; i++) {
            hilos[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    String yo = Thread.currentThread().getName();
                    for(int j= 0; j<1000;j++) {
                        //System.out.println(yo);
                        contar.incrementar();
                    }
                }
            });
            hilos[i].start();
            
        }
        try {
            for(Thread hilo: hilos) {
                hilo.join();
            }
        } catch (InterruptedException e) {
            System.out.println("Error hilos");
        }
        System.out.println("Valor final: " + contar.obtenerCuenta());
    }
}
