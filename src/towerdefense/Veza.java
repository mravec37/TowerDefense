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
public class Veza {
    private int pozX;
    private int pozY;
    private int damage;
    private int range;
    private int rychlostStrely;
    private String cestaObrazku;
    private int sirkaObrazku;
    private int vyskaObrazku;
    
    public Veza(int pozX, int pozY, int damage, int range, int rychlostStrely, int sirkaObrazku, int vyskaObrazku, String cestaObrazku) {
        this.pozX = pozX;
        this.pozY = pozY;
        this.damage = damage;
        this.range = range;
        this.rychlostStrely = rychlostStrely;
        this.cestaObrazku = cestaObrazku;
        this.vyskaObrazku = vyskaObrazku;
        this.sirkaObrazku = sirkaObrazku;
        vytvorVezu();
        
    }

    public int getPozX() {
        return pozX;
    }

    public int getPozY() {
        return pozY;
    }

    public int getDamage() {
        return damage;
    }

    public int getRange() {
        return range;
    }

    public int getRychlostStrely() {
        return rychlostStrely;
    }

    public void setPozX(int pozX) {
        this.pozX = pozX;
    }

    public void setPozY(int pozY) {
        this.pozY = pozY;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void setRange(int range) {
        this.range = range;
    }

    public void setRychlostStrely(int rychlostStrely) {
        this.rychlostStrely = rychlostStrely;
    }

    private void vytvorVezu() {
        
        Obrazok obrazok = new Obrazok(this.cestaObrazku);
        obrazok.zmenPolohu(this.pozX, this.pozY);
        obrazok.zmenVelkost(this.sirkaObrazku, this.vyskaObrazku);
        obrazok.zobraz();
        
    }
}
