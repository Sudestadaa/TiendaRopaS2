/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

/**
 *
 * @author Luis
 */

import modelo.Pedido;
import modelo.Producto;

public class AgregarProductoCommand implements Command {
    private Pedido pedido;
    private Producto producto;
    
    public AgregarProductoCommand(Pedido pedido, Producto producto) {
        this.pedido = pedido;
        this.producto = producto;
    }
    
    @Override
    public void ejecutar() {
        pedido.agregarProducto(producto);
        System.out.println("Producto agregado: " + producto.getDescripcion() + " - $" + producto.getPrecioBase());
    }
    
}
