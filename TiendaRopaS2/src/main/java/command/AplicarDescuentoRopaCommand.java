/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

/**
 *
 * @author Luis
 */

import modelo.Producto;
import modelo.Categoria;
import singleton.DiscountManager;
import descuento.Component;

public class AplicarDescuentoRopaCommand implements Command {
    private Producto producto;
    private DiscountManager dm;
    
    public AplicarDescuentoRopaCommand(Producto producto, DiscountManager dm) {
        this.producto = producto;
        this.dm = dm;
    }
    
    @Override
    public void ejecutar() {
        if (producto.getCategoria() == Categoria.VESTIMENTA) {
            Component decorado = dm.aplicarPoliticaDescuento(producto);
            System.out.println("Descuento del 20% aplicado a ropa: " + producto.getDescripcion() + " -> $" + decorado.getPrecio());
        } else {
            System.out.println("El producto " + producto.getDescripcion() + " no es vestimenta. No se aplica descuento de ropa.");
        }
    }
    
}
