/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio5;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejercicio5 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.println("==== registro curso 1 ====");
        System.out.println("Nombre del curso: ");
        String nombreCurso1 = sc.nextLine();
        System.out.println("Creditos: ");
        int creditos1 = sc.nextInt();
        sc.nextLine();
        Curso curso1 = new Curso(nombreCurso1, creditos1);
        
        System.out.println("\n==== registro curso 2 ====");
        System.out.println("Nombre del curso: ");
        String nombreCurso2 = sc.nextLine();
        System.out.println("Creditos: ");
        int creditos2 = sc.nextInt();
        sc.nextLine();
        Curso curso2 = new Curso(nombreCurso2, creditos2);
        
        System.out.println("\n==== registro estudiante 1 ====");
        System.out.println("Nombre: ");
        String nombre1 = sc.nextLine();
        System.out.println("Apellido: ");
        String apellido1 = sc.nextLine();
        System.out.println("Edad: ");
        int edad1 = sc.nextInt();
        sc.nextLine();
        Estudiante est1 = new Estudiante(nombre1, apellido1, edad1, curso1);
        
        System.out.println("\n==== registro estudiante 2 ====");
        System.out.println("Nombre: ");
        String nombre2 = sc.nextLine();
        System.out.println("Apellido: ");
        String apellido2 = sc.nextLine();
        System.out.println("Edad: ");
        int edad2 = sc.nextInt();
        sc.nextLine();
        Estudiante est2 = new Estudiante(nombre2, apellido2, edad2, curso2);
        
        System.out.println("\n==== informacion estudiante 1 ====");
        est1.mostrarInfo();
        
        System.out.println("\n==== informacion estudiante 2 ====");
        est2.mostrarInfo();
        
        System.out.println("\nson companeros de clase?");
        if(est1.esCompanero(est2)){
            System.out.println(est1.getNombre() + " y " + est2.getNombre() +
                    " estan en el mismo curso");
        } else{
            System.out.println(est1.getNombre() + " y " + est2.getNombre() +
                    " NO estan en el mismo curso");
        }
        sc.close();
    }
}
