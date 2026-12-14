/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package productoresConsumidores;

import static java.lang.Thread.sleep;

/**
 *
 * @author josema
 */
public class ProductorConsumidor {

    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Thread productor = new Thread(() -> {
            try {
                for (int i = 0; i < 20; i++) {
                    buffer.producir();
                    sleep(500);
                }
            } catch (InterruptedException ex) {
                System.getLogger(ProductorConsumidor.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });

        Thread consumidor = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    buffer.consumir();
                    sleep(3000);
                }
            } catch (InterruptedException ex) {
                System.getLogger(ProductorConsumidor.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });

        Thread consumidor2 = new Thread(() -> {
            try {
                for (int i = 0; i < 10; i++) {
                    buffer.consumir();
                    sleep(3000);
                }
            } catch (InterruptedException ex) {
                System.getLogger(ProductorConsumidor.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });

        productor.start();
        consumidor.start();
        consumidor2.start();
    }
}
