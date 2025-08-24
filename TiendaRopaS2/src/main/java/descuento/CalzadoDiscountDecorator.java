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

public class CalzadoDiscountDecorator extends Decorator {
    
    public CalzadoDiscountDecorator(Component component) {
        super(component);
    }
    
    @Override
    public double getPrecio() {
        double base = super.getPrecio();
        if (getCategoria() == Categoria.CALZADO) {
            return base * 0.90; // 10% de descuento
        }
        return base;
    }
    
    @Override
    public String getDescripcion() {
        if (getCategoria() == Categoria.CALZADO) {
            return super.getDescripcion() + " [descuento calzado 10%]";
        }
        return super.getDescripcion();
    }       
    
}
