/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio6;

/**
 *
 * @author Usuario
 */
public class Ejercicio6 {

    public static void main(String[] args) {
        
        Carro carro = new Carro("toyota", "corolla", 2022);
        
        carro.agregarRueda(new Rueda("michelin", "16\"", 300.0));
        carro.agregarRueda(new Rueda("michelin", "16\"", 300.0));
        carro.agregarRueda(new Rueda("michelin", "16\"", 300.0));
        carro.agregarRueda(new Rueda("michelin", "16\"", 300.0));
        
        carro.mostrarInfo();
    }
}
