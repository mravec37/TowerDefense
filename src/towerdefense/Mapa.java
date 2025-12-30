/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package towerdefense;

/**
 *
 * @author Tomáš
 */

public class Mapa {
private Platno platno;
private int vybraneX;
private int vybraneY;
private boolean noveSuradnice;
private int[] pole;
private Manazer manazer;

    public Mapa() {
        nastavPozadie("pictures/backgrounds/Bg_Grass.jfif",870,920);
        nastavCestu("pictures/backgrounds/dirt_block.png", 50,3,350);
        this.platno = Platno.dajPlatno();
        this.manazer = new Manazer();
        this.manazer.spravujObjekt(this.platno);
        
        this.noveSuradnice = false;
        this.pole = new int[2];
        this.vybraneX = 0;
        this.vybraneY = 0;
        
    }
    
    private void nastavPozadie(String cesta,int x, int y) {
        Obrazok obrazok = new Obrazok(cesta);
        obrazok.zmenVelkost(x, y);
        obrazok.zobraz();
        
    }

    private void nastavCestu(String cestaObrazka, int velkostBloku, int sirkaVBlokoch, int BlokX) {  //BlokX je X-ova suradnica dirt bloku 
        int PlatnoX = 870;
        int PlatnoY = 920;
        int pocetBlokov = PlatnoY/velkostBloku;
        int BlokY;
        for (int i = 0; i < sirkaVBlokoch;i++) {
            if (i != 0) {
                BlokX += velkostBloku;
            }
            BlokY = 0;
            for(int j = 0; j < pocetBlokov+1;j++) {
                Obrazok obrazok = new Obrazok("pictures/backgrounds/dirt_block.jpg");
                obrazok.zmenVelkost(velkostBloku, velkostBloku);
                obrazok.zmenPolohu(BlokX, BlokY);
                obrazok.zobraz();
                BlokY += velkostBloku;
            }
        }
    }
    
    public int getVybraneY() {
        int y = this.platno.getMouseY();
        System.out.println("Y: " + y);
        if (this.vybraneY != y) {
            this.vybraneY = y;
            
            return y;
        } else {
            return 0;
        }
    }
    public int getVybraneX() {
        int x = this.platno.getMouseX();
         System.out.println("X: " + x);
        if (this.vybraneX != x) {
            this.vybraneX = x;
            return x;
        } else {
            return 0;
        }
    }
    
}
