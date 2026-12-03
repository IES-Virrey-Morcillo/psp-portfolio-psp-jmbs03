/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package supermercado;

import static java.lang.Thread.sleep;

/**
 *
 * @author josema
 */
public class CajaSupermercado implements Runnable{
    
    String nombreCliente;
    
    public CajaSupermercado(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    
    @Override
    public void run() {
        System.out.println("El cliente " + nombreCliente + " está siendo atendido en la caja " + 
                Thread.currentThread().getName());
        try {
            sleep(5000);
        } catch (InterruptedException ex) {
            System.getLogger(CajaSupermercado.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        System.out.println("El cliente " + nombreCliente + " ha terminado su compra " + 
                Thread.currentThread().getName());
    }
}
