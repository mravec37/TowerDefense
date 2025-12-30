/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package towerdefense;

import java.awt.Color;
import java.io.IOException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 *
 * @author Tomáš
 */
public class Hra {
Mapa mapa;
    public Hra() {
         mapa = new Mapa();
       //Veza veza = new Veza(100,100,100,100,100,100,100,"pictures/towers/t_1.gif");
        this.run();
    }
    public void run() {
         Runnable runnable1 = new Runnable() {
            public void run() {
                int x = mapa.getVybraneX();
                int y = mapa.getVybraneY();
                if (x != 0 && y != 0) {  //0 je zakazane - znamena opakovane kliknutie
                Veza veza = new Veza(x,y,100,100,100,500,500,"pictures/towers/t_1.gif");
                }
            } 
            
        };
        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);
        executor.scheduleAtFixedRate(runnable1, 0, 50, TimeUnit.MILLISECONDS);
    }
}
