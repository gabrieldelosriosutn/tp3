/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej4;

/**
 *
 * @author gabriel
 */
public class Gallina {
    static int id = 0;
    
    int idGallina = ++id;
    int edad;
    int huevosPuestos;
    
    void ponerHuevo() {
        huevosPuestos = ++huevosPuestos;
    }
    
    void envejecer() {
        edad = ++edad;
    }
    
   void mostrarEstado() {
       System.out.println("id: " + idGallina + ", edad: " + edad + ", huevos puestos: " + huevosPuestos);
   }
}
