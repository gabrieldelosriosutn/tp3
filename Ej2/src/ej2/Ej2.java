/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej2;

/**
 *
 * @author gabriel
 */
public class Ej2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Mascota mascota = new Mascota();
        mascota.mostrarInfo();
        //Paso un año
        mascota.cumplirAnios();
        mascota.mostrarInfo();
        //Paso otro año
        mascota.cumplirAnios();
        mascota.mostrarInfo();
    }
    
}
