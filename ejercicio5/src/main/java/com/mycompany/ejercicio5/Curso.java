/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio5;

/**
 *
 * @author Usuario
 */
public class Curso {
    private String nombreCurso;
    private int creditos;
    
    public Curso(String nombreCurso, int creditos){
        this.nombreCurso = nombreCurso;
        this.creditos = creditos;
    }
    
    public String getNombreCurso(){
        return this.nombreCurso;
    }
    
    public int getCreditos(){
        return this.creditos;
    }
    
    public void setNombreCurso(String nombreCurso){
        this.nombreCurso = nombreCurso;
    }
    
    public void setCreditos(int creditos){
        this.creditos = creditos;
    }
    
    @Override
    public String toString(){
        return this.nombreCurso + " (" + this.creditos + " creditos)";
    }
    
}
