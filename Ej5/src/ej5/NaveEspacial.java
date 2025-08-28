/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej5;

/**
 *
 * @author gabriel
 */
public class NaveEspacial {
    private static final int MAXIMO_COMBUSTIBLE = 50;
    String nombre;
    int combustible;
    
    void despegar() {
        System.out.println("Fuuuu despegando");
    }
    void avanzar(int distancia) {
        if(distancia > 0 && combustible >= distancia) {
            combustible = combustible - distancia;
        }
    }
    
    void recargarCombustible(int cantidad) {
        if(cantidad > 0) {
            int totalCombustible = cantidad + combustible;
            if(totalCombustible <= MAXIMO_COMBUSTIBLE) {
                combustible = totalCombustible;
            }
        }
    }
    
    void mostrarEstado() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Combustible: " + combustible);
    }
}
