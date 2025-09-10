/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio3;

/**
 *
 * @author Usuario
 */
public class Estudiante {
    private String nombre;
    private String codigo;
    private double promedio;
    
    public Estudiante(String nombre, String codigo, double promedio){
        this.nombre = nombre;
        this.codigo = codigo;
        this.promedio = promedio;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public String getCodigo(){
        return this.codigo;
    }
    
    public double getPromedio(){
        return this.promedio;
    }
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setCodigo(String codigo){
        this.codigo = codigo;
    }
    
    public void setPromedio(double promedio){
        this.promedio = promedio;
    }
    
    public void mostrarInfo(){
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Codigo: " + this.codigo);
        System.out.println("Promedio: " + this.promedio);
        if(aprobo()){
            System.out.println("Estado: aprobo");
        } else{
            System.out.println("Estado: reprobo");
        }
    }
    
    public boolean aprobo(){
        return this.promedio >= 3.0;
    }
}
