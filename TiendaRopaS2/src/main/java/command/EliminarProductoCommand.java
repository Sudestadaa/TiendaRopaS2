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

public class EliminarProductoCommand implements Command {
    private Pedido pedido;
    private String nombreProducto;
    
    public EliminarProductoCommand(Pedido pedido, String nombreProducto) {
        this.pedido = pedido;
        this.nombreProducto = nombreProducto;
    }
    
    @Override
    public void ejecutar() {
        boolean eliminado = pedido.eliminarProductoPorNombre(nombreProducto);
        if (eliminado) {
            System.out.println("Producto eliminado: " + nombreProducto);
        } else {
            System.out.println("No se encontró el producto; " + nombreProducto);
        }
    }
    
}
