/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermercado;

/**
 *
 * @author josema
 */
public class Atender3ClientesJuntos {
    
    public static void main(String[] args) {
        CajaSupermercado cliente1 = new CajaSupermercado("Daniel");
        CajaSupermercado cliente2 = new CajaSupermercado("Ricardo");
        CajaSupermercado cliente3 = new CajaSupermercado("Pedro");
        
        Thread hilo1 = new Thread(cliente1, "Caja 1");
        Thread hilo2 = new Thread(cliente2, "Caja 2");
        Thread hilo3 = new Thread(cliente3, "Caja 3");
               
        hilo1.start();    
        hilo2.start();   
        hilo3.start();
        
        try {
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException ex) {
            System.getLogger(Atender3ClientesJuntos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
