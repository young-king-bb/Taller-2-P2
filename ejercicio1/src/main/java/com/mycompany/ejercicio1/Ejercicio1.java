/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio1;

/**
 *
 * @author Usuario
 */
public class Ejercicio1 {

    public static void main(String[] args) {
        
        Persona p1 = new Persona("Carlos", 20, "carlos@mail.com");
        Persona p2 = new Persona("Ana", 16, "ana.mail.com");
        
        System.out.println(p1.mostrarDatos());
        System.out.println(p2.mostrarDatos());
        
        System.out.println("Carlos es mayor de edad?: " + p1.mayorOmenor());
        System.out.println("Ana es mayor de edad?: " + p2.mayorOmenor());
        
        System.out.println("el correo de Carlos es valido?: " + p1.validarCorreo());
        System.out.println("el correo de Ana es valido?: " + p2.validarCorreo());
        
        System.out.println("\nformato JSON:");
        System.out.println(p1.mostrarDatosJSON());
        System.out.println(p2.mostrarDatosJSON());
        
    }
}
