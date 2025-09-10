/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio7;

import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class Pedido {
    private int numeroPedido;
    private ArrayList<DetallePedido> detalles;
    private double subTotal;
    private double descuento;
    private double total;
    
    public Pedido(int numeroPedido, double descuento){
        this.numeroPedido = numeroPedido;
        this.descuento = descuento;
        this.detalles = new ArrayList<>();
    }
    
    public int getNumeroPedido() { return this.numeroPedido; }
    public double getSubTotal() { return this.subTotal; }
    public double getDescuento() { return this.descuento; }
    public double getTotal() { return this.total; }
    public ArrayList<DetallePedido> getDetalles() { return this.detalles; }
    
    public void setNumeroPedido(int numeroPedido) { this.numeroPedido = numeroPedido; }
    public void setDescuento(double descuento) { this.descuento = descuento; }
    
    public void agregarDetalle(DetallePedido detalle){
        this.detalles.add(detalle);
    }
    
    public void calcularTotal(){
        this.subTotal = 0;
        for(DetallePedido d : this.detalles){
            this.subTotal += d.calcularSubtotal();
        }
        this.total = this.subTotal - (this.subTotal * (this.descuento / 100));
    }
    
    public void mostrarPedido(){
        System.out.println("==== Pedido No " + this.numeroPedido + " ====");
        for(DetallePedido d : this.detalles){
            System.out.println(d);
        }
        System.out.println("-------------");
        System.out.println("Subtotal: $" + this.subTotal);
        System.out.println("Descuento: " + this.descuento + "%");
        System.out.println("Total: $" + this.total);
    }
    
}
