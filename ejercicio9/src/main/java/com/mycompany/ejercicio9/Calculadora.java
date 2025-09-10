/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio9;

/**
 *
 * @author Usuario
 */
public class Calculadora {
    
    public static double sumar(double a, double b){
        return a + b;
    }
    
    public static double restar(double a, double b){
        return a - b;
    }
    
    public static double multiplicar(double a, double b){
        return a * b;
    }
    
    public static void dividir(double a, double b){
        if(b == 0){
            System.out.println("No se puede dividir entre 0");
        } else{
            System.out.println("Resultado: " + a / b);
        }
    }
    
    public static double potencia(double base, double exponente){
        return Math.pow(base, exponente);
    }
    
    public static void raizCuadrada(double numero){
        if(numero < 0){
            System.out.println("No se puede calcular la raiz de un numero negativo");
        } else{
            System.out.println("Resultado: " + Math.sqrt(numero));
        }
    }
    
}
