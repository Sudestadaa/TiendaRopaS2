/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package command;

/**
 *
 * @author Luis
 */

import java.util.ArrayList;
import java.util.List;

public class Invoker {
    private List<Command> comandos = new ArrayList<>();
    
    public void agregarComando(Command c) {
        comandos.add(c);
    }
    
    public void ejecutarComandos() {
        for (Command c : comandos) {
            c.ejecutar();
        }
        comandos.clear();
    }
    
}
