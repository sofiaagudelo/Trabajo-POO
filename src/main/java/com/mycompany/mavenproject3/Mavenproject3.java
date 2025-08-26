/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject3;

/**
 *
 * @author agude
 */
public class Mavenproject3 {


    public static void main(String[] args){
        
        Punto p1 = new Punto(7,14);

        
        p1.imprimir();
        
        Linea p2 = new Linea(4,6,8,10);
        p2.impri();
        
        Circulo p3 = new Circulo (3,6,9);
        p3.realizar();
        
        Rectangulo p4 = new Rectangulo (2,4,6,8);
        p4.hacer();
        
        Cuadrado p5 = new Cuadrado (1,4,7);
        p5.hecho();
        
        Punto3D p6 = new Punto3D (5,7,9);
        p6.imprim();
    }
}
