/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productoresConsumidores;

/**
 *
 * @author josema
 */
public class Buffer {
    private int capacidad = 10;
    private int contador = 0;
    
    public synchronized void producir() throws InterruptedException {
        while(capacidad==contador) {
            System.out.println("Buffer lleno, espero.");
            wait();
        }
        contador++;
        System.out.println("Elemento producido. Total en lista: " + contador);
        notifyAll();
    }
    
    public synchronized void consumir() throws InterruptedException {
        while(contador==0) {
            System.out.println("Buffer vacío, espero.");
            wait();
        }
        contador--;
        Thread yo = Thread.currentThread();
        System.out.println("Elemento consumido por " + yo.getName() + ". Total en lista: " + contador);
        notifyAll();
    }
}
