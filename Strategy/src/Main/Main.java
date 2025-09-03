/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import Hechizo.ExpectoPatronum;
import Hechizo.Hechizo;
import Hechizo.Oculusreparo;
import Personaje.HarryPotter;
import Personaje.HermioneGranger;
import Personaje.Hechizero;
import Personaje.RonWeasley;

/**
 *
 * @author Estudiantes
 */
public class Main {
    
    public static void main(String[] args) {
        
    Hechizo Oculus = new Oculusreparo();
    Hechizo Expec = new ExpectoPatronum();
 
    Hechizero hermione = new HermioneGranger();
    Hechizero ron = new RonWeasley();
    Hechizero harry = new HarryPotter();

    hermione.lanzarHechizo();
    ron.lanzarHechizo();
    harry.lanzarHechizo();
    
    harry.setHechizo(Oculus);
    harry.lanzarHechizo();
    
    hermione.setHechizo(Expec);
    hermione.lanzarHechizo();
    
    ron.lanzarHechizo();
    
    }
    
}
