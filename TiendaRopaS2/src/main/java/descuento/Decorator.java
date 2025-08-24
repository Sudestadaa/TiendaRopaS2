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

public abstract class Decorator implements Component {
    protected final Component component;
    
    protected Decorator(Component component) {
        this.component = component;
    }
    
    @Override
    public double getPrecio() {
        return component.getPrecio();
    }
    
    @Override
    public String getDescripcion() {
        return component.getDescripcion();
    }
    
    @Override
    public Categoria getCategoria() {
        return component.getCategoria();
    }
    
}
