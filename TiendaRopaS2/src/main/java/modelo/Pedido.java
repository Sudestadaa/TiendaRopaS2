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
import singleton.DiscountManager;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private List<Producto> productos;
    
    public Pedido() {
        this.productos = new ArrayList<>();
    }
    
    public void agregarProducto(Producto p) {
        productos.add(p);
    }
    
    public boolean eliminarProductoPorNombre(String nombre) {
        return productos.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
    }
    
    public double calcularTotal() {
        return productos.stream().mapToDouble(Producto::getPrecioBase).sum();
    }
    
    public double calcularTotalConDescuentos(DiscountManager dm) {
        double total = 0.0;
        for (Producto p : productos) {
            Component decorado = dm.aplicarPoliticaDescuento(p);
            total += decorado.getPrecio();
        }
        return total;
    }
    
    public List<Producto> getProductos() {
        return productos;
    }
    
}
