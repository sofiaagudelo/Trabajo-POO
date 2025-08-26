/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3;

/**
 *
 * @author agude
 */
public class Rectangulo {
    public int esquinax, esquinay, lado1, lado2 ;
    
    public Rectangulo (int esquinax, int esquinay, int lado1, int lado2){
        this.esquinax = esquinax;
        this.esquinay = esquinay;
        this.lado1 = lado1;
        this.lado2 = lado2;
    }
    
    public void hacer (){
        System.out.println(".........................");
        System.out.println("hacer");
        System.out.println("esquinax =" + esquinax + " esquinay= " + esquinay + " lado1=" + lado1 + " lado2= " + lado2);
    }
}
