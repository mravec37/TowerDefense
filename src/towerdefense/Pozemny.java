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

public class Pozemny {
    private int pozX;
    private int pozY;
    private int rychlost;
    private int zivoty;
    private int damage;

    public Pozemny(int pozX, int pozY, int rychlost, int zivoty, int damage) {
        this.pozX = pozX;
        this.pozY = pozY;
        this.rychlost = rychlost;
        this.zivoty = zivoty;
        this.damage = damage;
    }

    public int getPozX() {
        return pozX;
    }

    public int getPozY() {
        return pozY;
    }

    public int getRychlost() {
        return rychlost;
    }

    public int getZivoty() {
        return zivoty;
    }

    public int getDamage() {
        return damage;
    }

    public void setPozX(int pozX) {
        this.pozX = pozX;
    }

    public void setPozY(int pozY) {
        this.pozY = pozY;
    }

    public void setZivoty(int zivoty) {
        this.zivoty = zivoty;
    }
   
    
}
