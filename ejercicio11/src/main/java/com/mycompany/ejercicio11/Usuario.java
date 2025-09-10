/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio11;

import java.time.LocalDate;

/**
 *
 * @author Usuario
 */
public class Usuario {
    private String username;
    private String password;
    private String correo;
    private LocalDate fechaRegistro;

    public Usuario(String username, String password, String correo) {
        this.username = username;
        this.password = password;
        this.correo = correo;
        this.fechaRegistro = LocalDate.now();
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public boolean correoValido() {
        return correo != null && correo.contains("@");
    }
    
    public boolean passwordValido() {
        return password != null && password.length() >= 8;
    }

    @Override
    public String toString() {
        return "Usuario: " + username + ", Correo: " + correo + ", Fecha Registro: " + fechaRegistro;
    }
}
