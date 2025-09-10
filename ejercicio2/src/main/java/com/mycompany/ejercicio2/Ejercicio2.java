/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio2;

/**
 *
 * @author Usuario
 */
public class Ejercicio2 {

    public static void main(String[] args) {
        
        Circulo c1 = new Circulo();
        
        c1.mostrarDatos();
        
        c1.setRadio(7);
        System.out.println("\nluego de cambiar el radio: ");
        c1.mostrarDatos();
    }
}
