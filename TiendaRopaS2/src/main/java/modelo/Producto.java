/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Luis
 */

import descuento.Component;

public class Producto implements Component {
    private String nombre;
    private double precio;
    private Categoria categoria;
    
    public Producto(String nombre, double precio, Categoria categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public double getPrecioBase() {
        return precio;
    }
    
    public Categoria getCategoria() {
        return categoria;
    }
    
    
    // Implementación de Component
    @Override
    public double getPrecio() {
        return precio;
    }
    
    @Override
    public String getDescripcion() {
        return nombre + " (" + categoria + ")";
    }
    
    @Override
    public String toString() {
        return getDescripcion() + " - $" + getPrecioBase();
    }
    
}
