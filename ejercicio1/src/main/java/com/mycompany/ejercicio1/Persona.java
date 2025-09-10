/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio1;

/**
 *
 * @author Usuario
 */
public class Persona {
    private String nombre;
    private int edad;
    private String correo;
    
    public Persona(String nombre, int edad, String correo){
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setEdad(int edad){
        this.edad = edad;
    }
    
    public void setCorreo(String correo){
        this.correo = correo;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public int getEdad(){
        return this.edad;
    }
    
    public String getCorreo(){
        return this.correo;
    }
    
    public boolean mayorOmenor(){
        return this.edad >= 18;
    }
    
    public boolean validarCorreo(){
        return this.correo.contains("@");
    }
    
    public String mostrarDatos(){
        return "Nombre: " + this.nombre + ", Edad: " + this.edad + ", Correo: " + this.correo; 
    }
    
    public String mostrarDatosJSON(){
        return "{\n" +
                " \"nombre\": \"" + this.nombre + "\",\n" +
                " \"edad\": " + this.edad + ",\n" +
                " \"correo\": \"" + this.correo + "\"\n" +
                "}";
    }
    
}
