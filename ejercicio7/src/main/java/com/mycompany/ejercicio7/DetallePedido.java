/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio7;

/**
 *
 * @author Usuario
 */
public class DetallePedido {
    private String nombreProducto;
    private int cantidad;
    private double precioUnitario;
    
    public DetallePedido(String nombreProducto, int cantidad, double precioUnitario){
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }
    
    public String getNombreProducto() { return this.nombreProducto; }
    public int getCantidad() { return this.cantidad; }
    public double getPrecioUnitario() { return this.precioUnitario; }
    
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }
    public void setCantida(int cantidad) { this.cantidad = cantidad; }
    public void setPrecioUnitario(double precioUnitario) { this.precioUnitario = precioUnitario; }
    
    public double calcularSubtotal(){
        return this.cantidad * this.precioUnitario;
    }
    
    @Override
    public String toString(){
        return "Producto: " + this.nombreProducto +
                ", Cantidad: " + this.cantidad +
                ", Precio unitario: $" + this.precioUnitario +
                ", Subtotal: $" + calcularSubtotal();
    }
    
}
