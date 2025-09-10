/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio6;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Carro {
    private String marca;
    private String modelo;
    private int anio;
    private ArrayList<Rueda> ruedas;
    
    public Carro(String marca, String modelo, int anio){
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.ruedas = new ArrayList<>();
    }
    
    public String getMarca() { return this.marca; }
    public String getModelo() { return this.modelo; }
    public int getAnio() { return this.anio; }
    public ArrayList<Rueda> getRuedas(){
        return new ArrayList<>(this.ruedas);
    }
    
    public void setMarca(String marca) { this.marca = marca; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setAnio(int anio) { this.anio = anio; }
    public void setRuedas(ArrayList<Rueda> ruedas){
        this.ruedas = new ArrayList<>(this.ruedas);
    }
    
    public void agregarRueda(Rueda rueda){
        if(this.ruedas.size() < 4){
            this.ruedas.add(rueda);
        } else{
            System.out.println("El carro ya tiene 4 ruedas");
        }
    }
    
    public double valorTotalRuedas(){
        double total = 0;
        for(Rueda r : this.ruedas){
            total += r.getPrecio();
        }
        return total;
    }
    
    public void mostrarInfo(){
        System.out.println("Carro: " + this.marca + " " + this.modelo + " (" + this.anio + ")");
        System.out.println("Ruedas:");
        for(Rueda r : this.ruedas){
            System.out.println("  - " + r.toString());
        }
        System.out.println("valor total ruedas: $" + valorTotalRuedas());
    }
}
