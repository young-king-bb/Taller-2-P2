/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio6;

/**
 *
 * @author Usuario
 */
public class Rueda {
    private String marca;
    private String tamanio;
    private double precio;
    
    public Rueda(String marca, String tamanio, double precio){
        this.marca = marca;
        this.tamanio = tamanio;
        this.precio = precio;
    }
    
    public String getMarca() { return this.marca; }
    public String getTamanio() { return this.tamanio; }
    public double getPrecio() { return this.precio; }
    
    public void setMarca(String marca) { this.marca = marca; }
    public void setTamanio(String tamanio) { this.tamanio = tamanio; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    @Override
    public String toString(){
        return "Rueda [Marca: " + this.marca + ", Tamanio: " + this.tamanio +
                ", Precio: $" + this.precio + "]";
    }
    
    
}
