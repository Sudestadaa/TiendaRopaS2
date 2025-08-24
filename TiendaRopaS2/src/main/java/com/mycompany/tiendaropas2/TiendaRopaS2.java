/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tiendaropas2;

/**
 *
 * @author Luis
 */

import modelo.Pedido;
import modelo.Producto;
import modelo.Categoria;
import singleton.DiscountManager;
import command.*;

import java.util.Scanner;

public class TiendaRopaS2 {

    public static void main(String[] args) throws InterruptedException, java.io.UnsupportedEncodingException {
        System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        
        Scanner sc = new Scanner(System.in);
        Pedido pedido = new Pedido();
        Invoker invoker = new Invoker();
        
        System.out.println("Sistema de pedidos Online.");
        
        
        while (true) {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Agregar producto");
            System.out.println("2. Eliminar producto");
            System.out.println("3. Ver totales y aplicar descuentos");
            System.out.println("4. Salir");
            System.out.print("\nOpción: ");
            String opcion = sc.nextLine();
            
            switch (opcion) {
                case "1" -> {
                    System.out.print("Ingrese nombre del producto: ");
                    String nombre = sc.nextLine();
                    
                    double precio = 0;
                    while (true) {
                        System.out.print("Ingrese precio de " + nombre + ": ");
                        try {
                            precio = Double.parseDouble(sc.nextLine());
                            if (precio < 0) {
                                System.out.println("El precio no puede ser negativo.");
                                continue;
                            }
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("Por favor, ingrese un valor numérico válido.");
                        }
                    }
                    
                    Categoria categoria = null;
                    while (categoria == null) {
                        System.out.println("Ingrese categoria (1 - Vestimenta [20% descuento], 2 - Calzado [10% descuento], 3 - Accesorios): ");
                        String cat = sc.nextLine();
                        switch (cat) {
                            case "1" -> categoria = Categoria.VESTIMENTA;
                            case "2" -> categoria = Categoria.CALZADO;
                            case "3" -> categoria = Categoria.ACCESORIOS;
                            default -> System.out.println("Opción inválida. Intente nuevamente.");
                        }
                    }
                    
                    Producto p = new Producto(nombre, precio, categoria);
                    invoker.agregarComando(new AgregarProductoCommand(pedido, p));
                    invoker.ejecutarComandos();
                    
                }
                
                case "2" -> {
                    System.out.println("Ingrese el nombre del producto a eliminar: ");
                    String nombreEliminar = sc.nextLine();
                    invoker.agregarComando(new EliminarProductoCommand(pedido, nombreEliminar));
                    invoker.ejecutarComandos();
                }
                
                case "3" -> {
                    if (pedido.getProductos().isEmpty()) {
                        System.out.println("El pedido está vacío.");
                    } else {
                        double total = pedido.calcularTotal();
                        DiscountManager dm = DiscountManager.getInstance();
                        double totalConDescuentos = pedido.calcularTotalConDescuentos(dm);
                        
                        System.out.println("\nProductos en el pedido: ");
                        pedido.getProductos().forEach(System.out::println);
                        
                        System.out.println("\nTotal sin descuento: $" + total);
                        System.out.println("Total con descuentos aplicados: $" + totalConDescuentos);
                        
                        // Usando Command para aplicar descuentos específicos
                        System.out.println("\nAplicando descuentos con Command...");
                        pedido.getProductos().forEach(p -> {
                            Command cmd;
                            if (p.getCategoria() == Categoria.VESTIMENTA) {
                                cmd = new AplicarDescuentoRopaCommand(p, dm);
                            } else if (p.getCategoria() == Categoria.CALZADO) {
                                cmd = new AplicarDescuentoCalzadoCommand(p, dm);
                            } else {
                                System.out.println("El producto " + p.getDescripcion() + " no tiene descuentos aplicables.");
                                return;
                            }
                            cmd.ejecutar();
                        });
                        
                    }
                }
                
                case "4" -> {
                    System.out.println("Saliendo del sistema...");
                    return;
                }
                default -> System.out.println("Opción no válida. Intente nuevamente.");
            }
            
        }
        
        
        
    }
}
