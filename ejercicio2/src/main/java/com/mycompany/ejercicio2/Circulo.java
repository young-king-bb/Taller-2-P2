/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio2;

/**
 *
 * @author Usuario
 */
public class Circulo {
    private double radio;
    
    public Circulo(){
        this.radio = 5;
    }
    
    public void setRadio(double radio){
        this.radio = radio;
    }
    
    public double getRadio(){
        return this.radio;
    }
    
    public double calcularArea(){
        return Math.PI * Math.pow(this.radio, 2);
    }
    
    public double calcularCircunferencia(){
        return 2 * Math.PI * this.radio;
    }
    
    public void mostrarDatos(){
        System.out.println("Radio: " + this.radio);
        System.out.println("Area: " + calcularArea());
        System.out.println("Circunferencia: " + calcularCircunferencia());
    }
    
}
