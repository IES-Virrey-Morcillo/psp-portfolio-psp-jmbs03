/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploSincronizada1;

/**
 *
 * @author josema
 */
public class Contador {
    
    private int c = 0;
    
    public Contador(int c) {
        this.c = c;
    }

    public synchronized void incrementa() {
//        System.out.println("Modifico objeto " + this.toString());
        c = c + 1;
    }
    public synchronized void decrementa() {
        
        synchronized (this) {
           c = c - 1; 
        }
    }
    
    public int getValor() {
        return c;
    }
    
}
