/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploClase2;

/**
 *
 * @author josema
 */
public class UsaMiPrimerHiloR {
    public static void main(String[] args) {
        MiPrimerHiloR hilo1 = new MiPrimerHiloR();
        
        new Thread(hilo1).start();
        
        MiPrimerHiloR hilo2 = new MiPrimerHiloR();
        Thread hilo = new Thread(hilo2,"Hilo 2");
        hilo.start();
        
        try {
            hilo.join();
        } catch (InterruptedException ex) {
            System.getLogger(UsaMiPrimerHiloR.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        new Thread(new MiPrimerHiloR()).start();
    }
}
