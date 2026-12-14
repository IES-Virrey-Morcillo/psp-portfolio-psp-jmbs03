/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploSincronizada1;

/**
 *
 * @author josema
 */
public class CompartirInfo1 {
    
    public static void main(String[] args) {
        Contador cont = new Contador(0);
        Contador cont2 = new Contador(100);
        
        HiloContador a = new HiloContador("Hilo A", cont);
        HiloContador b = new HiloContador("Hilo B", cont2);
        
        a.start();
        b.start();
        
        try {
            a.join();
            b.join();
        } catch (InterruptedException ex) {
            System.getLogger(CompartirInfo1.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        System.out.println("Valor final asegurado: " + cont.getValor());
    }
    
}
