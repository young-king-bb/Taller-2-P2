/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio4;

/**
 *
 * @author Usuario
 */
public class Ejercicio4 {

    public static void main(String[] args) {
        
        Libro libro1 = new Libro("cien anios de soledad", "sudamericana", 1967, 
                                "Gabriel", "Garcia Marquez", 80000);
        
        System.out.println("==== informacion del libro ====");
        libro1.mostrarInfo();
        
        System.out.println("\naplicando descuento del 20%...");
        libro1.aplicarDescuento(20);
        libro1.mostrarInfo();
    }
}
