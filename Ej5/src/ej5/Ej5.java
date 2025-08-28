/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej5;

/**
 *
 * @author gabriel
 */
public class Ej5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        NaveEspacial naveEspacial = new NaveEspacial();
        naveEspacial.avanzar(10);
        naveEspacial.recargarCombustible(50);
        naveEspacial.despegar();
        naveEspacial.avanzar(30);
        naveEspacial.mostrarEstado();
        naveEspacial.recargarCombustible(60);
        naveEspacial.mostrarEstado();

    }
    
}
