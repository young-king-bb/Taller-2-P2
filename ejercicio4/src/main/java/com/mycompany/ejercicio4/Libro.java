/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio4;

/**
 *
 * @author Usuario
 */
public class Libro {
    private String titulo;
    private String editorial;
    private int anioPublicacion;
    private String nombreAutor;
    private String apellidoAutor;
    private double precio;
    
    public Libro(String titulo, String editorial, int anioPublicacion,
            String nombreAutor, String apellidoAutor, double precio){
        this.titulo = titulo;
        this.editorial = editorial;
        this.anioPublicacion = anioPublicacion;
        this.nombreAutor = nombreAutor;
        this.apellidoAutor = apellidoAutor;
        this.precio = precio;
    }
    
    public String getTitulo(){
        return this.titulo;
    }
    
    public String getEditorial(){
        return this.editorial;
    }
    
    public int getAnioPublicacion(){
        return this.anioPublicacion;
    }
    
    public String getNombreAutor(){
        return this.nombreAutor;
    }
    
    public String getApllidoAutor(){
        return this.apellidoAutor;
    }
    
    public double getPrecio(){
        return this.precio;
    }
    
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }
    
    public void setEditorial(String editorial){
        this.editorial = editorial;
    }
    
    public void setAnioPublicacion(int anioPublicacion){
        this.anioPublicacion = anioPublicacion;
    }
    
    public void setNombreAutor(String nombreAutor){
        this.nombreAutor = nombreAutor;
    }
    
    public void setApellidoAutor(String apellidoAutor){
        this.apellidoAutor = apellidoAutor;
    }
    
    public void setPrecio(double precio){
        this.precio = precio;
    }
    
    public void aplicarDescuento(double porcentaje){
        if(porcentaje > 0 && porcentaje <= 100){
            this.precio -= (this.precio * porcentaje / 100);
        }
    }
    
    public void formatoAPA(){
        String inicialNombre = this.nombreAutor.substring(0, 1).toUpperCase() + ".";
        System.out.println("Formato APA: " + this.apellidoAutor + ", " + inicialNombre + " (" + 
                    this.anioPublicacion + "). " + this.titulo + ". " + this.editorial + "."); 
    }
    
    public void mostrarInfo(){
        System.out.println("Titulo: " + this.titulo);
        System.out.println("Autor: " + this.nombreAutor + " " + this.apellidoAutor);
        System.out.println("Editorial: " + this.editorial);
        System.out.println("Anio: " + this.anioPublicacion);
        System.out.println("Precio: $" + this.precio);
        formatoAPA();
    }
    
}
