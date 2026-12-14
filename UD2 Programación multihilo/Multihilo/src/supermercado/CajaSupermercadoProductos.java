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
public class CajaSupermercadoProductos implements Runnable {

    private String nombreCliente;
    private int[] tiemposProductos;
    private static int tiempoGlobalTotal = 0;

    public CajaSupermercadoProductos(String nombreCliente, int[] productos) {
        this.nombreCliente = nombreCliente;
        this.tiemposProductos = productos;
    }

    @Override
    public void run() {
        synchronized (CajaSupermercado.class) {
            System.out.println("El cliente " + nombreCliente + " está siendo atendido en la caja "
                    + Thread.currentThread().getName() + ". Tiempo global inicial: " + tiempoGlobalTotal);

            for (int i = 0; i < tiemposProductos.length; i++) {
                int tiempoProducto = tiemposProductos[i] * 1000;
                try {
                    sleep(tiempoProducto);
                } catch (InterruptedException ex) {
                    System.getLogger(CajaSupermercadoProductos.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
                tiempoGlobalTotal += tiemposProductos[i];
            System.out.println("Vendido producto " + (i+1) + " del cliente " + nombreCliente + " en la caja "
                    + Thread.currentThread().getName() + ". Tiempo global transcurrido: " + tiempoGlobalTotal);

            }

            System.out.println("El cliente " + nombreCliente + " ha finalizado en la caja "
                    + Thread.currentThread().getName() + ". Tiempo global final: " + tiempoGlobalTotal);
        }
    }
    
    public static int getTiempoGlobalTotal() {
        return tiempoGlobalTotal;
    }
}
