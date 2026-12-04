/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemploClase1;

import static java.lang.Thread.sleep;
import java.util.ArrayList;

/**
 *
 * @author josema
 */
public class MiPrimerHilo {

    public static void main(String[] args) {
        
        MiHilo h1 = new MiHilo("Hilo Manuel");
        MiHilo h2 = new MiHilo("Hilo Pedro");

        h1.start();
        h2.start();

    }

}
