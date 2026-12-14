/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploSincronizada1;

/**
 *
 * @author josema
 */
public class HiloContador extends Thread{
    
    private Contador contador;
    
    public HiloContador(String n, Contador c) {
        setName(n);
        contador = c;
    }
    
    @Override
    public void run() {
        for (int i = 0; i< 1000; i++) {
            contador.incrementa();
        }
        System.out.println(getName() + " contador vale: " + contador.getValor());
    }
    
}
