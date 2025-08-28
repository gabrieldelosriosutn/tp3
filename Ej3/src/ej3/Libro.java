/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej3;

/**
 *
 * @author gabriel
 */
public class Libro {
    private String titulo;
    private String autor;

    private int añoPublicacion;

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return añoPublicacion;
    }
    
    public void setAñoPublicacion(int añoPublicacion) {
        if(añoPublicacion > 0) {
                this.añoPublicacion = añoPublicacion;
        }
    }
}
