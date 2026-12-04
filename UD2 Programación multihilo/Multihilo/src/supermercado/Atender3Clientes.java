/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermercado;

/**
 *
 * @author josema
 */
public class Atender3Clientes {
    
    public static void main(String[] args) {
        CajaSupermercado cliente1 = new CajaSupermercado("Daniel");
        CajaSupermercado cliente2 = new CajaSupermercado("Ricardo");
        CajaSupermercado cliente3 = new CajaSupermercado("Pedro");
        
        Thread hilo1 = new Thread(cliente1, "Caja 1");
        Thread hilo2 = new Thread(cliente2, "Caja 2");
        Thread hilo3 = new Thread(cliente3, "Caja 3");
        
//        Es similar, pero sin lanzar hilos de ejecución diferentes del hilo principal.
//        cliente1.run();
//        cliente2.run();
//        cliente3.run();
        
        hilo1.start();
        
        try {
            hilo1.join();
        } catch (InterruptedException ex) {
            System.getLogger(Atender3Clientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        hilo2.start();
        
        try {
            hilo2.join();
        } catch (InterruptedException ex) {
            System.getLogger(Atender3Clientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        hilo3.start();
        
        try {
            hilo3.join();
        } catch (InterruptedException ex) {
            System.getLogger(Atender3Clientes.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
