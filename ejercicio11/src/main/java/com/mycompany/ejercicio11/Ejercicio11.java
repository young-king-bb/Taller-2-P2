/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio11;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejercicio11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorUsuarios gestor = new GestorUsuarios();

        // Registrar 2 usuarios predefinidos
        gestor.registrarUsuario(new Usuario("carlos", "12345678", "carlos@mail.com"));
        gestor.registrarUsuario(new Usuario("ana", "password99", "ana@mail.com"));

        System.out.println("\n===== LOGIN DE USUARIO =====");
        System.out.print("Ingrese username: ");
        String username = sc.nextLine();
        System.out.print("Ingrese password: ");
        String password = sc.nextLine();

        SesionUsuario sesion = gestor.login(username, password);
        if (sesion != null) {
            System.out.println("Login exitoso.");
            System.out.println(sesion);
        } else {
            System.out.println("Credenciales incorrectas.");
        }

        sc.close();
    }
}
