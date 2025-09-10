/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio11;

import java.time.LocalDateTime;

/**
 *
 * @author Usuario
 */
public class SesionUsuario {
    private LocalDateTime fechaHoraInicio;
    private Usuario usuarioLogeado;
    private boolean activa;

    // Constructor
    public SesionUsuario(Usuario usuario) {
        this.fechaHoraInicio = LocalDateTime.now();
        this.usuarioLogeado = usuario;
        this.activa = true;
    }

    // Getters y Setters
    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public Usuario getUsuarioLogeado() {
        return usuarioLogeado;
    }

    public boolean isActiva() {
        return activa;
    }

    public void cerrarSesion() {
        this.activa = false;
    }

    // Imprimir datos de la sesión
    @Override
    public String toString() {
        return "SesionUsuario{" +
                "fechaHoraInicio=" + fechaHoraInicio +
                ", usuarioLogeado=" + usuarioLogeado.getUsername() +
                ", activa=" + activa +
                '}';
    }
}
