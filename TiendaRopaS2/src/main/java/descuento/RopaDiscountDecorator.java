/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package descuento;

/**
 *
 * @author Luis
 */

import modelo.Categoria;

public class RopaDiscountDecorator extends Decorator {
    
    public RopaDiscountDecorator(Component component) {
        super(component);
    }
    
    @Override
    public double getPrecio() {
        double base = super.getPrecio();
        if (getCategoria() == Categoria.VESTIMENTA) {
            return base * 0.80; // 20% de descuento
        }
        return base;
    }
    
    @Override
    public String getDescripcion() {
        if (getCategoria() == Categoria.VESTIMENTA) {
            return super.getDescripcion() + " [descuento vestimenta 20%]";
        }
        return super.getDescripcion();
    }
    
}
