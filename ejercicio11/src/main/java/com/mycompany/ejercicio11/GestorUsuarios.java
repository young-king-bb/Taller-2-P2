/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio11;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class GestorUsuarios {
    private ArrayList<Usuario> usuarios;

    public GestorUsuarios() {
        usuarios = new ArrayList<>();
    }

    // Registrar usuario (único + validaciones)
    public boolean registrarUsuario(Usuario usuario) {
        // Validar unicidad
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(usuario.getUsername())) {
                System.out.println("Error: el username ya existe.");
                return false;
            }
        }
        // Validaciones
        if (!usuario.correoValido()) {
            System.out.println("Error: correo invalido.");
            return false;
        }
        if (!usuario.passwordValido()) {
            System.out.println("Error: password debe tener minimo 8 caracteres.");
            return false;
        }
        usuarios.add(usuario);
        System.out.println("Usuario registrado con exito: " + usuario.getUsername());
        return true;
    }

    // Validar login
    public SesionUsuario login(String username, String password) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return new SesionUsuario(u);
            }
        }
        return null;
    }
}
