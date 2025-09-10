/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio9;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejercicio9 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int opcion;
        
        do{
            System.out.println("==== Calculadora ====");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. potencia");
            System.out.println("6. Raiz cuadrada");
            System.out.println("0. Salir");
            System.out.println("Elija una opcion:");
            opcion = sc.nextInt();
            
            double a, b, resultado;
            
            switch (opcion){
                case 1:
                    System.out.println("ingrese el primer numero: ");
                    a = sc.nextDouble();
                    System.out.println("ingrese el segundo numero: ");
                    b = sc.nextDouble();
                    resultado = Calculadora.sumar(a, b);
                    System.out.println("Resultado: " + resultado);
                    break;
                case 2:
                    System.out.println("ingrese el primer numero: ");
                    a = sc.nextDouble();
                    System.out.println("ingrese el segundo numero: ");
                    b = sc.nextDouble();
                    resultado = Calculadora.restar(a, b);
                    System.out.println("Resultado: " + resultado);
                    break;
                case 3:
                    System.out.println("ingrese el primer numero: ");
                    a = sc.nextDouble();
                    System.out.println("ingrese el segundo numero: ");
                    b = sc.nextDouble();
                    resultado = Calculadora.multiplicar(a, b);
                    System.out.println("Resultado: " + resultado);
                    break;
                case 4:
                    System.out.println("ingrese el primer numero: ");
                    a = sc.nextDouble();
                    System.out.println("ingrese el segundo numero: ");
                    b = sc.nextDouble();
                    Calculadora.dividir(a, b);
                    break;
                case 5:
                    System.out.println("ingrese la base: ");
                    a = sc.nextDouble();
                    System.out.println("ingrese el exponente: ");
                    b = sc.nextDouble();
                    resultado = Calculadora.potencia(a , b);
                    System.out.println("Resultado: " + resultado);
                    break;
                case 6:
                    System.out.println("ingrese un numero: ");
                    a = sc.nextDouble();
                    Calculadora.raizCuadrada(a);
                    break;
                case 0:
                    System.out.println("Saliendo de la calculadora...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        } while(opcion != 0);
        
        sc.close();
    }
}
