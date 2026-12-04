/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermercado;

/**
 *
 * @author josema
 */
public class Atender2ClientesConProductos {
    
    public static void main(String[] args) {
        int[] productos1 = {2,2,1,5,2,3};
        int[] productos2 = {1,3,5,1,1};
        
        CajaSupermercadoProductos cliente1 = new CajaSupermercadoProductos("Daniel",productos1);
        CajaSupermercadoProductos cliente2 = new CajaSupermercadoProductos("Ricardo",productos2);
        
        Thread hilo1 = new Thread(cliente1, "Caja 1");
        Thread hilo2 = new Thread(cliente2, "Caja 2");
        
        hilo1.start();
        
        try {
            hilo1.join();
        } catch (InterruptedException ex) {
            System.getLogger(Atender2ClientesConProductos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        hilo2.start();
        
        try {
            hilo2.join();
        } catch (InterruptedException ex) {
            System.getLogger(Atender2ClientesConProductos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        System.out.println("Todos los clientes han finalizado tras " + CajaSupermercadoProductos.getTiempoGlobalTotal());
        
    }
}
