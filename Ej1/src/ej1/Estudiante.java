/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej1;

/**
 *
 * @author gabriel
 */
public class Estudiante {
    String nombre;
    String apellido;
    String curso;
    int calificacion;
    
    void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Apellido: " + apellido);
        System.out.println("Curso: " + curso);
        System.out.println("Calificación: " + calificacion);
    }
        
    void subirCalificacion(int puntos) {
        if(esPositivo(puntos)) {
            int totalSuma = calificacion + puntos;
            if(totalSuma <= 10) {
                calificacion = totalSuma;
            }
        }
    }
    
    void bajarCalificacion(int puntos) {
        if(esPositivo(puntos)) {
            int totalResta = calificacion - puntos;
            if(totalResta >= 0) {
                calificacion = totalResta;
            }
        }
    }
            
    private boolean esPositivo(int num) {
        return num > 0;
    }
}
