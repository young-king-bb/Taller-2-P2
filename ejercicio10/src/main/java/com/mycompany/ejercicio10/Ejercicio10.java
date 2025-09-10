/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejercicio10;

/**
 *
 * @author Usuario
 */
public class Ejercicio10 {

    public static void main(String[] args) {
        
        CuentaBancaria cuenta1 = new CuentaBancaria("Carlos", 1000);
        CuentaBancaria cuenta2 = new CuentaBancaria("Ana", 500);
        
        cuenta1.depositar(200);
        cuenta1.retirar(300);
        cuenta1.transferir(cuenta2);
        
        System.out.println("\n--- BALANCES FINALES ---");
        cuenta1.mostrarInfo();
        cuenta2.mostrarInfo();
    }
}
