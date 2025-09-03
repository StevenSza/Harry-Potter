/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Personaje;

import Hechizo.Hechizo;

/**
 *
 * @author Estudiantes
 */
public abstract class Hechizero {
    Hechizo hechizo;
    String Nombre;
    public Hechizero () {};

    public Hechizero(Hechizo hechizo, String Nombre) {
        this.hechizo = hechizo;
        this.Nombre = Nombre;
    }

   public void setHechizo(Hechizo newhechizo){
       hechizo = newhechizo;
   }
    public void lanzarHechizo(){
        System.out.println(Nombre + " Lanza : " );
        hechizo.lanzar();
    }
}
