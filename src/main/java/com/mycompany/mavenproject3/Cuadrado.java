/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3;

/**
 *
 * @author agude
 */
public class Cuadrado {
    public int esquinax, esquinay, lado ;
    
    public Cuadrado (int esquinax, int esquinay, int lado){
        this.esquinax = esquinax;
        this.esquinay = esquinay;
        this.lado = lado;
    }
    
    public void hecho() {
        System.out.println (".........................");
        System.out.println ("hecho");
        System.out.println ("esquinax="+ esquinax + " esquinay=" + esquinay + " lado=" + lado);
    }
}
