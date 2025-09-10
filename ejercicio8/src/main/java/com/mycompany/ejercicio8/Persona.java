/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio8;

import java.time.LocalDate;
import java.time.Period;

/**
 *
 * @author Usuario
 */
public class Persona {
    private String nombre;
    private LocalDate fechaNacimiento;
    
    public Persona(String nombre, LocalDate fechaNacimiento){
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public String getNombre() { return this.nombre; }
    public LocalDate getFechaNacimiento() { return this.fechaNacimiento; }
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setFechaNacimiento(LocalDate fechaNacimiento){
        this.fechaNacimiento = fechaNacimiento;
    }
    
    public int calcularEdad(){
        LocalDate hoy = LocalDate.now();
        return Period.between(this.fechaNacimiento, hoy).getYears();
    }
    
    public void mostrarInfo(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Fecha nacimiento: " + this.fechaNacimiento);
        System.out.println("Edad: " + calcularEdad());
    }
    
    
}
