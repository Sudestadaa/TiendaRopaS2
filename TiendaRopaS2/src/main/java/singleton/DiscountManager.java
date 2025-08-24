/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package singleton;

/**
 *
 * @author Luis
 */

import descuento.CalzadoDiscountDecorator;
import descuento.Component;
import descuento.RopaDiscountDecorator;

public class DiscountManager {
    
    private static final DiscountManager instance = new DiscountManager();
    
    private DiscountManager() {
        System.out.println("DiscountManager inicializado...");
    }
    
    public static DiscountManager getInstance() {
        return instance;
    }
    
    
    /**
     * Se aplican las politicas de descuentos vigentes encadenando decoradores.
     * Si un decorador no aplica a la categoría, delega sin cambiar el precio.
     */
    public Component aplicarPoliticaDescuento(Component base) {
        Component c = base;
        c = new RopaDiscountDecorator(c);       // 20% si es vestimenta
        c = new CalzadoDiscountDecorator(c);    // 10% si es calzado
        return c;
    }
    
}
