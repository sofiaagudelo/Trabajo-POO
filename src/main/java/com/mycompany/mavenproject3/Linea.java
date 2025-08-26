/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.mavenproject3;

/**
 *
 * @author agude
 */
public class Linea {
    public int punto1kx;
    public int punto1ky;
    
    public int punto2kx;
    public int punto2ky;
    
    public Linea (int punto1kx, int punto1ky, int punto2kx, int punto2ky){
        this.punto1kx = punto1kx;
        this.punto1ky = punto1ky;
        
        this.punto2kx = punto2kx;
        this.punto2ky = punto2ky;      
    }
    public void impri () {
        System.out.println (".........................");
        System.out.println("Linea1");
        System.out.println ("x= " + punto1kx + "y= " + punto1ky );
        System.out.println ("x= " + punto2kx + "y= " + punto2ky );
    }
    
}
