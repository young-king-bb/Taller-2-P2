/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio10;

/**
 *
 * @author Usuario
 */
public class CuentaBancaria {
    private String titular;
    private double saldo;
    
    public CuentaBancaria(String titular, double saldo){
        this.titular = titular;
        this.saldo = saldo;
    }
    
    public String getTitular() { return this.titular; }
    public double getSaldo() { return this.saldo; }
    
    public void setTitular(String titular) { this.titular = titular; }
    public void setSaldo(double saldo) { this.saldo = saldo; }
    
    public void depositar(double monto){
        if(monto > 0){
            this.saldo += monto;
            System.out.println("Se depositaron $" + monto + " en la cuenta de " + this.titular);
        } else{
            System.out.println("El monto a depositar no puede ser negativo");
        }
    }
    
    public void retirar(double monto){
        if(monto > 0 && monto <= this.saldo){
            this.saldo -= monto;
            System.out.println("Se retiraron $" + monto + " de la cuenta de " + this.titular);
        } else{
            System.out.println("Fondos insuficientes o monto invalido");
        }
    }
    
    public void transferir(CuentaBancaria otraCuenta){
        if(this.saldo > 0){
            otraCuenta.depositar(this.saldo);
            System.out.println("Se transfirieron $" + this.saldo + " de la cuenta de " +
                        this.titular + " a la cuenta de " + otraCuenta.getTitular());
            this.saldo = 0;
        } else{
            System.out.println("No hay fondos para transferir");
        }
    }
    
    public void mostrarInfo(){
        System.out.println("Titular: " + this.titular + " | Saldo: $" + this.saldo);
    }
}
