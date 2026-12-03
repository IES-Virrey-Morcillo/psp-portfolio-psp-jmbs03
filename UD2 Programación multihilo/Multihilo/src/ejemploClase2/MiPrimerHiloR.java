/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploClase2;

/**
 *
 * @author josema
 */
public class MiPrimerHiloR implements Runnable {

    @Override
    public void run() {
        Thread hiloActual = Thread.currentThread();
        
        System.out.println("Nombre del hilo: " + hiloActual.getName() + " " + hiloActual.getPriority() + " " + hiloActual.getState());
        
    }
    
}
