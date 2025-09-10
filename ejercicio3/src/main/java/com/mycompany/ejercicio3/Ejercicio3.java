/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio3;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejercicio3 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ingrese el nombre del estudiante: ");
        String nombre = sc.nextLine();
        
        System.out.println("ingrese el codigo del estudiante: ");
        String codigo = sc.nextLine();
        
        System.out.println("ingrese el promedio del estudiante: ");
        double promedio = sc.nextDouble();
        
        Estudiante est = new Estudiante(nombre, codigo, promedio);
        
        System.out.println("\n==== informacion del estudiante ====");
        est.mostrarInfo();
        
        sc.close();
    }
}
