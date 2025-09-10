/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio7;

/**
 *
 * @author Usuario
 */
public class Ejercicio7 {

    public static void main(String[] args) {
        
        Pedido pedido = new Pedido(101, 10);
        
        pedido.agregarDetalle(new DetallePedido("laptop", 1, 2500));
        pedido.agregarDetalle(new DetallePedido("mouse", 2, 50));
        pedido.agregarDetalle(new DetallePedido("teclado", 1, 120));
        
        pedido.calcularTotal();
        
        pedido.mostrarPedido();
    }
}
