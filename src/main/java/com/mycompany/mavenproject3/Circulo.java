/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3;

/**
 *
 * @author agude
 */
public class Circulo {
    public int esquinax, esquinay, radio;
    
    public Circulo (int esquinax, int esquinay, int radio) {
        this.esquinax = esquinax;
        this.esquinay = esquinay;
        this.radio = radio;
    }
    
    public void realizar () {
        System.out.println (".........................");
        System.out.println ("Circulo1");
        System.out.println ("esquinax= " + esquinax + " esquinay= " + esquinay + " radio= " + radio);
        
    }
}
