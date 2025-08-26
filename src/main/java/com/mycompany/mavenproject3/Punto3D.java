/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3;

/**
 *
 * @author agude
 */
public class Punto3D {
    public int x, y , z ;
    
    public Punto3D (int x, int y, int z){
    this.x = x;
    this.y = y;
    this.z = z;
}
    
    public void imprim(){
        System.out.println(".........................");
        System.out.println("imp");
        System.out.println("x=" + x + " y=" + y + " z=" + z);
    }
}
