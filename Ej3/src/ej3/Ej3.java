/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ej3;

/**
 *
 * @author gabriel
 */
public class Ej3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Libro libro = new Libro();
        libro.setAñoPublicacion(-9999);
        libro.setAñoPublicacion(2020);
        System.out.println("Titulo libro: " + libro.getTitulo());
        System.out.println("Autor libro: " + libro.getAutor());
        System.out.println("Año publicación libro: " + libro.getAnioPublicacion());
    }
    
}
